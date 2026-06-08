package com.freight.carrier.dto;

import com.freight.common.entity.PageQuery;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class DriverQueryDTO extends PageQuery {

    private Long carrierId;

    private String driverName;

    private String phone;

    private Integer status;

    private String keyword;
}
