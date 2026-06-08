package com.freight.tracking.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class FenceCreateDTO {

    @NotNull(message = "运单ID不能为空")
    private Long waybillId;

    @NotBlank(message = "围栏名称不能为空")
    private String fenceName;

    @NotNull(message = "围栏类型不能为空")
    private Integer fenceType;

    private BigDecimal centerLat;

    private BigDecimal centerLon;

    private List<BigDecimal> vertexLats;

    private List<BigDecimal> vertexLons;

    private BigDecimal radiusKm;

    @NotNull(message = "触发类型不能为空")
    private Integer triggerType;

    private String remark;
}
