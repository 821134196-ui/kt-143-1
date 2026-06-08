package com.freight.analytics.dto;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
public class DashboardOverviewVO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long totalOrders;

    private Long inTransitOrders;

    private Long todayNewOrders;

    private BigDecimal totalDealAmount;

    private BigDecimal monthDealAmount;

    private Long totalCarriers;

    private Long totalCargoOwners;
}
