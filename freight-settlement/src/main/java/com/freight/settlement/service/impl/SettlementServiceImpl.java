package com.freight.settlement.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.freight.common.enums.SettlementStatusEnum;
import com.freight.common.exception.BusinessException;
import com.freight.common.result.PageResult;
import com.freight.common.result.ResultCode;
import com.freight.common.util.IdGenerator;
import com.freight.settlement.dto.SettlementQueryDTO;
import com.freight.settlement.entity.PriceDetail;
import com.freight.settlement.entity.SettlementBill;
import com.freight.settlement.mapper.PriceDetailMapper;
import com.freight.settlement.mapper.SettlementBillMapper;
import com.freight.settlement.service.SettlementService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class SettlementServiceImpl extends ServiceImpl<SettlementBillMapper, SettlementBill>
        implements SettlementService {

    private final PriceDetailMapper priceDetailMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createSettlement(SettlementBill bill, List<PriceDetail> details) {
        bill.setSettlementNo(IdGenerator.orderNo("STL"));
        bill.setStatus(SettlementStatusEnum.PENDING.getCode());
        bill.setPaidAmount(BigDecimal.ZERO);
        if (bill.getPaymentTerms() != null && bill.getDueDate() == null) {
            bill.setDueDate(LocalDate.now().plusDays(bill.getPaymentTerms()));
        }
        save(bill);

        if (details != null && !details.isEmpty()) {
            for (PriceDetail detail : details) {
                detail.setSettlementId(bill.getId());
                detail.setWaybillId(bill.getWaybillId());
                priceDetailMapper.insert(detail);
            }
        }

        log.info("结算单创建成功, settlementId={}, settlementNo={}, waybillId={}",
                bill.getId(), bill.getSettlementNo(), bill.getWaybillId());
        return bill.getId();
    }

    @Override
    public SettlementBill getDetail(Long id) {
        SettlementBill bill = getById(id);
        if (bill == null) {
            throw new BusinessException(ResultCode.SETTLEMENT_NOT_FOUND);
        }
        return bill;
    }

    @Override
    public List<PriceDetail> getPriceDetails(Long settlementId) {
        LambdaQueryWrapper<PriceDetail> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PriceDetail::getSettlementId, settlementId);
        wrapper.orderByAsc(PriceDetail::getCreatedAt);
        return priceDetailMapper.selectList(wrapper);
    }

    @Override
    public PageResult<SettlementBill> pageQuery(SettlementQueryDTO dto) {
        LambdaQueryWrapper<SettlementBill> wrapper = new LambdaQueryWrapper<>();
        if (dto.getCargoOwnerId() != null) {
            wrapper.eq(SettlementBill::getCargoOwnerId, dto.getCargoOwnerId());
        }
        if (dto.getCarrierId() != null) {
            wrapper.eq(SettlementBill::getCarrierId, dto.getCarrierId());
        }
        if (dto.getWaybillId() != null) {
            wrapper.eq(SettlementBill::getWaybillId, dto.getWaybillId());
        }
        if (dto.getStatus() != null) {
            wrapper.eq(SettlementBill::getStatus, dto.getStatus());
        }
        if (StringUtils.hasText(dto.getSettlementNo())) {
            wrapper.eq(SettlementBill::getSettlementNo, dto.getSettlementNo());
        }
        if (StringUtils.hasText(dto.getKeyword())) {
            wrapper.and(w -> w.like(SettlementBill::getSettlementNo, dto.getKeyword()));
        }
        wrapper.orderByDesc(SettlementBill::getCreatedAt);

        Page<SettlementBill> page = page(new Page<>(dto.getCurrent(), dto.getSize()), wrapper);
        return PageResult.of(page);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void confirmSettlement(Long id) {
        SettlementBill bill = getById(id);
        if (bill == null) {
            throw new BusinessException(ResultCode.SETTLEMENT_NOT_FOUND);
        }
        if (!SettlementStatusEnum.PENDING.getCode().equals(bill.getStatus())) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "只有待确认状态可以对账确认");
        }
        bill.setStatus(SettlementStatusEnum.CONFIRMED.getCode());
        updateById(bill);
        log.info("结算单对账确认成功, settlementId={}", id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void disputeSettlement(Long id, String reason) {
        SettlementBill bill = getById(id);
        if (bill == null) {
            throw new BusinessException(ResultCode.SETTLEMENT_NOT_FOUND);
        }
        SettlementStatusEnum status = SettlementStatusEnum.of(bill.getStatus());
        if (status == SettlementStatusEnum.FULLY_PAID || status == SettlementStatusEnum.CANCELLED) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "当前状态不允许发起争议");
        }
        bill.setStatus(SettlementStatusEnum.DISPUTED.getCode());
        bill.setRemark(reason);
        updateById(bill);
        log.info("结算单发起争议, settlementId={}, reason={}", id, reason);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void cancelSettlement(Long id, String reason) {
        SettlementBill bill = getById(id);
        if (bill == null) {
            throw new BusinessException(ResultCode.SETTLEMENT_NOT_FOUND);
        }
        SettlementStatusEnum status = SettlementStatusEnum.of(bill.getStatus());
        if (status == SettlementStatusEnum.FULLY_PAID || status == SettlementStatusEnum.CANCELLED) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "当前状态不允许取消");
        }
        bill.setStatus(SettlementStatusEnum.CANCELLED.getCode());
        bill.setRemark(reason);
        updateById(bill);
        log.info("结算单已取消, settlementId={}, reason={}", id, reason);
    }
}
