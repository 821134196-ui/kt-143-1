package com.freight.settlement.service;

import com.freight.settlement.dto.PriceCalculateDTO;
import com.freight.settlement.dto.PriceCalculateResultVO;

public interface PriceCalculatorService {

    PriceCalculateResultVO calculate(PriceCalculateDTO dto);
}
