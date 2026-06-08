package com.freight.tracking.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class GpsTrackUploadDTO {

    private Long waybillId;

    @NotNull(message = "车辆ID不能为空")
    private Long vehicleId;

    @Valid
    @NotEmpty(message = "轨迹点列表不能为空")
    private List<TrackPoint> points;

    @Data
    public static class TrackPoint {

        @NotNull(message = "纬度不能为空")
        private BigDecimal lat;

        @NotNull(message = "经度不能为空")
        private BigDecimal lon;

        private BigDecimal speed;

        private BigDecimal heading;

        private BigDecimal altitude;

        @NotNull(message = "时间戳不能为空")
        private LocalDateTime timestamp;

        private BigDecimal accuracy;
    }
}
