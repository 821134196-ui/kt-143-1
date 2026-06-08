package com.freight.waybill.dto;

import com.freight.common.entity.PageQuery;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class WaybillQueryDTO extends PageQuery {

    private String waybillNo;

    private Long cargoOwnerId;

    private Long carrierId;

    private Long driverId;

    private Long vehicleId;

    private Integer status;

    private String loadingCity;

    private String unloadingCity;

    private String keyword;
}
