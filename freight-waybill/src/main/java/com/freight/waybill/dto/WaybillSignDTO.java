package com.freight.waybill.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class WaybillSignDTO {

    @NotNull(message = "运单ID不能为空")
    private Long waybillId;

    private LocalDateTime actualArrivalTime;

    private String signRemark;

    private Long operatorId;
}
