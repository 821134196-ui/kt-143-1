package com.freight.insurance.dto;

import com.freight.common.entity.PageQuery;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class InsuranceQueryDTO extends PageQuery {

    private Long waybillId;

    private Long cargoOwnerId;

    private Long carrierId;

    private String insuranceNo;

    private String policyNo;

    private Integer status;

    private String keyword;
}
