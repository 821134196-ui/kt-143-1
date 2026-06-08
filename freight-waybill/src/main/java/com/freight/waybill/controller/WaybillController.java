package com.freight.waybill.controller;

import com.freight.common.annotation.Idempotent;
import com.freight.common.result.ApiResponse;
import com.freight.common.result.PageResult;
import com.freight.waybill.dto.*;
import com.freight.waybill.entity.Waybill;
import com.freight.waybill.service.WaybillReassignService;
import com.freight.waybill.service.WaybillService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@Tag(name = "运单管理")
@RestController
@RequestMapping("/api/waybills")
@RequiredArgsConstructor
public class WaybillController {

    private final WaybillService waybillService;
    private final WaybillReassignService waybillReassignService;

    @Operation(summary = "创建运单")
    @PostMapping
    @Idempotent(key = "#dto.demandId + '_' + #dto.carrierId", expire = 30)
    public ApiResponse<Long> createWaybill(@Valid @RequestBody WaybillCreateDTO dto) {
        return ApiResponse.success(waybillService.createWaybill(dto));
    }

    @Operation(summary = "获取运单详情")
    @GetMapping("/{id}")
    public ApiResponse<Waybill> getDetail(@PathVariable Long id) {
        return ApiResponse.success(waybillService.getDetail(id));
    }

    @Operation(summary = "分页查询运单列表")
    @GetMapping("/page")
    public ApiResponse<PageResult<Waybill>> pageQuery(@Valid WaybillQueryDTO dto) {
        return ApiResponse.success(waybillService.pageQuery(dto));
    }

    @Operation(summary = "承运方接单")
    @PostMapping("/{id}/accept")
    public ApiResponse<Void> acceptWaybill(@PathVariable Long id, @RequestParam Long operatorId) {
        waybillService.acceptWaybill(id, operatorId);
        return ApiResponse.success();
    }

    @Operation(summary = "承运方拒单")
    @PostMapping("/{id}/reject")
    public ApiResponse<Void> rejectWaybill(@PathVariable Long id,
                                           @RequestParam Long operatorId,
                                           @RequestParam(required = false) String reason) {
        waybillService.rejectWaybill(id, operatorId, reason);
        return ApiResponse.success();
    }

    @Operation(summary = "开始运输")
    @PostMapping("/{id}/start-transit")
    public ApiResponse<Void> startTransit(@PathVariable Long id, @RequestParam Long operatorId) {
        waybillService.startTransit(id, operatorId);
        return ApiResponse.success();
    }

    @Operation(summary = "上报异常")
    @PostMapping("/{id}/report-exception")
    public ApiResponse<Void> reportException(@PathVariable Long id,
                                             @RequestParam Long operatorId,
                                             @RequestParam String reason) {
        waybillService.reportException(id, operatorId, reason);
        return ApiResponse.success();
    }

    @Operation(summary = "解决异常")
    @PostMapping("/{id}/resolve-exception")
    public ApiResponse<Void> resolveException(@PathVariable Long id,
                                              @RequestParam Long operatorId,
                                              @RequestParam String reason) {
        waybillService.resolveException(id, operatorId, reason);
        return ApiResponse.success();
    }

    @Operation(summary = "运单签收")
    @PostMapping("/sign")
    @Idempotent(key = "#dto.waybillId", expire = 60)
    public ApiResponse<Void> signWaybill(@Valid @RequestBody WaybillSignDTO dto) {
        waybillService.signWaybill(dto);
        return ApiResponse.success();
    }

    @Operation(summary = "取消运单")
    @PostMapping("/cancel")
    @Idempotent(key = "#dto.waybillId", expire = 60)
    public ApiResponse<Void> cancelWaybill(@Valid @RequestBody WaybillCancelDTO dto) {
        waybillService.cancelWaybill(dto);
        return ApiResponse.success();
    }

    @Operation(summary = "运单改派")
    @PostMapping("/reassign")
    @Idempotent(key = "#dto.requestId", expire = 120)
    public ApiResponse<Long> reassignWaybill(@Valid @RequestBody WaybillReassignDTO dto) {
        return ApiResponse.success(waybillReassignService.reassign(dto));
    }
}
