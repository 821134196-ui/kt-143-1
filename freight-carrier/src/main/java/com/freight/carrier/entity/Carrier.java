package com.freight.carrier.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.freight.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_carrier")
public class Carrier extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private String carrierName;

    private String contactName;

    private String contactPhone;

    private String companyName;

    private String businessLicense;

    private String businessLicenseUrl;

    private String roadTransportPermit;

    private String roadTransportPermitUrl;

    private String legalPersonName;

    private String legalPersonIdCard;

    private String legalPersonIdCardFrontUrl;

    private String legalPersonIdCardBackUrl;

    private String address;

    private String province;

    private String city;

    private String district;

    private Integer certificationStatus;

    private String certificationRemark;

    private Integer level;

    private Integer creditScore;

    private Integer vehicleCount;

    private Integer driverCount;

    private String remark;
}
