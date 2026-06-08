package com.freight.analytics.service;

import com.freight.analytics.dto.AnalyticsQueryDTO;
import com.freight.analytics.dto.CarrierRatingVO;

import java.util.List;

public interface CarrierRatingService {

    List<CarrierRatingVO> getCarrierRatingRank(AnalyticsQueryDTO dto);
}
