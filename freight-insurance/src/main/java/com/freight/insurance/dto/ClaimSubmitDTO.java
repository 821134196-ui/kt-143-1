package com.freight.insurance.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ClaimSubmitDTO {

    @NotNull(message = "保单ID不能为空")
    private Long insuranceId;

    @NotNull(message = "运单ID不能为空")
    private Long waybillId;

    @NotNull(message = "索赔人ID不能为空")
    private Long claimantId;

    @NotNull(message = "索赔人类型不能为空")
    private Integer claimantType;

    @NotNull(message = "索赔金额不能为空")
    private BigDecimal claimAmount;

    @NotBlank(message = "货损描述不能为空")
    private String damageDesc;

    private String damagePhotos;
}
