package com.freight.waybill.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class WaybillCreateDTO {

    @NotNull(message = "需求ID不能为空")
    private Long demandId;

    @NotNull(message = "货主ID不能为空")
    private Long cargoOwnerId;

    @NotNull(message = "承运方ID不能为空")
    private Long carrierId;

    private Long vehicleId;

    private Long driverId;

    @NotNull(message = "总运费不能为空")
    @DecimalMin(value = "0.01", message = "运费必须大于0")
    private BigDecimal totalPrice;

    @NotBlank(message = "装货地址不能为空")
    private String loadingAddress;

    private String loadingProvince;

    private String loadingCity;

    private String loadingDistrict;

    @NotNull(message = "装货纬度不能为空")
    private BigDecimal loadingLat;

    @NotNull(message = "装货经度不能为空")
    private BigDecimal loadingLon;

    private LocalDateTime loadingTime;

    @NotBlank(message = "卸货地址不能为空")
    private String unloadingAddress;

    private String unloadingProvince;

    private String unloadingCity;

    private String unloadingDistrict;

    @NotNull(message = "卸货纬度不能为空")
    private BigDecimal unloadingLat;

    @NotNull(message = "卸货经度不能为空")
    private BigDecimal unloadingLon;

    private LocalDateTime estimatedArrivalTime;

    private String remark;
}
