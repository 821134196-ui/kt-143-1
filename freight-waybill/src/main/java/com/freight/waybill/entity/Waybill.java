package com.freight.waybill.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.freight.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_waybill")
public class Waybill extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private String waybillNo;

    private Long demandId;

    private Long cargoOwnerId;

    private Long carrierId;

    private Long vehicleId;

    private Long driverId;

    private Integer status;

    private BigDecimal totalPrice;

    private String loadingAddress;

    private String loadingProvince;

    private String loadingCity;

    private String loadingDistrict;

    private BigDecimal loadingLat;

    private BigDecimal loadingLon;

    private LocalDateTime loadingTime;

    private String unloadingAddress;

    private String unloadingProvince;

    private String unloadingCity;

    private String unloadingDistrict;

    private BigDecimal unloadingLat;

    private BigDecimal unloadingLon;

    private LocalDateTime unloadingTime;

    private LocalDateTime estimatedArrivalTime;

    private LocalDateTime actualArrivalTime;

    private BigDecimal penaltyAmount;

    private String reassignRequestId;

    private String remark;
}
