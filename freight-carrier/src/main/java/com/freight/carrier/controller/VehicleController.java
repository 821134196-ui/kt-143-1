package com.freight.carrier.controller;

import com.freight.carrier.dto.VehicleAddDTO;
import com.freight.carrier.dto.VehicleQueryDTO;
import com.freight.carrier.entity.Vehicle;
import com.freight.carrier.service.VehicleService;
import com.freight.common.annotation.Idempotent;
import com.freight.common.result.ApiResponse;
import com.freight.common.result.PageResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "承运方-车辆管理")
@RestController
@RequestMapping("/api/carrier/vehicles")
@RequiredArgsConstructor
public class VehicleController {

    private final VehicleService vehicleService;

    @Operation(summary = "添加车辆")
    @PostMapping
    @Idempotent(key = "#dto.carrierId + '_' + #dto.plateNumber", expire = 10)
    public ApiResponse<Long> addVehicle(@Valid @RequestBody VehicleAddDTO dto) {
        return ApiResponse.success(vehicleService.addVehicle(dto));
    }

    @Operation(summary = "更新车辆信息")
    @PutMapping("/{id}")
    public ApiResponse<Void> updateVehicle(@PathVariable Long id,
                                            @Valid @RequestBody VehicleAddDTO dto) {
        vehicleService.updateVehicle(id, dto);
        return ApiResponse.success();
    }

    @Operation(summary = "删除车辆")
    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteVehicle(@PathVariable Long id) {
        vehicleService.deleteVehicle(id);
        return ApiResponse.success();
    }

    @Operation(summary = "获取车辆详情")
    @GetMapping("/{id}")
    public ApiResponse<Vehicle> getDetail(@PathVariable Long id) {
        return ApiResponse.success(vehicleService.getDetail(id));
    }

    @Operation(summary = "分页查询车辆列表")
    @GetMapping("/page")
    public ApiResponse<PageResult<Vehicle>> pageQuery(@Valid VehicleQueryDTO dto) {
        return ApiResponse.success(vehicleService.pageQuery(dto));
    }

    @Operation(summary = "查询承运方车辆列表")
    @GetMapping("/list/{carrierId}")
    public ApiResponse<List<Vehicle>> listByCarrierId(@PathVariable Long carrierId) {
        return ApiResponse.success(vehicleService.listByCarrierId(carrierId));
    }
}
