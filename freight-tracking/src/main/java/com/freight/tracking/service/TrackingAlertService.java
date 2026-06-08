package com.freight.tracking.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.freight.common.result.PageResult;
import com.freight.tracking.entity.GpsTrack;
import com.freight.tracking.entity.TrackingAlert;

public interface TrackingAlertService extends IService<TrackingAlert> {

    TrackingAlert getAlert(Long id);

    PageResult<TrackingAlert> pageByWaybill(Long waybillId, Long current, Long size);

    void handleAlert(Long id, Long userId, String remark);

    void checkAbnormalStop(GpsTrack track);

    void checkDeviation(GpsTrack track);
}
