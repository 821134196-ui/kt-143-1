package com.freight.insurance.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.freight.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName(value = "t_cargo_claim", autoResultMap = true)
public class CargoClaim extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private String claimNo;

    private Long insuranceId;

    private Long waybillId;

    private Long claimantId;

    private Integer claimantType;

    private BigDecimal claimAmount;

    private String damageDesc;

    private String damagePhotos;

    private Integer status;

    private String investigationReport;

    private BigDecimal approveAmount;

    private String rejectReason;

    private BigDecimal paidAmount;

    private LocalDateTime closedAt;
}
