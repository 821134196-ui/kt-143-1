package com.freight.cargo.controller;

import com.freight.cargo.dto.SelectQuoteDTO;
import com.freight.cargo.dto.ShipmentDemandCreateDTO;
import com.freight.cargo.dto.ShipmentDemandQueryDTO;
import com.freight.cargo.entity.ShipmentDemand;
import com.freight.cargo.service.ShipmentDemandService;
import com.freight.common.annotation.Idempotent;
import com.freight.common.result.ApiResponse;
import com.freight.common.result.PageResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@Tag(name = "货主-发货需求管理")
@RestController
@RequestMapping("/api/cargo-owner/demands")
@RequiredArgsConstructor
public class ShipmentDemandController {

    private final ShipmentDemandService shipmentDemandService;

    @Operation(summary = "创建发货需求")
    @PostMapping
    @Idempotent(key = "#dto.cargoOwnerId + '_' + #dto.cargoName", expire = 10)
    public ApiResponse<Long> createDemand(@Valid @RequestBody ShipmentDemandCreateDTO dto) {
        return ApiResponse.success(shipmentDemandService.createDemand(dto));
    }

    @Operation(summary = "获取需求详情")
    @GetMapping("/{id}")
    public ApiResponse<ShipmentDemand> getDetail(@PathVariable Long id) {
        return ApiResponse.success(shipmentDemandService.getDetail(id));
    }

    @Operation(summary = "分页查询需求列表")
    @GetMapping("/page")
    public ApiResponse<PageResult<ShipmentDemand>> pageQuery(@Valid ShipmentDemandQueryDTO dto) {
        return ApiResponse.success(shipmentDemandService.pageQuery(dto));
    }

    @Operation(summary = "发布需求")
    @PostMapping("/{id}/publish")
    public ApiResponse<Void> publishDemand(@PathVariable Long id) {
        shipmentDemandService.publishDemand(id);
        return ApiResponse.success();
    }

    @Operation(summary = "取消需求")
    @PostMapping("/{id}/cancel")
    public ApiResponse<Void> cancelDemand(@PathVariable Long id, @RequestParam(required = false) String reason) {
        shipmentDemandService.cancelDemand(id, reason);
        return ApiResponse.success();
    }

    @Operation(summary = "选择报价并下单")
    @PostMapping("/select-quote")
    @Idempotent(key = "#dto.demandId + '_' + #dto.quoteId", expire = 30)
    public ApiResponse<Long> selectQuoteAndOrder(@Valid @RequestBody SelectQuoteDTO dto) {
        return ApiResponse.success(shipmentDemandService.selectQuoteAndOrder(dto));
    }
}
