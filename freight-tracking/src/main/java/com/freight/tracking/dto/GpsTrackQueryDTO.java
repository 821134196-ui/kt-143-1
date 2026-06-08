package com.freight.tracking.dto;

import com.freight.common.entity.PageQuery;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
public class GpsTrackQueryDTO extends PageQuery {

    @NotNull(message = "运单ID不能为空")
    private Long waybillId;

    @NotNull(message = "开始时间不能为空")
    private LocalDateTime startTime;

    @NotNull(message = "结束时间不能为空")
    private LocalDateTime endTime;
}
