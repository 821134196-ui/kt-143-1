package com.freight.settlement.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.freight.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName(value = "t_payment_record", autoResultMap = true)
public class PaymentRecord extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private Long settlementId;

    private Long waybillId;

    private BigDecimal amount;

    private String payMethod;

    private LocalDateTime payTime;

    private String payer;

    private Integer payStatus;

    private String remark;

    private String batchNo;
}
