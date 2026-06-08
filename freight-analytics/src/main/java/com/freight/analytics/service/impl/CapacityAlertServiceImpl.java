package com.freight.analytics.service.impl;

import com.freight.analytics.dto.AnalyticsQueryDTO;
import com.freight.analytics.dto.CapacityGapVO;
import com.freight.analytics.service.CapacityAlertService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class CapacityAlertServiceImpl implements CapacityAlertService {

    @Override
    public List<CapacityGapVO> getCapacityGapAlerts(AnalyticsQueryDTO dto) {
        return new ArrayList<>();
    }
}
