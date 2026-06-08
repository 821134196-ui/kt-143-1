package com.freight.settlement.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.freight.common.enums.SettlementStatusEnum;
import com.freight.common.exception.BusinessException;
import com.freight.common.result.ResultCode;
import com.freight.settlement.dto.PaymentCreateDTO;
import com.freight.settlement.entity.PaymentRecord;
import com.freight.settlement.entity.SettlementBill;
import com.freight.settlement.enums.PayStatusEnum;
import com.freight.settlement.mapper.PaymentRecordMapper;
import com.freight.settlement.mapper.SettlementBillMapper;
import com.freight.settlement.service.PaymentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class PaymentServiceImpl extends ServiceImpl<PaymentRecordMapper, PaymentRecord>
        implements PaymentService {

    private final SettlementBillMapper settlementBillMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createPayment(PaymentCreateDTO dto) {
        SettlementBill bill = settlementBillMapper.selectById(dto.getSettlementId());
        if (bill == null) {
            throw new BusinessException(ResultCode.SETTLEMENT_NOT_FOUND);
        }
        SettlementStatusEnum status = SettlementStatusEnum.of(bill.getStatus());
        if (status != SettlementStatusEnum.CONFIRMED && status != SettlementStatusEnum.PARTIAL_PAID) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "当前结算状态不允许付款");
        }
        BigDecimal unpaidAmount = bill.getTotalAmount().subtract(
                bill.getPaidAmount() != null ? bill.getPaidAmount() : BigDecimal.ZERO);
        if (dto.getAmount().compareTo(unpaidAmount) > 0) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "付款金额超过未付金额");
        }
        if (dto.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "付款金额必须大于0");
        }

        PaymentRecord record = new PaymentRecord();
        record.setSettlementId(dto.getSettlementId());
        record.setWaybillId(bill.getWaybillId());
        record.setAmount(dto.getAmount());
        record.setPayMethod(dto.getPayMethod());
        record.setPayer(dto.getPayer());
        record.setRemark(dto.getRemark());
        record.setBatchNo(dto.getBatchNo());
        record.setPayStatus(PayStatusEnum.PENDING.getCode());
        save(record);

        log.info("付款记录创建成功, paymentId={}, settlementId={}, amount={}",
                record.getId(), dto.getSettlementId(), dto.getAmount());
        return record.getId();
    }

    @Override
    public PaymentRecord getDetail(Long id) {
        PaymentRecord record = getById(id);
        if (record == null) {
            throw new BusinessException(ResultCode.NOT_FOUND, "付款记录不存在");
        }
        return record;
    }

    @Override
    public List<PaymentRecord> getBySettlementId(Long settlementId) {
        LambdaQueryWrapper<PaymentRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PaymentRecord::getSettlementId, settlementId);
        wrapper.orderByDesc(PaymentRecord::getCreatedAt);
        return list(wrapper);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void confirmPayment(Long id) {
        PaymentRecord record = getById(id);
        if (record == null) {
            throw new BusinessException(ResultCode.NOT_FOUND, "付款记录不存在");
        }
        if (!PayStatusEnum.PENDING.getCode().equals(record.getPayStatus())) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "只有待支付状态可以确认付款");
        }
        record.setPayStatus(PayStatusEnum.PAID.getCode());
        record.setPayTime(LocalDateTime.now());
        updateById(record);

        SettlementBill bill = settlementBillMapper.selectById(record.getSettlementId());
        BigDecimal paidAmount = bill.getPaidAmount() != null ? bill.getPaidAmount() : BigDecimal.ZERO;
        paidAmount = paidAmount.add(record.getAmount());
        bill.setPaidAmount(paidAmount);

        if (paidAmount.compareTo(bill.getTotalAmount()) >= 0) {
            bill.setStatus(SettlementStatusEnum.FULLY_PAID.getCode());
        } else {
            bill.setStatus(SettlementStatusEnum.PARTIAL_PAID.getCode());
        }
        settlementBillMapper.updateById(bill);

        log.info("付款确认成功, paymentId={}, settlementId={}, paidAmount={}, totalAmount={}",
                id, record.getSettlementId(), paidAmount, bill.getTotalAmount());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void markFailed(Long id, String reason) {
        PaymentRecord record = getById(id);
        if (record == null) {
            throw new BusinessException(ResultCode.NOT_FOUND, "付款记录不存在");
        }
        if (!PayStatusEnum.PENDING.getCode().equals(record.getPayStatus())) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "只有待支付状态可以标记失败");
        }
        record.setPayStatus(PayStatusEnum.FAILED.getCode());
        record.setRemark(reason);
        updateById(record);
        log.info("付款标记失败, paymentId={}, reason={}", id, reason);
    }
}
