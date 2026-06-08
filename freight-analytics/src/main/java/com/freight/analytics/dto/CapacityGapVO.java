package com.freight.analytics.dto;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;

@Data
public class CapacityGapVO implements Serializable {

    private static final long serialVersionUID = 1L;

    private String fromCity;

    private String toCity;

    private LocalDate date;

    private Long demandCount;

    private Long availableCapacity;

    private Long gapCount;

    private String alertLevel;
}
