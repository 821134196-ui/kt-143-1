package com.freight.insurance.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.freight.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName(value = "t_cargo_insurance", autoResultMap = true)
public class CargoInsurance extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private String insuranceNo;

    private Long waybillId;

    private Long cargoOwnerId;

    private Long carrierId;

    private String policyNo;

    private String insurerName;

    private BigDecimal insuredAmount;

    private BigDecimal premium;

    private LocalDateTime coverageStartAt;

    private LocalDateTime coverageEndAt;

    private Integer status;

    private String terms;
}
