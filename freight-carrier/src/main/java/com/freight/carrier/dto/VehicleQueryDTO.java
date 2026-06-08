package com.freight.carrier.dto;

import com.freight.common.entity.PageQuery;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class VehicleQueryDTO extends PageQuery {

    private Long carrierId;

    private String plateNumber;

    private Integer vehicleType;

    private Integer status;

    private String keyword;
}
