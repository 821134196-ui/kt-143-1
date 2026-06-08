package com.freight.carrier.dto;

import com.freight.common.entity.PageQuery;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class CarrierQueryDTO extends PageQuery {

    private String carrierName;

    private String contactPhone;

    private Integer certificationStatus;

    private Integer level;

    private String city;

    private String keyword;
}
