package com.freight.tracking.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class SignProofDTO {

    @NotNull(message = "运单ID不能为空")
    private Long waybillId;

    private List<String> photoUrls;

    private String signatureUrl;

    @NotBlank(message = "签收人姓名不能为空")
    private String signerName;

    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "签收人电话格式错误")
    private String signerPhone;

    @NotNull(message = "签收时间不能为空")
    private LocalDateTime signTime;

    private String remark;
}
