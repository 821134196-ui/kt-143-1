package com.freight.settlement.controller;

import com.freight.common.result.ApiResponse;
import com.freight.settlement.dto.PriceCalculateDTO;
import com.freight.settlement.dto.PriceCalculateResultVO;
import com.freight.settlement.service.PriceCalculatorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@Tag(name = "运费计价")
@RestController
@RequestMapping("/api/settlement/price")
@RequiredArgsConstructor
public class PriceController {

    private final PriceCalculatorService priceCalculatorService;

    @Operation(summary = "计算运费（可解释计价明细）")
    @PostMapping("/calculate")
    public ApiResponse<PriceCalculateResultVO> calculate(@Valid @RequestBody PriceCalculateDTO dto) {
        return ApiResponse.success(priceCalculatorService.calculate(dto));
    }
}
