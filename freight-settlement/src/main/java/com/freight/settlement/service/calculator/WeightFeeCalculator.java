package com.freight.settlement.service.calculator;

import com.freight.settlement.dto.PriceCalculateDTO;
import com.freight.settlement.dto.PriceDetailVO;
import com.freight.settlement.enums.FeeItemCodeEnum;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Component
public class WeightFeeCalculator implements FeeItemCalculator {

    private static final BigDecimal UNIT_PRICE = new BigDecimal("50");

    @Override
    public PriceDetailVO calculate(PriceCalculateDTO dto) {
        PriceDetailVO vo = new PriceDetailVO();
        vo.setFeeItemCode(FeeItemCodeEnum.WEIGHT_FEE.getCode());
        vo.setFeeItemName(FeeItemCodeEnum.WEIGHT_FEE.getDesc());

        BigDecimal weight = dto.getWeight() != null ? dto.getWeight() : BigDecimal.ZERO;
        BigDecimal amount = weight.multiply(UNIT_PRICE).setScale(2, RoundingMode.HALF_UP);

        vo.setAmount(amount);
        vo.setFormula(weight.stripTrailingZeros().toPlainString() + "吨 × "
                + UNIT_PRICE.stripTrailingZeros().toPlainString() + "元/吨 = "
                + amount.stripTrailingZeros().toPlainString() + "元");
        return vo;
    }

    @Override
    public boolean support(PriceCalculateDTO dto) {
        return dto.getWeight() != null && dto.getWeight().compareTo(BigDecimal.ZERO) > 0;
    }
}
