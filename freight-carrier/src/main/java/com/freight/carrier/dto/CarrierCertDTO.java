package com.freight.carrier.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class CarrierCertDTO {

    @NotNull(message = "承运方ID不能为空")
    private Long carrierId;

    @NotBlank(message = "承运方名称不能为空")
    private String carrierName;

    @NotBlank(message = "联系人姓名不能为空")
    private String contactName;

    @NotBlank(message = "联系电话不能为空")
    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "联系电话格式错误")
    private String contactPhone;

    @NotBlank(message = "公司名称不能为空")
    private String companyName;

    @NotBlank(message = "营业执照编号不能为空")
    private String businessLicense;

    @NotBlank(message = "营业执照照片不能为空")
    private String businessLicenseUrl;

    @NotBlank(message = "道路运输经营许可证编号不能为空")
    private String roadTransportPermit;

    @NotBlank(message = "道路运输经营许可证照片不能为空")
    private String roadTransportPermitUrl;

    @NotBlank(message = "法人姓名不能为空")
    private String legalPersonName;

    @NotBlank(message = "法人身份证号不能为空")
    private String legalPersonIdCard;

    @NotBlank(message = "法人身份证正面照片不能为空")
    private String legalPersonIdCardFrontUrl;

    @NotBlank(message = "法人身份证反面照片不能为空")
    private String legalPersonIdCardBackUrl;

    @NotBlank(message = "详细地址不能为空")
    private String address;

    private String province;

    private String city;

    private String district;

    private String remark;
}
