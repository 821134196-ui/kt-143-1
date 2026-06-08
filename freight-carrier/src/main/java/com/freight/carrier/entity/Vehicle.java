package com.freight.carrier.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.freight.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_vehicle")
public class Vehicle extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private Long carrierId;

    private String plateNumber;

    private Integer vehicleType;

    private String vehicleBrand;

    private String vehicleModel;

    private String vehicleColor;

    private BigDecimal loadWeight;

    private BigDecimal loadVolume;

    private BigDecimal vehicleLength;

    private BigDecimal vehicleWidth;

    private BigDecimal vehicleHeight;

    private String drivingLicenseUrl;

    private String vehicleLicenseUrl;

    private String insuranceUrl;

    private LocalDate insuranceExpireDate;

    private LocalDate annualInspectionExpireDate;

    private Integer status;

    private String remark;
}
