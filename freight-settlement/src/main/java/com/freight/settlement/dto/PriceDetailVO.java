package com.freight.settlement.dto;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
public class PriceDetailVO implements Serializable {

    private static final long serialVersionUID = 1L;

    private String feeItemCode;

    private String feeItemName;

    private String formula;

    private BigDecimal amount;
}
