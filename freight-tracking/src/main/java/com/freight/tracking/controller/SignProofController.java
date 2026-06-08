package com.freight.tracking.controller;

import com.freight.common.result.ApiResponse;
import com.freight.tracking.dto.SignProofDTO;
import com.freight.tracking.entity.ProofOfDelivery;
import com.freight.tracking.service.ProofOfDeliveryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@Tag(name = "在途追踪-签收凭证管理")
@RestController
@RequestMapping("/api/tracking/sign-proof")
@RequiredArgsConstructor
public class SignProofController {

    private final ProofOfDeliveryService proofOfDeliveryService;

    @Operation(summary = "上传签收凭证")
    @PostMapping
    public ApiResponse<Long> createProof(@Valid @RequestBody SignProofDTO dto) {
        return ApiResponse.success(proofOfDeliveryService.createProof(dto));
    }

    @Operation(summary = "获取签收凭证详情")
    @GetMapping("/{id}")
    public ApiResponse<ProofOfDelivery> getProof(@PathVariable Long id) {
        return ApiResponse.success(proofOfDeliveryService.getProof(id));
    }

    @Operation(summary = "根据运单ID查询签收凭证")
    @GetMapping("/waybill/{waybillId}")
    public ApiResponse<ProofOfDelivery> getByWaybill(@PathVariable Long waybillId) {
        return ApiResponse.success(proofOfDeliveryService.getByWaybill(waybillId));
    }

    @Operation(summary = "更新签收凭证")
    @PutMapping("/{id}")
    public ApiResponse<Void> updateProof(@PathVariable Long id, @Valid @RequestBody SignProofDTO dto) {
        proofOfDeliveryService.updateProof(id, dto);
        return ApiResponse.success();
    }

    @Operation(summary = "删除签收凭证")
    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteProof(@PathVariable Long id) {
        proofOfDeliveryService.deleteProof(id);
        return ApiResponse.success();
    }
}
