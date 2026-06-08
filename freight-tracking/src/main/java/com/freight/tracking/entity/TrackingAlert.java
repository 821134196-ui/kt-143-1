package com.freight.tracking.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.freight.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName(value = "t_tracking_alert", autoResultMap = true)
public class TrackingAlert extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private Long waybillId;

    private Long vehicleId;

    private Integer alertType;

    private Integer alertLevel;

    private String alertContent;

    private BigDecimal lat;

    private BigDecimal lon;

    private Integer handled;

    private Long handledBy;

    private LocalDateTime handledAt;

    private String handleRemark;
}
