package com.freight.carrier.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class QuoteSubmitDTO {

    @NotNull(message = "需求ID不能为空")
    private Long demandId;

    @NotNull(message = "承运方ID不能为空")
    private Long carrierId;

    private Long vehicleId;

    private Long driverId;

    @NotNull(message = "车辆类型不能为空")
    private Integer vehicleType;

    @NotNull(message = "总报价不能为空")
    @DecimalMin(value = "0.01", message = "总报价必须大于0")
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

    @NotNull(message = "预计出发时间不能为空")
    private LocalDateTime estimatedDepartureTime;

    @NotNull(message = "预计到达时间不能为空")
    private LocalDateTime estimatedArrivalTime;

    private Integer transitHours;

    private String remark;

    private Integer expireHours = 48;
}
