package com.freight.settlement.service.calculator;

import com.freight.settlement.dto.PriceCalculateDTO;
import com.freight.settlement.dto.PriceDetailVO;
import com.freight.settlement.enums.FeeItemCodeEnum;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

@Component
public class SurchargeFeeCalculator {

    private static final BigDecimal LOADING_UNIT_PRICE = new BigDecimal("80");
    private static final BigDecimal UNLOADING_UNIT_PRICE = new BigDecimal("80");
    private static final BigDecimal WAITING_HOUR_PRICE = new BigDecimal("50");
    private static final BigDecimal INSURANCE_RATE = new BigDecimal("0.003");

    public List<PriceDetailVO> calculate(PriceCalculateDTO dto) {
        List<PriceDetailVO> details = new ArrayList<>();

        if (Boolean.TRUE.equals(dto.getLoadingFeeRequired())) {
            PriceDetailVO vo = new PriceDetailVO();
            vo.setFeeItemCode(FeeItemCodeEnum.LOADING_FEE.getCode());
            vo.setFeeItemName(FeeItemCodeEnum.LOADING_FEE.getDesc());
            vo.setAmount(LOADING_UNIT_PRICE);
            vo.setFormula("装货费 固定 " + LOADING_UNIT_PRICE.stripTrailingZeros().toPlainString() + "元");
            details.add(vo);
        }

        if (Boolean.TRUE.equals(dto.getUnloadingFeeRequired())) {
            PriceDetailVO vo = new PriceDetailVO();
            vo.setFeeItemCode(FeeItemCodeEnum.UNLOADING_FEE.getCode());
            vo.setFeeItemName(FeeItemCodeEnum.UNLOADING_FEE.getDesc());
            vo.setAmount(UNLOADING_UNIT_PRICE);
            vo.setFormula("卸货费 固定 " + UNLOADING_UNIT_PRICE.stripTrailingZeros().toPlainString() + "元");
            details.add(vo);
        }

        if (dto.getTollFee() != null && dto.getTollFee().compareTo(BigDecimal.ZERO) > 0) {
            PriceDetailVO vo = new PriceDetailVO();
            vo.setFeeItemCode(FeeItemCodeEnum.TOLL_FEE.getCode());
            vo.setFeeItemName(FeeItemCodeEnum.TOLL_FEE.getDesc());
            vo.setAmount(dto.getTollFee());
            vo.setFormula("过路费 实报实销 " + dto.getTollFee().stripTrailingZeros().toPlainString() + "元");
            details.add(vo);
        }

        if (dto.getWaitingHours() != null && dto.getWaitingHours().compareTo(BigDecimal.ZERO) > 0) {
            PriceDetailVO vo = new PriceDetailVO();
            vo.setFeeItemCode(FeeItemCodeEnum.WAITING_FEE.getCode());
            vo.setFeeItemName(FeeItemCodeEnum.WAITING_FEE.getDesc());
            BigDecimal amount = dto.getWaitingHours().multiply(WAITING_HOUR_PRICE).setScale(2, RoundingMode.HALF_UP);
            vo.setAmount(amount);
            vo.setFormula(dto.getWaitingHours().stripTrailingZeros().toPlainString() + "小时 × "
                    + WAITING_HOUR_PRICE.stripTrailingZeros().toPlainString() + "元/小时 = "
                    + amount.stripTrailingZeros().toPlainString() + "元");
            details.add(vo);
        }

        if (dto.getInsuredAmount() != null && dto.getInsuredAmount().compareTo(BigDecimal.ZERO) > 0) {
            PriceDetailVO vo = new PriceDetailVO();
            vo.setFeeItemCode(FeeItemCodeEnum.INSURANCE_FEE.getCode());
            vo.setFeeItemName(FeeItemCodeEnum.INSURANCE_FEE.getDesc());
            BigDecimal amount = dto.getInsuredAmount().multiply(INSURANCE_RATE).setScale(2, RoundingMode.HALF_UP);
            vo.setAmount(amount);
            vo.setFormula("保价" + dto.getInsuredAmount().stripTrailingZeros().toPlainString() + "元 × 费率"
                    + INSURANCE_RATE.stripTrailingZeros().toPlainString() + " = "
                    + amount.stripTrailingZeros().toPlainString() + "元");
            details.add(vo);
        }

        return details;
    }
}
