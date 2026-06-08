package com.freight.insurance.controller;

import com.freight.common.annotation.Idempotent;
import com.freight.common.result.ApiResponse;
import com.freight.common.result.PageResult;
import com.freight.insurance.dto.InsuranceCreateDTO;
import com.freight.insurance.dto.InsuranceQueryDTO;
import com.freight.insurance.entity.CargoInsurance;
import com.freight.insurance.service.CargoInsuranceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@Tag(name = "货运险保单管理")
@RestController
@RequestMapping("/api/insurance/policies")
@RequiredArgsConstructor
public class InsuranceController {

    private final CargoInsuranceService cargoInsuranceService;

    @Operation(summary = "创建货运险保单")
    @PostMapping
    @Idempotent(key = "'insurance_create_' + #dto.waybillId", expire = 10)
    public ApiResponse<Long> createInsurance(@Valid @RequestBody InsuranceCreateDTO dto) {
        return ApiResponse.success(cargoInsuranceService.createInsurance(dto));
    }

    @Operation(summary = "获取保单详情")
    @GetMapping("/{id}")
    public ApiResponse<CargoInsurance> getDetail(@PathVariable Long id) {
        return ApiResponse.success(cargoInsuranceService.getDetail(id));
    }

    @Operation(summary = "分页查询保单列表")
    @GetMapping("/page")
    public ApiResponse<PageResult<CargoInsurance>> pageQuery(@Valid InsuranceQueryDTO dto) {
        return ApiResponse.success(cargoInsuranceService.pageQuery(dto));
    }

    @Operation(summary = "保单生效")
    @PostMapping("/{id}/activate")
    @Idempotent(key = "'insurance_activate_' + #id", expire = 10)
    public ApiResponse<Void> activate(@PathVariable Long id) {
        cargoInsuranceService.activate(id);
        return ApiResponse.success();
    }

    @Operation(summary = "保单失效")
    @PostMapping("/{id}/deactivate")
    @Idempotent(key = "'insurance_deactivate_' + #id", expire = 10)
    public ApiResponse<Void> deactivate(@PathVariable Long id) {
        cargoInsuranceService.deactivate(id);
        return ApiResponse.success();
    }
}
