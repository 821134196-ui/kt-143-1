package com.freight.carrier.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.freight.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName(value = "t_capacity_publish", autoResultMap = true)
public class CapacityPublish extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private String capacityNo;

    private Long carrierId;

    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<Long> vehicleIds;

    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<Long> driverIds;

    private Integer vehicleType;

    private String departureProvince;

    private String departureCity;

    private String departureDistrict;

    private String departureAddress;

    private BigDecimal departureLat;

    private BigDecimal departureLon;

    private String arrivalProvince;

    private String arrivalCity;

    private String arrivalDistrict;

    private String arrivalAddress;

    private BigDecimal arrivalLat;

    private BigDecimal arrivalLon;

    private LocalDateTime availableStartTime;

    private LocalDateTime availableEndTime;

    private BigDecimal availableWeight;

    private BigDecimal availableVolume;

    private BigDecimal expectedPricePerKm;

    private BigDecimal expectedPricePerWeightTon;

    private BigDecimal expectedPricePerVolumeCbm;

    private Integer status;

    private String remark;
}
