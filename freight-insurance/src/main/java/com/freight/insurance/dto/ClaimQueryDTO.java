package com.freight.insurance.dto;

import com.freight.common.entity.PageQuery;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class ClaimQueryDTO extends PageQuery {

    private Long insuranceId;

    private Long waybillId;

    private Long claimantId;

    private Integer claimantType;

    private String claimNo;

    private Integer status;

    private String keyword;
}
