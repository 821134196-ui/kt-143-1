package com.freight.waybill.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.freight.common.enums.WaybillStatusEnum;
import com.freight.common.exception.BusinessException;
import com.freight.common.result.PageResult;
import com.freight.common.result.ResultCode;
import com.freight.common.util.IdGenerator;
import com.freight.waybill.dto.*;
import com.freight.waybill.entity.Waybill;
import com.freight.waybill.mapper.WaybillMapper;
import com.freight.waybill.service.WaybillService;
import com.freight.waybill.statemachine.WaybillStateMachine;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class WaybillServiceImpl extends ServiceImpl<WaybillMapper, Waybill>
        implements WaybillService {

    private final WaybillStateMachine waybillStateMachine;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createWaybill(WaybillCreateDTO dto) {
        Waybill waybill = new Waybill();
        BeanUtils.copyProperties(dto, waybill);
        waybill.setWaybillNo(IdGenerator.orderNo("WB"));
        waybill.setStatus(WaybillStatusEnum.PENDING_ASSIGN.getCode());
        save(waybill);

        waybillStateMachine.transit(waybill, WaybillStatusEnum.PENDING_ACCEPT,
                dto.getCargoOwnerId(), "CARGO_OWNER", "系统自动派单");
        updateById(waybill);

        log.info("运单创建成功, waybillId={}, waybillNo={}", waybill.getId(), waybill.getWaybillNo());
        return waybill.getId();
    }

    @Override
    public Waybill getDetail(Long id) {
        Waybill waybill = getById(id);
        if (waybill == null) {
            throw new BusinessException(ResultCode.WAYBILL_NOT_FOUND);
        }
        return waybill;
    }

    @Override
    public PageResult<Waybill> pageQuery(WaybillQueryDTO dto) {
        LambdaQueryWrapper<Waybill> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(dto.getWaybillNo())) {
            wrapper.eq(Waybill::getWaybillNo, dto.getWaybillNo());
        }
        if (dto.getCargoOwnerId() != null) {
            wrapper.eq(Waybill::getCargoOwnerId, dto.getCargoOwnerId());
        }
        if (dto.getCarrierId() != null) {
            wrapper.eq(Waybill::getCarrierId, dto.getCarrierId());
        }
        if (dto.getDriverId() != null) {
            wrapper.eq(Waybill::getDriverId, dto.getDriverId());
        }
        if (dto.getVehicleId() != null) {
            wrapper.eq(Waybill::getVehicleId, dto.getVehicleId());
        }
        if (dto.getStatus() != null) {
            wrapper.eq(Waybill::getStatus, dto.getStatus());
        }
        if (StringUtils.hasText(dto.getLoadingCity())) {
            wrapper.eq(Waybill::getLoadingCity, dto.getLoadingCity());
        }
        if (StringUtils.hasText(dto.getUnloadingCity())) {
            wrapper.eq(Waybill::getUnloadingCity, dto.getUnloadingCity());
        }
        if (StringUtils.hasText(dto.getKeyword())) {
            wrapper.and(w -> w.like(Waybill::getWaybillNo, dto.getKeyword())
                    .or().like(Waybill::getLoadingAddress, dto.getKeyword())
                    .or().like(Waybill::getUnloadingAddress, dto.getKeyword()));
        }
        wrapper.orderByDesc(Waybill::getCreatedAt);

        Page<Waybill> page = page(new Page<>(dto.getCurrent(), dto.getSize()), wrapper);
        return PageResult.of(page);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void acceptWaybill(Long id, Long operatorId) {
        Waybill waybill = getDetail(id);
        waybillStateMachine.transit(waybill, WaybillStatusEnum.IN_TRANSIT,
                operatorId, "CARRIER", "承运方接单");
        waybill.setLoadingTime(LocalDateTime.now());
        updateById(waybill);
        log.info("承运方接单成功, waybillId={}, carrierId={}", id, waybill.getCarrierId());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void rejectWaybill(Long id, Long operatorId, String reason) {
        Waybill waybill = getDetail(id);
        waybillStateMachine.transit(waybill, WaybillStatusEnum.CARRIER_REJECTED,
                operatorId, "CARRIER", reason);
        updateById(waybill);
        log.info("承运方拒单成功, waybillId={}, carrierId={}, reason={}", id, waybill.getCarrierId(), reason);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void startTransit(Long id, Long operatorId) {
        Waybill waybill = getDetail(id);
        if (!WaybillStatusEnum.IN_TRANSIT.getCode().equals(waybill.getStatus())) {
            waybillStateMachine.transit(waybill, WaybillStatusEnum.IN_TRANSIT,
                    operatorId, "CARRIER", "开始运输");
            updateById(waybill);
        }
        log.info("运单开始运输, waybillId={}", id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void reportException(Long id, Long operatorId, String reason) {
        Waybill waybill = getDetail(id);
        waybillStateMachine.transit(waybill, WaybillStatusEnum.EXCEPTION,
                operatorId, "CARRIER", reason);
        updateById(waybill);
        log.info("运单上报异常, waybillId={}, reason={}", id, reason);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void resolveException(Long id, Long operatorId, String reason) {
        Waybill waybill = getDetail(id);
        waybillStateMachine.transit(waybill, WaybillStatusEnum.IN_TRANSIT,
                operatorId, "DISPATCHER", reason);
        updateById(waybill);
        log.info("运单异常已解决, waybillId={}, reason={}", id, reason);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void signWaybill(WaybillSignDTO dto) {
        Waybill waybill = getDetail(dto.getWaybillId());
        waybillStateMachine.transit(waybill, WaybillStatusEnum.DELIVERED,
                dto.getOperatorId(), "CARGO_OWNER", dto.getSignRemark());
        waybill.setUnloadingTime(LocalDateTime.now());
        waybill.setActualArrivalTime(dto.getActualArrivalTime() != null ? dto.getActualArrivalTime() : LocalDateTime.now());
        updateById(waybill);
        log.info("运单签收成功, waybillId={}", dto.getWaybillId());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void cancelWaybill(WaybillCancelDTO dto) {
        Waybill waybill = getDetail(dto.getWaybillId());
        WaybillStatusEnum currentStatus = WaybillStatusEnum.of(waybill.getStatus());
        if (currentStatus == null || !currentStatus.canCancel()) {
            throw new BusinessException(ResultCode.WAYBILL_CANCEL_FAILED, "当前状态不允许取消运单");
        }
        waybillStateMachine.transit(waybill, WaybillStatusEnum.CANCELLED,
                dto.getOperatorId(), "SYSTEM", dto.getReason());
        if (dto.getPenaltyAmount() != null) {
            waybill.setPenaltyAmount(dto.getPenaltyAmount());
        }
        updateById(waybill);
        log.info("运单取消成功, waybillId={}, reason={}", dto.getWaybillId(), dto.getReason());
    }
}
