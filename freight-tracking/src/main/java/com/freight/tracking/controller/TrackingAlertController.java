package com.freight.tracking.controller;

import com.freight.common.result.ApiResponse;
import com.freight.common.result.PageResult;
import com.freight.tracking.entity.TrackingAlert;
import com.freight.tracking.service.TrackingAlertService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@Tag(name = "在途追踪-告警管理")
@RestController
@RequestMapping("/api/tracking/alerts")
@RequiredArgsConstructor
public class TrackingAlertController {

    private final TrackingAlertService trackingAlertService;

    @Operation(summary = "获取告警详情")
    @GetMapping("/{id}")
    public ApiResponse<TrackingAlert> getAlert(@PathVariable Long id) {
        return ApiResponse.success(trackingAlertService.getAlert(id));
    }

    @Operation(summary = "分页查询运单告警记录")
    @GetMapping("/page")
    public ApiResponse<PageResult<TrackingAlert>> pageByWaybill(
            @RequestParam Long waybillId,
            @RequestParam(defaultValue = "1") Long current,
            @RequestParam(defaultValue = "10") Long size) {
        return ApiResponse.success(trackingAlertService.pageByWaybill(waybillId, current, size));
    }

    @Operation(summary = "处理告警")
    @PostMapping("/{id}/handle")
    public ApiResponse<Void> handleAlert(
            @PathVariable Long id,
            @RequestParam Long userId,
            @RequestParam(required = false) String remark) {
        trackingAlertService.handleAlert(id, userId, remark);
        return ApiResponse.success();
    }
}
