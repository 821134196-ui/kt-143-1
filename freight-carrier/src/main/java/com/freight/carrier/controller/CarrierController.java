package com.freight.carrier.controller;

import com.freight.carrier.dto.CarrierCertDTO;
import com.freight.carrier.dto.CarrierQueryDTO;
import com.freight.carrier.entity.Carrier;
import com.freight.carrier.service.CarrierService;
import com.freight.common.annotation.Idempotent;
import com.freight.common.result.ApiResponse;
import com.freight.common.result.PageResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@Tag(name = "承运方-资质管理")
@RestController
@RequestMapping("/api/carrier/carriers")
@RequiredArgsConstructor
public class CarrierController {

    private final CarrierService carrierService;

    @Operation(summary = "提交资质认证")
    @PostMapping("/certification")
    @Idempotent(key = "#dto.carrierId", expire = 10)
    public ApiResponse<Long> submitCertification(@Valid @RequestBody CarrierCertDTO dto) {
        return ApiResponse.success(carrierService.submitCertification(dto));
    }

    @Operation(summary = "获取承运方详情")
    @GetMapping("/{id}")
    public ApiResponse<Carrier> getDetail(@PathVariable Long id) {
        return ApiResponse.success(carrierService.getDetail(id));
    }

    @Operation(summary = "分页查询承运方列表")
    @GetMapping("/page")
    public ApiResponse<PageResult<Carrier>> pageQuery(@Valid CarrierQueryDTO dto) {
        return ApiResponse.success(carrierService.pageQuery(dto));
    }

    @Operation(summary = "审核通过资质认证")
    @PostMapping("/{id}/approve")
    public ApiResponse<Void> approveCertification(@PathVariable Long id,
                                                   @RequestParam(required = false) String remark) {
        carrierService.approveCertification(id, remark);
        return ApiResponse.success();
    }

    @Operation(summary = "审核驳回资质认证")
    @PostMapping("/{id}/reject")
    public ApiResponse<Void> rejectCertification(@PathVariable Long id,
                                                  @RequestParam(required = false) String remark) {
        carrierService.rejectCertification(id, remark);
        return ApiResponse.success();
    }
}
