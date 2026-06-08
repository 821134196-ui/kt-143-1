package com.freight.settlement.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.freight.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName(value = "t_surcharge", autoResultMap = true)
public class Surcharge extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private String surchargeCode;

    private String surchargeName;

    private Integer calcType;

    private BigDecimal amountOrRate;

    private String description;
}
