package com.freight.tracking.controller;

import com.freight.common.result.ApiResponse;
import com.freight.tracking.dto.GpsTrackQueryDTO;
import com.freight.tracking.dto.GpsTrackUploadDTO;
import com.freight.tracking.entity.GpsTrack;
import com.freight.tracking.service.GpsTrackService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@Tag(name = "在途追踪-GPS轨迹管理")
@RestController
@RequestMapping("/api/tracking/gps")
@RequiredArgsConstructor
public class GpsTrackController {

    private final GpsTrackService gpsTrackService;

    @Operation(summary = "单条轨迹上报")
    @PostMapping("/upload")
    public ApiResponse<Void> uploadTrack(@Valid @RequestBody GpsTrackUploadDTO dto) {
        gpsTrackService.uploadTrack(dto);
        return ApiResponse.success();
    }

    @Operation(summary = "批量轨迹上报（异步）")
    @PostMapping("/batch-upload")
    public ApiResponse<Void> batchUploadTrack(@Valid @RequestBody GpsTrackUploadDTO dto) {
        gpsTrackService.batchUploadTrack(dto);
        return ApiResponse.success();
    }

    @Operation(summary = "按时间范围查询轨迹")
    @GetMapping("/list")
    public ApiResponse<List<GpsTrack>> queryTrack(@Valid GpsTrackQueryDTO dto) {
        return ApiResponse.success(gpsTrackService.queryTrack(dto));
    }

    @Operation(summary = "计算运单行驶里程")
    @GetMapping("/mileage/{waybillId}")
    public ApiResponse<BigDecimal> calculateMileage(@PathVariable Long waybillId) {
        return ApiResponse.success(gpsTrackService.calculateMileage(waybillId));
    }
}
