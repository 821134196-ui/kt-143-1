package com.freight.carrier.dto;

import com.freight.common.entity.PageQuery;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class CapacityQueryDTO extends PageQuery {

    private Long carrierId;

    private Integer vehicleType;

    private String departureCity;

    private String arrivalCity;

    private Integer status;

    private String keyword;
}
