package com.freight.settlement.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.freight.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName(value = "t_price_rule", autoResultMap = true)
public class PriceRule extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private String ruleName;

    private Integer ruleType;

    private Integer vehicleType;

    private BigDecimal minValue;

    private BigDecimal maxValue;

    private BigDecimal unitPrice;

    private LocalDateTime effectiveFrom;

    private LocalDateTime effectiveTo;

    private String remark;
}
