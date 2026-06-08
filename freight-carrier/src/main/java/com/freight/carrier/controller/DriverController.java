package com.freight.carrier.controller;

import com.freight.carrier.dto.DriverAddDTO;
import com.freight.carrier.dto.DriverQueryDTO;
import com.freight.carrier.entity.Driver;
import com.freight.carrier.service.DriverService;
import com.freight.common.annotation.Idempotent;
import com.freight.common.result.ApiResponse;
import com.freight.common.result.PageResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "承运方-司机管理")
@RestController
@RequestMapping("/api/carrier/drivers")
@RequiredArgsConstructor
public class DriverController {

    private final DriverService driverService;

    @Operation(summary = "添加司机")
    @PostMapping
    @Idempotent(key = "#dto.carrierId + '_' + #dto.idCard", expire = 10)
    public ApiResponse<Long> addDriver(@Valid @RequestBody DriverAddDTO dto) {
        return ApiResponse.success(driverService.addDriver(dto));
    }

    @Operation(summary = "更新司机信息")
    @PutMapping("/{id}")
    public ApiResponse<Void> updateDriver(@PathVariable Long id,
                                           @Valid @RequestBody DriverAddDTO dto) {
        driverService.updateDriver(id, dto);
        return ApiResponse.success();
    }

    @Operation(summary = "删除司机")
    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteDriver(@PathVariable Long id) {
        driverService.deleteDriver(id);
        return ApiResponse.success();
    }

    @Operation(summary = "获取司机详情")
    @GetMapping("/{id}")
    public ApiResponse<Driver> getDetail(@PathVariable Long id) {
        return ApiResponse.success(driverService.getDetail(id));
    }

    @Operation(summary = "分页查询司机列表")
    @GetMapping("/page")
    public ApiResponse<PageResult<Driver>> pageQuery(@Valid DriverQueryDTO dto) {
        return ApiResponse.success(driverService.pageQuery(dto));
    }

    @Operation(summary = "查询承运方司机列表")
    @GetMapping("/list/{carrierId}")
    public ApiResponse<List<Driver>> listByCarrierId(@PathVariable Long carrierId) {
        return ApiResponse.success(driverService.listByCarrierId(carrierId));
    }
}
