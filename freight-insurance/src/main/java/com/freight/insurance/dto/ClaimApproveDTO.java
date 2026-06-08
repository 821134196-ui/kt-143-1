package com.freight.insurance.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ClaimApproveDTO {

    @NotNull(message = "理赔单ID不能为空")
    private Long claimId;

    @NotNull(message = "是否通过不能为空")
    private Boolean approved;

    private BigDecimal approveAmount;

    private String rejectReason;
}
