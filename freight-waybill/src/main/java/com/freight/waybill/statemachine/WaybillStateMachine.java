package com.freight.waybill.statemachine;

import com.freight.common.enums.WaybillStatusEnum;
import com.freight.common.exception.BusinessException;
import com.freight.common.result.ResultCode;
import com.freight.waybill.entity.Waybill;
import com.freight.waybill.entity.WaybillStatusLog;
import com.freight.waybill.mapper.WaybillStatusLogMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class WaybillStateMachine {

    private final WaybillStatusLogMapper waybillStatusLogMapper;

    public WaybillStatusEnum transit(Waybill waybill, WaybillStatusEnum targetStatus,
                                     Long operatorId, String operatorType, String reason) {
        WaybillStatusEnum currentStatus = WaybillStatusEnum.of(waybill.getStatus());
        if (currentStatus == null) {
            throw new BusinessException(ResultCode.WAYBILL_STATUS_ILLEGAL, "运单当前状态未知");
        }
        if (!currentStatus.canTransitionTo(targetStatus)) {
            throw new BusinessException(ResultCode.WAYBILL_STATUS_ILLEGAL,
                    String.format("运单状态不允许从 [%s] 流转到 [%s]", currentStatus.getDesc(), targetStatus.getDesc()));
        }

        WaybillStatusLog statusLog = new WaybillStatusLog();
        statusLog.setWaybillId(waybill.getId());
        statusLog.setFromStatus(currentStatus.getCode());
        statusLog.setToStatus(targetStatus.getCode());
        statusLog.setOperatorId(operatorId);
        statusLog.setOperatorType(operatorType);
        statusLog.setReason(reason);
        waybillStatusLogMapper.insert(statusLog);

        waybill.setStatus(targetStatus.getCode());

        log.info("运单状态流转成功, waybillId={}, from={}, to={}, operatorId={}",
                waybill.getId(), currentStatus.getDesc(), targetStatus.getDesc(), operatorId);

        return targetStatus;
    }

    public boolean canTransit(Waybill waybill, WaybillStatusEnum targetStatus) {
        WaybillStatusEnum currentStatus = WaybillStatusEnum.of(waybill.getStatus());
        if (currentStatus == null) {
            return false;
        }
        return currentStatus.canTransitionTo(targetStatus);
    }
}
