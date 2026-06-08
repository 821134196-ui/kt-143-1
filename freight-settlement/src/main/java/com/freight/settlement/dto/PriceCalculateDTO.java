package com.freight.settlement.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
public class PriceCalculateDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotNull(message = "运单ID不能为空")
    private Long waybillId;

    private BigDecimal distanceKm;

    private BigDecimal weight;

    private BigDecimal volume;

    @NotNull(message = "车型不能为空")
    private Integer vehicleType;

    private Boolean loadingFeeRequired;

    private Boolean unloadingFeeRequired;

    private BigDecimal tollFee;

    private BigDecimal waitingHours;

    private BigDecimal insuredAmount;
}
