package com.freight.settlement.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
public class PaymentCreateDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotNull(message = "结算单ID不能为空")
    private Long settlementId;

    @NotNull(message = "付款金额不能为空")
    private BigDecimal amount;

    private String payMethod;

    private String payer;

    private String remark;

    private String batchNo;
}
