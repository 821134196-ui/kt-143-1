package com.freight.cargo.entity;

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
@TableName(value = "t_shipment_demand", autoResultMap = true)
public class ShipmentDemand extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private String demandNo;

    private Long cargoOwnerId;

    private Integer cargoType;

    private BigDecimal totalWeight;

    private BigDecimal totalVolume;

    private Integer packageCount;

    private String cargoName;

    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<Long> cargoItemIds;

    private String loadingAddress;

    private String loadingProvince;

    private String loadingCity;

    private String loadingDistrict;

    private BigDecimal loadingLat;

    private BigDecimal loadingLon;

    private String loadingContact;

    private String loadingPhone;

    private LocalDateTime loadingTimeStart;

    private LocalDateTime loadingTimeEnd;

    private String unloadingAddress;

    private String unloadingProvince;

    private String unloadingCity;

    private String unloadingDistrict;

    private BigDecimal unloadingLat;

    private BigDecimal unloadingLon;

    private String unloadingContact;

    private String unloadingPhone;

    private LocalDateTime deliveryDeadline;

    private Integer expectedVehicleType;

    private Integer vehicleCount;

    private BigDecimal budgetPrice;

    private String priceType;

    private String insuranceRequired;

    private BigDecimal insuredAmount;

    private String remark;

    private String attachments;

    private Integer status;

    private Long selectedQuoteId;

    private Long selectedCarrierId;

    private Long waybillId;

    private LocalDateTime expireTime;
}
