package com.freight.settlement.service.calculator;

import com.freight.settlement.dto.PriceCalculateDTO;
import com.freight.settlement.dto.PriceDetailVO;
import com.freight.settlement.enums.FeeItemCodeEnum;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Component
public class VolumeFeeCalculator implements FeeItemCalculator {

    private static final BigDecimal UNIT_PRICE = new BigDecimal("30");

    @Override
    public PriceDetailVO calculate(PriceCalculateDTO dto) {
        PriceDetailVO vo = new PriceDetailVO();
        vo.setFeeItemCode(FeeItemCodeEnum.VOLUME_FEE.getCode());
        vo.setFeeItemName(FeeItemCodeEnum.VOLUME_FEE.getDesc());

        BigDecimal volume = dto.getVolume() != null ? dto.getVolume() : BigDecimal.ZERO;
        BigDecimal amount = volume.multiply(UNIT_PRICE).setScale(2, RoundingMode.HALF_UP);

        vo.setAmount(amount);
        vo.setFormula(volume.stripTrailingZeros().toPlainString() + "m³ × "
                + UNIT_PRICE.stripTrailingZeros().toPlainString() + "元/m³ = "
                + amount.stripTrailingZeros().toPlainString() + "元");
        return vo;
    }

    @Override
    public boolean support(PriceCalculateDTO dto) {
        return dto.getVolume() != null && dto.getVolume().compareTo(BigDecimal.ZERO) > 0;
    }
}
