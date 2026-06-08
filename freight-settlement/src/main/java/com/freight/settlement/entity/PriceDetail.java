package com.freight.settlement.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.freight.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName(value = "t_price_detail", autoResultMap = true)
public class PriceDetail extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private Long settlementId;

    private Long waybillId;

    private String feeItemCode;

    private String feeItemName;

    private BigDecimal quantity;

    private BigDecimal unitPrice;

    private BigDecimal amount;

    private String formula;

    private String remark;
}
