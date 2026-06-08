package com.freight.carrier.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class DriverAddDTO {

    @NotNull(message = "承运方ID不能为空")
    private Long carrierId;

    @NotBlank(message = "司机姓名不能为空")
    private String driverName;

    @NotBlank(message = "身份证号不能为空")
    private String idCard;

    @NotBlank(message = "身份证正面照片不能为空")
    private String idCardFrontUrl;

    @NotBlank(message = "身份证反面照片不能为空")
    private String idCardBackUrl;

    @NotBlank(message = "手机号不能为空")
    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "手机号格式错误")
    private String phone;

    @NotBlank(message = "驾驶证号不能为空")
    private String drivingLicenseNo;

    @NotBlank(message = "驾驶证类型不能为空")
    private String drivingLicenseType;

    @NotBlank(message = "驾驶证照片不能为空")
    private String drivingLicenseUrl;

    @NotNull(message = "驾驶证有效期不能为空")
    private LocalDate drivingLicenseExpireDate;

    @NotBlank(message = "从业资格证号不能为空")
    private String qualificationCertificateNo;

    @NotBlank(message = "从业资格证照片不能为空")
    private String qualificationCertificateUrl;

    @NotNull(message = "从业资格证有效期不能为空")
    private LocalDate qualificationExpireDate;

    private List<Long> bindVehicleIds;

    private String remark;
}
