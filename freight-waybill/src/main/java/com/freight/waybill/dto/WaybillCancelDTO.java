package com.freight.waybill.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class WaybillCancelDTO {

    @NotNull(message = "运单ID不能为空")
    private Long waybillId;

    private String reason;

    private BigDecimal penaltyAmount;

    private Long operatorId;
}
