package com.freight.analytics.service.impl;

import com.freight.analytics.dto.AnalyticsQueryDTO;
import com.freight.analytics.dto.RouteHeatVO;
import com.freight.analytics.service.RouteAnalyticsService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class RouteAnalyticsServiceImpl implements RouteAnalyticsService {

    @Override
    public List<RouteHeatVO> getTopHotRoutes(AnalyticsQueryDTO dto) {
        return new ArrayList<>();
    }
}
