package com.freight.analytics.service.impl;

import com.freight.analytics.dto.AnalyticsQueryDTO;
import com.freight.analytics.dto.CarrierRatingVO;
import com.freight.analytics.service.CarrierRatingService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class CarrierRatingServiceImpl implements CarrierRatingService {

    @Override
    public List<CarrierRatingVO> getCarrierRatingRank(AnalyticsQueryDTO dto) {
        return new ArrayList<>();
    }
}
