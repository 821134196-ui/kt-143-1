package com.freight.analytics.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.freight.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_route_analytics")
public class RouteAnalytics extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private LocalDate statDate;

    private String fromCity;

    private String toCity;

    private Long orderCount;

    private BigDecimal totalAmount;
}
