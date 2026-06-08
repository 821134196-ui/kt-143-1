package com.freight.analytics.service.impl;

import com.freight.analytics.dto.DashboardOverviewVO;
import com.freight.analytics.service.DashboardService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Slf4j
@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService {

    @Override
    public DashboardOverviewVO getOverview() {
        DashboardOverviewVO vo = new DashboardOverviewVO();
        vo.setTotalOrders(0L);
        vo.setInTransitOrders(0L);
        vo.setTodayNewOrders(0L);
        vo.setTotalDealAmount(BigDecimal.ZERO);
        vo.setMonthDealAmount(BigDecimal.ZERO);
        vo.setTotalCarriers(0L);
        vo.setTotalCargoOwners(0L);
        return vo;
    }
}
