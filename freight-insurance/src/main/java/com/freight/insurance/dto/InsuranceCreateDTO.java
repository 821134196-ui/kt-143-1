package com.freight.insurance.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class InsuranceCreateDTO {

    @NotNull(message = "运单ID不能为空")
    private Long waybillId;

    @NotNull(message = "货主ID不能为空")
    private Long cargoOwnerId;

    @NotNull(message = "承运方ID不能为空")
    private Long carrierId;

    private String policyNo;

    @NotBlank(message = "保险公司名称不能为空")
    private String insurerName;

    @NotNull(message = "投保金额不能为空")
    private BigDecimal insuredAmount;

    @NotNull(message = "保费不能为空")
    private BigDecimal premium;

    @NotNull(message = "保障开始时间不能为空")
    private LocalDateTime coverageStartAt;

    @NotNull(message = "保障结束时间不能为空")
    private LocalDateTime coverageEndAt;

    private String terms;
}
