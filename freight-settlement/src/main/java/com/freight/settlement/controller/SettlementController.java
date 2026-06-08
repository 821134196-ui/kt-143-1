package com.freight.settlement.controller;

import com.freight.common.annotation.Idempotent;
import com.freight.common.result.ApiResponse;
import com.freight.common.result.PageResult;
import com.freight.settlement.dto.SettlementQueryDTO;
import com.freight.settlement.entity.PriceDetail;
import com.freight.settlement.entity.SettlementBill;
import com.freight.settlement.service.SettlementService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "结算单管理")
@RestController
@RequestMapping("/api/settlement/bills")
@RequiredArgsConstructor
public class SettlementController {

    private final SettlementService settlementService;

    @Operation(summary = "获取结算单详情")
    @GetMapping("/{id}")
    public ApiResponse<SettlementBill> getDetail(@PathVariable Long id) {
        return ApiResponse.success(settlementService.getDetail(id));
    }

    @Operation(summary = "获取结算单计价明细")
    @GetMapping("/{id}/details")
    public ApiResponse<List<PriceDetail>> getPriceDetails(@PathVariable Long id) {
        return ApiResponse.success(settlementService.getPriceDetails(id));
    }

    @Operation(summary = "分页查询结算单列表")
    @GetMapping("/page")
    public ApiResponse<PageResult<SettlementBill>> pageQuery(@Valid SettlementQueryDTO dto) {
        return ApiResponse.success(settlementService.pageQuery(dto));
    }

    @Operation(summary = "对账确认结算单")
    @PostMapping("/{id}/confirm")
    @Idempotent(key = "'settlement_confirm_' + #id", expire = 10)
    public ApiResponse<Void> confirmSettlement(@PathVariable Long id) {
        settlementService.confirmSettlement(id);
        return ApiResponse.success();
    }

    @Operation(summary = "发起争议")
    @PostMapping("/{id}/dispute")
    public ApiResponse<Void> disputeSettlement(@PathVariable Long id,
                                               @RequestParam(required = false) String reason) {
        settlementService.disputeSettlement(id, reason);
        return ApiResponse.success();
    }

    @Operation(summary = "取消结算单")
    @PostMapping("/{id}/cancel")
    public ApiResponse<Void> cancelSettlement(@PathVariable Long id,
                                              @RequestParam(required = false) String reason) {
        settlementService.cancelSettlement(id, reason);
        return ApiResponse.success();
    }
}
