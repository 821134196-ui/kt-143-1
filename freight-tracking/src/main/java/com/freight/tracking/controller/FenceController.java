package com.freight.tracking.controller;

import com.freight.common.result.ApiResponse;
import com.freight.tracking.dto.FenceCreateDTO;
import com.freight.tracking.entity.ElectronicFence;
import com.freight.tracking.service.ElectronicFenceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "在途追踪-电子围栏管理")
@RestController
@RequestMapping("/api/tracking/fences")
@RequiredArgsConstructor
public class FenceController {

    private final ElectronicFenceService electronicFenceService;

    @Operation(summary = "创建电子围栏")
    @PostMapping
    public ApiResponse<Long> createFence(@Valid @RequestBody FenceCreateDTO dto) {
        return ApiResponse.success(electronicFenceService.createFence(dto));
    }

    @Operation(summary = "获取围栏详情")
    @GetMapping("/{id}")
    public ApiResponse<ElectronicFence> getFence(@PathVariable Long id) {
        return ApiResponse.success(electronicFenceService.getFence(id));
    }

    @Operation(summary = "查询运单关联的围栏列表")
    @GetMapping("/waybill/{waybillId}")
    public ApiResponse<List<ElectronicFence>> listByWaybill(@PathVariable Long waybillId) {
        return ApiResponse.success(electronicFenceService.listByWaybill(waybillId));
    }

    @Operation(summary = "更新电子围栏")
    @PutMapping("/{id}")
    public ApiResponse<Void> updateFence(@PathVariable Long id, @Valid @RequestBody FenceCreateDTO dto) {
        electronicFenceService.updateFence(id, dto);
        return ApiResponse.success();
    }

    @Operation(summary = "删除电子围栏")
    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteFence(@PathVariable Long id) {
        electronicFenceService.deleteFence(id);
        return ApiResponse.success();
    }
}
