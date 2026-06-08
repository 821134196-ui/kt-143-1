package com.freight.carrier.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.freight.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;
import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName(value = "t_driver", autoResultMap = true)
public class Driver extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private Long carrierId;

    private String driverName;

    private String idCard;

    private String idCardFrontUrl;

    private String idCardBackUrl;

    private String phone;

    private String drivingLicenseNo;

    private String drivingLicenseType;

    private String drivingLicenseUrl;

    private LocalDate drivingLicenseExpireDate;

    private String qualificationCertificateNo;

    private String qualificationCertificateUrl;

    private LocalDate qualificationExpireDate;

    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<Long> bindVehicleIds;

    private Integer status;

    private String remark;
}
