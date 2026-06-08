package com.freight.carrier.controller;

import com.freight.carrier.dto.CapacityPublishDTO;
import com.freight.carrier.dto.CapacityQueryDTO;
import com.freight.carrier.dto.QuoteSubmitDTO;
import com.freight.carrier.entity.CapacityPublish;
import com.freight.carrier.service.CapacityService;
import com.freight.common.annotation.Idempotent;
import com.freight.common.result.ApiResponse;
import com.freight.common.result.PageResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@Tag(name = "承运方-运力与报价")
@RestController
@RequestMapping("/api/carrier/capacity")
@RequiredArgsConstructor
public class CapacityController {

    private final CapacityService capacityService;

    @Operation(summary = "发布运力")
    @PostMapping("/publish")
    @Idempotent(key = "#dto.carrierId + '_' + #dto.departureCity + '_' + #dto.arrivalCity", expire = 10)
    public ApiResponse<Long> publishCapacity(@Valid @RequestBody CapacityPublishDTO dto) {
        return ApiResponse.success(capacityService.publishCapacity(dto));
    }

    @Operation(summary = "下线运力")
    @PostMapping("/{id}/offline")
    public ApiResponse<Void> offlineCapacity(@PathVariable Long id) {
        capacityService.offlineCapacity(id);
        return ApiResponse.success();
    }

    @Operation(summary = "获取运力详情")
    @GetMapping("/{id}")
    public ApiResponse<CapacityPublish> getDetail(@PathVariable Long id) {
        return ApiResponse.success(capacityService.getDetail(id));
    }

    @Operation(summary = "分页查询运力列表")
    @GetMapping("/page")
    public ApiResponse<PageResult<CapacityPublish>> pageQuery(@Valid CapacityQueryDTO dto) {
        return ApiResponse.success(capacityService.pageQuery(dto));
    }

    @Operation(summary = "提交报价")
    @PostMapping("/quote")
    @Idempotent(key = "#dto.demandId + '_' + #dto.carrierId", expire = 30)
    public ApiResponse<Long> submitQuote(@Valid @RequestBody QuoteSubmitDTO dto) {
        return ApiResponse.success(capacityService.submitQuote(dto));
    }
}
