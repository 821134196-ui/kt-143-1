package com.freight.settlement.dto;

import com.freight.common.entity.PageQuery;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class SettlementQueryDTO extends PageQuery {

    private Long cargoOwnerId;

    private Long carrierId;

    private Long waybillId;

    private Integer status;

    private String settlementNo;

    private String keyword;
}
