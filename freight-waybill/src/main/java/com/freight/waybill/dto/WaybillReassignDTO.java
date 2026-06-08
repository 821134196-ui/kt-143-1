package com.freight.waybill.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class WaybillReassignDTO {

    @NotBlank(message = "改派请求ID不能为空")
    private String requestId;

    @NotNull(message = "运单ID不能为空")
    private Long waybillId;

    @NotNull(message = "新承运方ID不能为空")
    private Long newCarrierId;

    private Long newVehicleId;

    private Long newDriverId;

    private BigDecimal penaltyAmount;

    private String reason;

    private Long operatorId;
}
