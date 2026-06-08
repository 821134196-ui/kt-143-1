package com.freight.analytics.service.impl;

import com.freight.analytics.dto.AnalyticsQueryDTO;
import com.freight.analytics.dto.DealRateVO;
import com.freight.analytics.service.DealAnalyticsService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class DealAnalyticsServiceImpl implements DealAnalyticsService {

    @Override
    public List<DealRateVO> getDealRateTrend(AnalyticsQueryDTO dto) {
        return new ArrayList<>();
    }
}
