package com.freight.analytics.service;

import com.freight.analytics.dto.AnalyticsQueryDTO;
import com.freight.analytics.dto.DealRateVO;

import java.util.List;

public interface DealAnalyticsService {

    List<DealRateVO> getDealRateTrend(AnalyticsQueryDTO dto);
}
