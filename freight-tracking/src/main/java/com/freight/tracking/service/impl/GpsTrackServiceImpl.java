package com.freight.tracking.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.freight.common.exception.BusinessException;
import com.freight.common.result.ResultCode;
import com.freight.common.util.GeoUtils;
import com.freight.tracking.dto.GpsTrackQueryDTO;
import com.freight.tracking.dto.GpsTrackUploadDTO;
import com.freight.tracking.entity.GpsTrack;
import com.freight.tracking.mapper.GpsTrackMapper;
import com.freight.tracking.service.ElectronicFenceService;
import com.freight.tracking.service.GpsTrackService;
import com.freight.tracking.service.TrackingAlertService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class GpsTrackServiceImpl extends ServiceImpl<GpsTrackMapper, GpsTrack>
        implements GpsTrackService {

    private final ElectronicFenceService electronicFenceService;
    private final TrackingAlertService trackingAlertService;

    @Override
    public void uploadTrack(GpsTrackUploadDTO dto) {
        if (dto.getPoints() == null || dto.getPoints().isEmpty()) {
            throw new BusinessException(ResultCode.PARAM_VALIDATE_ERROR, "轨迹点不能为空");
        }
        GpsTrackUploadDTO.TrackPoint point = dto.getPoints().get(0);
        GpsTrack track = buildTrack(dto, point);
        save(track);
        processTrackDetection(track);
        log.info("单条轨迹上报成功, waybillId={}, vehicleId={}", dto.getWaybillId(), dto.getVehicleId());
    }

    @Override
    @Async("gpsTrackExecutor")
    public void batchUploadTrack(GpsTrackUploadDTO dto) {
        if (dto.getPoints() == null || dto.getPoints().isEmpty()) {
            log.warn("批量轨迹上报表为空, vehicleId={}", dto.getVehicleId());
            return;
        }
        try {
            List<GpsTrack> trackList = new ArrayList<>();
            for (GpsTrackUploadDTO.TrackPoint point : dto.getPoints()) {
                trackList.add(buildTrack(dto, point));
            }
            trackList.sort(Comparator.comparing(GpsTrack::getTimestamp));
            saveBatch(trackList);
            if (!trackList.isEmpty()) {
                processTrackDetection(trackList.get(trackList.size() - 1));
            }
            log.info("批量轨迹上报成功, 数量={}, vehicleId={}", trackList.size(), dto.getVehicleId());
        } catch (Exception e) {
            log.error("批量轨迹上报失败, vehicleId={}", dto.getVehicleId(), e);
            throw new BusinessException(ResultCode.TRACKING_UPLOAD_FAILED);
        }
    }

    @Override
    public List<GpsTrack> queryTrack(GpsTrackQueryDTO dto) {
        if (dto.getStartTime().isAfter(dto.getEndTime())) {
            throw new BusinessException(ResultCode.PARAM_VALIDATE_ERROR, "开始时间不能晚于结束时间");
        }
        return baseMapper.selectByWaybillAndTimeRange(
                dto.getWaybillId(), dto.getStartTime(), dto.getEndTime());
    }

    @Override
    public BigDecimal calculateMileage(Long waybillId) {
        LambdaQueryWrapper<GpsTrack> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(GpsTrack::getWaybillId, waybillId)
                .orderByAsc(GpsTrack::getTimestamp);
        List<GpsTrack> tracks = list(wrapper);
        if (tracks.size() < 2) {
            return BigDecimal.ZERO;
        }
        double totalKm = 0.0;
        for (int i = 1; i < tracks.size(); i++) {
            GpsTrack prev = tracks.get(i - 1);
            GpsTrack curr = tracks.get(i);
            if (prev.getLat() != null && prev.getLon() != null
                    && curr.getLat() != null && curr.getLon() != null) {
                totalKm += GeoUtils.distanceKm(
                        prev.getLat().doubleValue(), prev.getLon().doubleValue(),
                        curr.getLat().doubleValue(), curr.getLon().doubleValue());
            }
        }
        return BigDecimal.valueOf(totalKm).setScale(2, RoundingMode.HALF_UP);
    }

    private GpsTrack buildTrack(GpsTrackUploadDTO dto, GpsTrackUploadDTO.TrackPoint point) {
        GpsTrack track = new GpsTrack();
        track.setWaybillId(dto.getWaybillId());
        track.setVehicleId(dto.getVehicleId());
        track.setLat(point.getLat());
        track.setLon(point.getLon());
        track.setSpeed(point.getSpeed());
        track.setHeading(point.getHeading());
        track.setAltitude(point.getAltitude());
        track.setTimestamp(point.getTimestamp() != null ? point.getTimestamp() : LocalDateTime.now());
        track.setAccuracy(point.getAccuracy());
        return track;
    }

    private void processTrackDetection(GpsTrack track) {
        try {
            electronicFenceService.checkFenceTrigger(track);
            trackingAlertService.checkAbnormalStop(track);
        } catch (Exception e) {
            log.warn("轨迹检测处理异常, trackId={}", track.getId(), e);
        }
    }
}
