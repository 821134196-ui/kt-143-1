package com.freight.analytics.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.freight.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_daily_analytics")
public class DailyAnalytics extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private LocalDate statDate;

    private Long orderCount;

    private BigDecimal orderAmount;

    private Long newCarrierCount;

    private Long newOwnerCount;

    private BigDecimal dealRate;
}
