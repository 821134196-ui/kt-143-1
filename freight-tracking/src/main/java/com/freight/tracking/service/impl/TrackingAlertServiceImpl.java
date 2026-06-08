package com.freight.tracking.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.freight.common.enums.TrackingAlertTypeEnum;
import com.freight.common.exception.BusinessException;
import com.freight.common.result.PageResult;
import com.freight.common.result.ResultCode;
import com.freight.common.util.GeoUtils;
import com.freight.tracking.entity.GpsTrack;
import com.freight.tracking.entity.TrackingAlert;
import com.freight.tracking.mapper.GpsTrackMapper;
import com.freight.tracking.mapper.TrackingAlertMapper;
import com.freight.tracking.service.TrackingAlertService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@Service
@RequiredArgsConstructor
public class TrackingAlertServiceImpl extends ServiceImpl<TrackingAlertMapper, TrackingAlert>
        implements TrackingAlertService {

    private static final long ABNORMAL_STOP_THRESHOLD_MINUTES = 30;
    private static final double ABNORMAL_STOP_DISTANCE_KM = 0.1;
    private static final double DEVIATION_THRESHOLD_KM = 1.0;

    private final GpsTrackMapper gpsTrackMapper;

    private final Map<Long, LocalDateTime> vehicleStopStartCache = new ConcurrentHashMap<>();
    private final Map<Long, GpsTrack> vehicleStopPointCache = new ConcurrentHashMap<>();

    @Override
    public TrackingAlert getAlert(Long id) {
        TrackingAlert alert = getById(id);
        if (alert == null) {
            throw new BusinessException(ResultCode.NOT_FOUND, "告警记录不存在");
        }
        return alert;
    }

    @Override
    public PageResult<TrackingAlert> pageByWaybill(Long waybillId, Long current, Long size) {
        LambdaQueryWrapper<TrackingAlert> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(TrackingAlert::getWaybillId, waybillId)
                .orderByDesc(TrackingAlert::getCreatedAt);
        Page<TrackingAlert> page = page(new Page<>(current, size), wrapper);
        return PageResult.of(page);
    }

    @Override
    public void handleAlert(Long id, Long userId, String remark) {
        TrackingAlert alert = getById(id);
        if (alert == null) {
            throw new BusinessException(ResultCode.NOT_FOUND, "告警记录不存在");
        }
        if (alert.getHandled() != null && alert.getHandled() == 1) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "告警已处理");
        }
        alert.setHandled(1);
        alert.setHandledBy(userId);
        alert.setHandledAt(LocalDateTime.now());
        alert.setHandleRemark(remark);
        updateById(alert);
        log.info("告警处理成功, alertId={}, handledBy={}", id, userId);
    }

    @Override
    public void checkAbnormalStop(GpsTrack track) {
        if (track.getVehicleId() == null || track.getLat() == null || track.getLon() == null) {
            return;
        }
        Long vehicleId = track.getVehicleId();
        GpsTrack stopPoint = vehicleStopPointCache.get(vehicleId);

        if (stopPoint == null) {
            vehicleStopPointCache.put(vehicleId, track);
            vehicleStopStartCache.put(vehicleId, track.getTimestamp());
            return;
        }

        double distance = GeoUtils.distanceKm(
                stopPoint.getLat().doubleValue(), stopPoint.getLon().doubleValue(),
                track.getLat().doubleValue(), track.getLon().doubleValue());

        if (distance <= ABNORMAL_STOP_DISTANCE_KM) {
            LocalDateTime startTime = vehicleStopStartCache.get(vehicleId);
            if (startTime != null) {
                long minutes = Duration.between(startTime, track.getTimestamp()).toMinutes();
                if (minutes >= ABNORMAL_STOP_THRESHOLD_MINUTES) {
                    if (!hasRecentAlert(track.getWaybillId(), vehicleId, TrackingAlertTypeEnum.ABNORMAL_STOP)) {
                        createAbnormalStopAlert(track, minutes);
                    }
                }
            }
        } else {
            vehicleStopPointCache.put(vehicleId, track);
            vehicleStopStartCache.put(vehicleId, track.getTimestamp());
        }
    }

    @Override
    public void checkDeviation(GpsTrack track) {
    }

    private boolean hasRecentAlert(Long waybillId, Long vehicleId, TrackingAlertTypeEnum alertType) {
        LambdaQueryWrapper<TrackingAlert> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(TrackingAlert::getWaybillId, waybillId)
                .eq(TrackingAlert::getVehicleId, vehicleId)
                .eq(TrackingAlert::getAlertType, alertType.getCode())
                .ge(TrackingAlert::getCreatedAt, LocalDateTime.now().minusHours(1));
        return count(wrapper) > 0;
    }

    private void createAbnormalStopAlert(GpsTrack track, long minutes) {
        TrackingAlert alert = new TrackingAlert();
        alert.setWaybillId(track.getWaybillId());
        alert.setVehicleId(track.getVehicleId());
        alert.setAlertType(TrackingAlertTypeEnum.ABNORMAL_STOP.getCode());
        alert.setAlertLevel(3);
        alert.setAlertContent("异常停车: 车辆停留超过 " + minutes + " 分钟");
        alert.setLat(track.getLat());
        alert.setLon(track.getLon());
        alert.setHandled(0);
        save(alert);
        log.info("异常停车告警生成, vehicleId={}, minutes={}", track.getVehicleId(), minutes);
    }
}
