package com.freight.waybill.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.freight.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_waybill_reassign")
public class WaybillReassign extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private String requestId;

    private Long waybillId;

    private Long oldCarrierId;

    private Long newCarrierId;

    private Long newVehicleId;

    private Long newDriverId;

    private BigDecimal penaltyAmount;

    private Integer status;

    private String reason;

    private Long operatorId;
}
