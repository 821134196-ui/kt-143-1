package com.freight.settlement.dto;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

@Data
public class PriceCalculateResultVO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long waybillId;

    private BigDecimal totalAmount;

    private List<PriceDetailVO> details;
}
