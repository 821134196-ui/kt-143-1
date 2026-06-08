package com.freight.analytics.controller;

import com.freight.analytics.dto.*;
import com.freight.analytics.service.*;
import com.freight.common.result.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Tag(name = "运营统计分析")
@RestController
@RequestMapping("/api/analytics")
@RequiredArgsConstructor
public class AnalyticsController {

    private final DealAnalyticsService dealAnalyticsService;
    private final RouteAnalyticsService routeAnalyticsService;
    private final CarrierRatingService carrierRatingService;
    private final CapacityAlertService capacityAlertService;

    @Operation(summary = "获取成交率趋势统计")
    @GetMapping("/deal-rate")
    public ApiResponse<List<DealRateVO>> getDealRateTrend(AnalyticsQueryDTO dto) {
        return ApiResponse.success(dealAnalyticsService.getDealRateTrend(dto));
    }

    @Operation(summary = "获取TopN热门线路")
    @GetMapping("/routes/top")
    public ApiResponse<List<RouteHeatVO>> getTopHotRoutes(AnalyticsQueryDTO dto) {
        return ApiResponse.success(routeAnalyticsService.getTopHotRoutes(dto));
    }

    @Operation(summary = "获取承运方评分排名")
    @GetMapping("/carriers/rating")
    public ApiResponse<List<CarrierRatingVO>> getCarrierRatingRank(AnalyticsQueryDTO dto) {
        return ApiResponse.success(carrierRatingService.getCarrierRatingRank(dto));
    }

    @Operation(summary = "获取运力缺口预警")
    @GetMapping("/capacity/gap")
    public ApiResponse<List<CapacityGapVO>> getCapacityGapAlerts(AnalyticsQueryDTO dto) {
        return ApiResponse.success(capacityAlertService.getCapacityGapAlerts(dto));
    }
}
