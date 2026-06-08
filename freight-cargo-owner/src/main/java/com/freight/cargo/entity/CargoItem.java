package com.freight.cargo.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.freight.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_cargo_item")
public class CargoItem extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private Long demandId;

    private String cargoName;

    private Integer cargoType;

    private BigDecimal weight;

    private BigDecimal volume;

    private Integer quantity;

    private String unit;

    private BigDecimal declaredValue;

    private String packaging;

    private String specifications;

    private String remark;
}
