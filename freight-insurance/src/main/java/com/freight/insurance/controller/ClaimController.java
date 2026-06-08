package com.freight.insurance.controller;

import com.freight.common.annotation.Idempotent;
import com.freight.common.result.ApiResponse;
import com.freight.common.result.PageResult;
import com.freight.insurance.dto.ClaimApproveDTO;
import com.freight.insurance.dto.ClaimInvestigateDTO;
import com.freight.insurance.dto.ClaimQueryDTO;
import com.freight.insurance.dto.ClaimSubmitDTO;
import com.freight.insurance.entity.CargoClaim;
import com.freight.insurance.service.CargoClaimService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@Tag(name = "理赔单管理")
@RestController
@RequestMapping("/api/insurance/claims")
@RequiredArgsConstructor
public class ClaimController {

    private final CargoClaimService cargoClaimService;

    @Operation(summary = "提交理赔申请")
    @PostMapping
    @Idempotent(key = "'claim_submit_' + #dto.insuranceId + '_' + #dto.waybillId", expire = 10)
    public ApiResponse<Long> submitClaim(@Valid @RequestBody ClaimSubmitDTO dto) {
        return ApiResponse.success(cargoClaimService.submitClaim(dto));
    }

    @Operation(summary = "获取理赔单详情")
    @GetMapping("/{id}")
    public ApiResponse<CargoClaim> getDetail(@PathVariable Long id) {
        return ApiResponse.success(cargoClaimService.getDetail(id));
    }

    @Operation(summary = "分页查询理赔单列表")
    @GetMapping("/page")
    public ApiResponse<PageResult<CargoClaim>> pageQuery(@Valid ClaimQueryDTO dto) {
        return ApiResponse.success(cargoClaimService.pageQuery(dto));
    }

    @Operation(summary = "理赔调查处理")
    @PostMapping("/investigate")
    @Idempotent(key = "'claim_investigate_' + #dto.claimId", expire = 10)
    public ApiResponse<Void> investigate(@Valid @RequestBody ClaimInvestigateDTO dto) {
        cargoClaimService.investigate(dto);
        return ApiResponse.success();
    }

    @Operation(summary = "理赔审核通过/拒绝")
    @PostMapping("/approve")
    @Idempotent(key = "'claim_approve_' + #dto.claimId", expire = 10)
    public ApiResponse<Void> approve(@Valid @RequestBody ClaimApproveDTO dto) {
        cargoClaimService.approve(dto);
        return ApiResponse.success();
    }

    @Operation(summary = "理赔赔付")
    @PostMapping("/{id}/pay")
    @Idempotent(key = "'claim_pay_' + #id", expire = 10)
    public ApiResponse<Void> pay(@PathVariable Long id,
                                 @RequestParam BigDecimal paidAmount) {
        cargoClaimService.pay(id, paidAmount);
        return ApiResponse.success();
    }

    @Operation(summary = "理赔结案")
    @PostMapping("/{id}/close")
    @Idempotent(key = "'claim_close_' + #id", expire = 10)
    public ApiResponse<Void> close(@PathVariable Long id) {
        cargoClaimService.close(id);
        return ApiResponse.success();
    }
}
