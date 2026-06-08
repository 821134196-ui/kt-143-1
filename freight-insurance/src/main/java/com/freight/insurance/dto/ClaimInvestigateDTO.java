package com.freight.insurance.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ClaimInvestigateDTO {

    @NotNull(message = "理赔单ID不能为空")
    private Long claimId;

    @NotBlank(message = "调查报告不能为空")
    private String investigationReport;
}
