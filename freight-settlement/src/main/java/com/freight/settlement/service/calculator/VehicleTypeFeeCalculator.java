package com.freight.settlement.service.calculator;

import com.freight.common.enums.VehicleTypeEnum;
import com.freight.settlement.dto.PriceCalculateDTO;
import com.freight.settlement.dto.PriceDetailVO;
import com.freight.settlement.enums.FeeItemCodeEnum;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Component
public class VehicleTypeFeeCalculator implements FeeItemCalculator {

    private static final BigDecimal BASE_FEE = new BigDecimal("100");

    @Override
    public PriceDetailVO calculate(PriceCalculateDTO dto) {
        PriceDetailVO vo = new PriceDetailVO();
        vo.setFeeItemCode(FeeItemCodeEnum.VEHICLE_FEE.getCode());
        vo.setFeeItemName(FeeItemCodeEnum.VEHICLE_FEE.getDesc());

        VehicleTypeEnum vehicleType = VehicleTypeEnum.of(dto.getVehicleType());
        BigDecimal vehicleTypeCode = vehicleType != null ? new BigDecimal(vehicleType.getCode()) : BigDecimal.ONE;
        BigDecimal amount = BASE_FEE.multiply(vehicleTypeCode).setScale(2, RoundingMode.HALF_UP);

        vo.setAmount(amount);
        String vehicleDesc = vehicleType != null ? vehicleType.getDesc() : "未知车型";
        vo.setFormula("车型[" + vehicleDesc + "] × 基础附加费" + BASE_FEE.stripTrailingZeros().toPlainString()
                + "元 = " + amount.stripTrailingZeros().toPlainString() + "元");
        return vo;
    }

    @Override
    public boolean support(PriceCalculateDTO dto) {
        return dto.getVehicleType() != null;
    }
}
