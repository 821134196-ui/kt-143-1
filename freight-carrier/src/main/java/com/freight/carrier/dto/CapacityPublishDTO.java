package com.freight.carrier.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class CapacityPublishDTO {

    @NotNull(message = "承运方ID不能为空")
    private Long carrierId;

    private List<Long> vehicleIds;

    private List<Long> driverIds;

    @NotNull(message = "车辆类型不能为空")
    private Integer vehicleType;

    @NotBlank(message = "出发城市不能为空")
    private String departureCity;

    private String departureProvince;

    private String departureDistrict;

    @NotBlank(message = "出发详细地址不能为空")
    private String departureAddress;

    @NotNull(message = "出发纬度不能为空")
    private BigDecimal departureLat;

    @NotNull(message = "出发经度不能为空")
    private BigDecimal departureLon;

    @NotBlank(message = "到达城市不能为空")
    private String arrivalCity;

    private String arrivalProvince;

    private String arrivalDistrict;

    @NotBlank(message = "到达详细地址不能为空")
    private String arrivalAddress;

    @NotNull(message = "到达纬度不能为空")
    private BigDecimal arrivalLat;

    @NotNull(message = "到达经度不能为空")
    private BigDecimal arrivalLon;

    @NotNull(message = "可用开始时间不能为空")
    private LocalDateTime availableStartTime;

    @NotNull(message = "可用结束时间不能为空")
    private LocalDateTime availableEndTime;

    @DecimalMin(value = "0.01", message = "可用载重必须大于0")
    private BigDecimal availableWeight;

    @DecimalMin(value = "0.01", message = "可用体积必须大于0")
    private BigDecimal availableVolume;

    private BigDecimal expectedPricePerKm;

    private BigDecimal expectedPricePerWeightTon;

    private BigDecimal expectedPricePerVolumeCbm;

    private String remark;
}
