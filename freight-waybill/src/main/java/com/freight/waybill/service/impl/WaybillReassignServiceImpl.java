package com.freight.waybill.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.freight.common.enums.WaybillStatusEnum;
import com.freight.common.exception.BusinessException;
import com.freight.common.result.ResultCode;
import com.freight.waybill.dto.WaybillReassignDTO;
import com.freight.waybill.entity.Waybill;
import com.freight.waybill.entity.WaybillReassign;
import com.freight.waybill.mapper.WaybillMapper;
import com.freight.waybill.mapper.WaybillReassignMapper;
import com.freight.waybill.service.WaybillReassignService;
import com.freight.waybill.statemachine.WaybillStateMachine;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class WaybillReassignServiceImpl extends ServiceImpl<WaybillReassignMapper, WaybillReassign>
        implements WaybillReassignService {

    private final WaybillMapper waybillMapper;
    private final WaybillStateMachine waybillStateMachine;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long reassign(WaybillReassignDTO dto) {
        WaybillReassign existing = getByRequestId(dto.getRequestId());
        if (existing != null) {
            log.info("改派请求重复，直接返回已有记录, requestId={}, reassignId={}", dto.getRequestId(), existing.getId());
            return existing.getId();
        }

        Waybill waybill = waybillMapper.selectById(dto.getWaybillId());
        if (waybill == null) {
            throw new BusinessException(ResultCode.WAYBILL_NOT_FOUND);
        }

        WaybillStatusEnum currentStatus = WaybillStatusEnum.of(waybill.getStatus());
        if (currentStatus == null || !currentStatus.canReassign()) {
            throw new BusinessException(ResultCode.WAYBILL_STATUS_ILLEGAL, "当前状态不允许改派");
        }

        WaybillReassign reassign = new WaybillReassign();
        BeanUtils.copyProperties(dto, reassign);
        reassign.setOldCarrierId(waybill.getCarrierId());
        reassign.setStatus(1);

        try {
            save(reassign);
        } catch (DuplicateKeyException e) {
            log.warn("改派请求ID唯一约束冲突, requestId={}", dto.getRequestId());
            existing = getByRequestId(dto.getRequestId());
            if (existing != null) {
                return existing.getId();
            }
            throw new BusinessException(ResultCode.WAYBILL_ASSIGN_DUPLICATE);
        }

        waybillStateMachine.transit(waybill, WaybillStatusEnum.REASSIGNED,
                dto.getOperatorId(), "DISPATCHER", dto.getReason());
        waybill.setReassignRequestId(dto.getRequestId());
        if (dto.getPenaltyAmount() != null) {
            waybill.setPenaltyAmount(dto.getPenaltyAmount());
        }
        waybillMapper.updateById(waybill);

        waybill.setCarrierId(dto.getNewCarrierId());
        waybill.setVehicleId(dto.getNewVehicleId());
        waybill.setDriverId(dto.getNewDriverId());
        waybillStateMachine.transit(waybill, WaybillStatusEnum.PENDING_ACCEPT,
                dto.getOperatorId(), "SYSTEM", "改派后待新承运方接单");
        waybillMapper.updateById(waybill);

        log.info("运单改派成功, reassignId={}, waybillId={}, oldCarrierId={}, newCarrierId={}",
                reassign.getId(), dto.getWaybillId(), reassign.getOldCarrierId(), dto.getNewCarrierId());

        return reassign.getId();
    }

    @Override
    public WaybillReassign getByRequestId(String requestId) {
        LambdaQueryWrapper<WaybillReassign> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(WaybillReassign::getRequestId, requestId);
        return getOne(wrapper, false);
    }
}
