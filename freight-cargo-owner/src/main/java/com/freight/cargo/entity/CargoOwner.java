package com.freight.cargo.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.freight.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_cargo_owner")
public class CargoOwner extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private String ownerName;

    private String contactName;

    private String contactPhone;

    private String companyName;

    private String businessLicense;

    private String address;

    private String province;

    private String city;

    private String district;

    private Integer certificationStatus;

    private Integer level;

    private Integer creditScore;

    private String remark;
}
