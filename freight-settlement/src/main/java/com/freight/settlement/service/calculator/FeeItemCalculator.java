package com.freight.settlement.service.calculator;

import com.freight.settlement.dto.PriceCalculateDTO;
import com.freight.settlement.dto.PriceDetailVO;

public interface FeeItemCalculator {

    PriceDetailVO calculate(PriceCalculateDTO dto);

    boolean support(PriceCalculateDTO dto);
}
