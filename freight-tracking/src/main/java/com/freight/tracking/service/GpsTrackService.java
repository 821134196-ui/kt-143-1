package com.freight.tracking.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.freight.tracking.dto.GpsTrackQueryDTO;
import com.freight.tracking.dto.GpsTrackUploadDTO;
import com.freight.tracking.entity.GpsTrack;

import java.math.BigDecimal;
import java.util.List;

public interface GpsTrackService extends IService<GpsTrack> {

    void uploadTrack(GpsTrackUploadDTO dto);

    void batchUploadTrack(GpsTrackUploadDTO dto);

    List<GpsTrack> queryTrack(GpsTrackQueryDTO dto);

    BigDecimal calculateMileage(Long waybillId);
}
