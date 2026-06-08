package com.freight.analytics.service;

import com.freight.analytics.dto.AnalyticsQueryDTO;
import com.freight.analytics.dto.CapacityGapVO;

import java.util.List;

public interface CapacityAlertService {

    List<CapacityGapVO> getCapacityGapAlerts(AnalyticsQueryDTO dto);
}
