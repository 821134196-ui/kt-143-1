package com.freight.analytics.dto;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
public class CarrierRatingVO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long carrierId;

    private String carrierName;

    private Long totalOrders;

    private BigDecimal onTimeRate;

    private BigDecimal damageRate;

    private BigDecimal avgScore;

    private Long complaintCount;

    private String level;
}
