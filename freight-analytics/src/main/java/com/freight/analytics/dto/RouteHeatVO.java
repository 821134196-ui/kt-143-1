package com.freight.analytics.dto;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
public class RouteHeatVO implements Serializable {

    private static final long serialVersionUID = 1L;

    private String fromCity;

    private String toCity;

    private Long orderCount;

    private BigDecimal totalAmount;

    private BigDecimal avgPrice;

    private Integer rank;
}
