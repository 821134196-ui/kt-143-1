package com.freight.settlement.controller;

import com.freight.common.annotation.Idempotent;
import com.freight.common.result.ApiResponse;
import com.freight.settlement.dto.PaymentCreateDTO;
import com.freight.settlement.entity.PaymentRecord;
import com.freight.settlement.service.PaymentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "付款管理")
@RestController
@RequestMapping("/api/settlement/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @Operation(summary = "创建付款记录（支持分批付款）")
    @PostMapping
    @Idempotent(key = "#dto.settlementId + '_' + #dto.batchNo", expire = 30)
    public ApiResponse<Long> createPayment(@Valid @RequestBody PaymentCreateDTO dto) {
        return ApiResponse.success(paymentService.createPayment(dto));
    }

    @Operation(summary = "获取付款记录详情")
    @GetMapping("/{id}")
    public ApiResponse<PaymentRecord> getDetail(@PathVariable Long id) {
        return ApiResponse.success(paymentService.getDetail(id));
    }

    @Operation(summary = "获取结算单下的付款记录列表")
    @GetMapping("/settlement/{settlementId}")
    public ApiResponse<List<PaymentRecord>> getBySettlementId(@PathVariable Long settlementId) {
        return ApiResponse.success(paymentService.getBySettlementId(settlementId));
    }

    @Operation(summary = "确认付款成功")
    @PostMapping("/{id}/confirm")
    @Idempotent(key = "'payment_confirm_' + #id", expire = 10)
    public ApiResponse<Void> confirmPayment(@PathVariable Long id) {
        paymentService.confirmPayment(id);
        return ApiResponse.success();
    }

    @Operation(summary = "标记付款失败")
    @PostMapping("/{id}/fail")
    public ApiResponse<Void> markFailed(@PathVariable Long id,
                                        @RequestParam(required = false) String reason) {
        paymentService.markFailed(id, reason);
        return ApiResponse.success();
    }
}
