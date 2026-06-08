package com.freight.settlement.service.impl;

import com.freight.common.exception.BusinessException;
import com.freight.common.result.ResultCode;
import com.freight.settlement.dto.PriceCalculateDTO;
import com.freight.settlement.dto.PriceCalculateResultVO;
import com.freight.settlement.dto.PriceDetailVO;
import com.freight.settlement.service.PriceCalculatorService;
import com.freight.settlement.service.calculator.FeeItemCalculator;
import com.freight.settlement.service.calculator.SurchargeFeeCalculator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class PriceCalculatorServiceImpl implements PriceCalculatorService {

    private final List<FeeItemCalculator> feeItemCalculators;
    private final SurchargeFeeCalculator surchargeFeeCalculator;

    @Override
    public PriceCalculateResultVO calculate(PriceCalculateDTO dto) {
        if (dto == null || dto.getWaybillId() == null) {
            throw new BusinessException(ResultCode.PRICE_CALCULATE_FAILED, "计价参数缺失");
        }

        List<PriceDetailVO> details = new ArrayList<>();
        BigDecimal totalAmount = BigDecimal.ZERO;

        for (FeeItemCalculator calculator : feeItemCalculators) {
            if (calculator.support(dto)) {
                PriceDetailVO detail = calculator.calculate(dto);
                if (detail != null && detail.getAmount() != null
                        && detail.getAmount().compareTo(BigDecimal.ZERO) > 0) {
                    details.add(detail);
                    totalAmount = totalAmount.add(detail.getAmount());
                }
            }
        }

        List<PriceDetailVO> surchargeDetails = surchargeFeeCalculator.calculate(dto);
        for (PriceDetailVO detail : surchargeDetails) {
            if (detail.getAmount() != null && detail.getAmount().compareTo(BigDecimal.ZERO) > 0) {
                details.add(detail);
                totalAmount = totalAmount.add(detail.getAmount());
            }
        }

        PriceCalculateResultVO result = new PriceCalculateResultVO();
        result.setWaybillId(dto.getWaybillId());
        result.setTotalAmount(totalAmount);
        result.setDetails(details);

        log.info("运费计价完成, waybillId={}, totalAmount={}, detailCount={}",
                dto.getWaybillId(), totalAmount, details.size());
        return result;
    }
}
