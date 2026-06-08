package com.freight.analytics.service;

import com.freight.analytics.dto.AnalyticsQueryDTO;
import com.freight.analytics.dto.RouteHeatVO;

import java.util.List;

public interface RouteAnalyticsService {

    List<RouteHeatVO> getTopHotRoutes(AnalyticsQueryDTO dto);
}
