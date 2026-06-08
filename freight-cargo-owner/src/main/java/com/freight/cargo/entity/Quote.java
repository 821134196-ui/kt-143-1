package com.freight.cargo.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.freight.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_quote")
public class Quote extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private String quoteNo;

    private Long demandId;

    private Long carrierId;

    private Long vehicleId;

    private Long driverId;

    private Integer vehicleType;

    private BigDecimal totalPrice;

    private BigDecimal distanceKm;

    private BigDecimal pricePerKm;

    private BigDecimal pricePerWeightTon;

    private BigDecimal pricePerVolumeCbm;

    private BigDecimal loadingFee;

    private BigDecimal unloadingFee;

    private BigDecimal tollFee;

    private BigDecimal waitingFee;

    private BigDecimal otherFee;

    private BigDecimal insuranceFee;

    private String feeBreakdown;

    private LocalDateTime estimatedDepartureTime;

    private LocalDateTime estimatedArrivalTime;

    private Integer transitHours;

    private String remark;

    private Integer status;

    private LocalDateTime expireTime;
}
