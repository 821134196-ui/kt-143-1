package com.freight.settlement.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.freight.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName(value = "t_settlement_bill", autoResultMap = true)
public class SettlementBill extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private String settlementNo;

    private Long waybillId;

    private Long cargoOwnerId;

    private Long carrierId;

    private BigDecimal totalAmount;

    private BigDecimal paidAmount;

    private Integer status;

    private LocalDate dueDate;

    private Integer paymentTerms;

    private String remark;
}
