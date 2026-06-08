package com.freight.carrier.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class VehicleAddDTO {

    @NotNull(message = "承运方ID不能为空")
    private Long carrierId;

    @NotBlank(message = "车牌号不能为空")
    private String plateNumber;

    @NotNull(message = "车辆类型不能为空")
    private Integer vehicleType;

    private String vehicleBrand;

    private String vehicleModel;

    private String vehicleColor;

    @NotNull(message = "载重不能为空")
    @DecimalMin(value = "0.01", message = "载重必须大于0")
    private BigDecimal loadWeight;

    @NotNull(message = "体积不能为空")
    @DecimalMin(value = "0.01", message = "体积必须大于0")
    private BigDecimal loadVolume;

    private BigDecimal vehicleLength;

    private BigDecimal vehicleWidth;

    private BigDecimal vehicleHeight;

    @NotBlank(message = "行驶证照片不能为空")
    private String drivingLicenseUrl;

    @NotBlank(message = "车辆营运证照片不能为空")
    private String vehicleLicenseUrl;

    private String insuranceUrl;

    private LocalDate insuranceExpireDate;

    private LocalDate annualInspectionExpireDate;

    private String remark;
}
