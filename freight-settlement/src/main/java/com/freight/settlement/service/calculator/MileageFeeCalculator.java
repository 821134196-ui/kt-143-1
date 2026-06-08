package com.freight.settlement.service.calculator;

import com.freight.common.enums.VehicleTypeEnum;
import com.freight.settlement.dto.PriceCalculateDTO;
import com.freight.settlement.dto.PriceDetailVO;
import com.freight.settlement.enums.FeeItemCodeEnum;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Component
public class MileageFeeCalculator implements FeeItemCalculator {

    @Override
    public PriceDetailVO calculate(PriceCalculateDTO dto) {
        PriceDetailVO vo = new PriceDetailVO();
        vo.setFeeItemCode(FeeItemCodeEnum.MILEAGE_FEE.getCode());
        vo.setFeeItemName(FeeItemCodeEnum.MILEAGE_FEE.getDesc());

        BigDecimal distanceKm = dto.getDistanceKm() != null ? dto.getDistanceKm() : BigDecimal.ZERO;
        VehicleTypeEnum vehicleType = VehicleTypeEnum.of(dto.getVehicleType());
        BigDecimal unitPrice = vehicleType != null ? vehicleType.getBasePricePerKm() : BigDecimal.ZERO;
        BigDecimal amount = distanceKm.multiply(unitPrice).setScale(2, RoundingMode.HALF_UP);

        vo.setAmount(amount);
        vo.setFormula(distanceKm.stripTrailingZeros().toPlainString() + "km × "
                + unitPrice.stripTrailingZeros().toPlainString() + "元/km = "
                + amount.stripTrailingZeros().toPlainString() + "元");
        return vo;
    }

    @Override
    public boolean support(PriceCalculateDTO dto) {
        return dto.getDistanceKm() != null && dto.getDistanceKm().compareTo(BigDecimal.ZERO) > 0;
    }
}
