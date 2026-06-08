package com.freight.cargo.dto;

import com.freight.common.entity.PageQuery;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class ShipmentDemandQueryDTO extends PageQuery {

    private Long cargoOwnerId;

    private Integer status;

    private Integer cargoType;

    private String loadingCity;

    private String unloadingCity;

    private String keyword;
}
