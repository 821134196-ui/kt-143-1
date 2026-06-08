package com.freight.analytics.dto;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;

@Data
public class AnalyticsQueryDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private LocalDate startDate;

    private LocalDate endDate;

    private String dimension;

    private String city;

    private Integer topN;
}
