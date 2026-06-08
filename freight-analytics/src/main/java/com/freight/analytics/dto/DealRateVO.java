package com.freight.analytics.dto;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class DealRateVO implements Serializable {

    private static final long serialVersionUID = 1L;

    private LocalDate date;

    private Long publishedCount;

    private Long orderedCount;

    private BigDecimal dealRate;
}
