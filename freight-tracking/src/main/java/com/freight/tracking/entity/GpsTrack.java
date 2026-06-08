package com.freight.tracking.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.freight.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName(value = "t_gps_track", autoResultMap = true)
public class GpsTrack extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private Long waybillId;

    private Long vehicleId;

    private BigDecimal lat;

    private BigDecimal lon;

    private BigDecimal speed;

    private BigDecimal heading;

    private BigDecimal altitude;

    private LocalDateTime timestamp;

    private BigDecimal accuracy;
}
