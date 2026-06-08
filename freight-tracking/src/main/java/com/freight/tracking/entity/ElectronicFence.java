package com.freight.tracking.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.freight.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName(value = "t_electronic_fence", autoResultMap = true)
public class ElectronicFence extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private Long waybillId;

    private String fenceName;

    private Integer fenceType;

    private BigDecimal centerLat;

    private BigDecimal centerLon;

    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<BigDecimal> vertexLats;

    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<BigDecimal> vertexLons;

    private BigDecimal radiusKm;

    private Integer triggerType;

    private String remark;
}
