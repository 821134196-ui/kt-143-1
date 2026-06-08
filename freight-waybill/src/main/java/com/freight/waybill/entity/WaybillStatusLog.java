package com.freight.waybill.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.freight.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_waybill_status_log")
public class WaybillStatusLog extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private Long waybillId;

    private Integer fromStatus;

    private Integer toStatus;

    private Long operatorId;

    private String operatorType;

    private String reason;
}
