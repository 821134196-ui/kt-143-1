package com.freight.tracking.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.freight.common.enums.TrackingAlertTypeEnum;
import com.freight.common.exception.BusinessException;
import com.freight.common.result.ResultCode;
import com.freight.common.util.GeoUtils;
import com.freight.tracking.dto.FenceCreateDTO;
import com.freight.tracking.entity.ElectronicFence;
import com.freight.tracking.entity.GpsTrack;
import com.freight.tracking.entity.TrackingAlert;
import com.freight.tracking.mapper.ElectronicFenceMapper;
import com.freight.tracking.service.ElectronicFenceService;
import com.freight.tracking.service.TrackingAlertService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@Service
@RequiredArgsConstructor
public class ElectronicFenceServiceImpl extends ServiceImpl<ElectronicFenceMapper, ElectronicFence>
        implements ElectronicFenceService {

    private final TrackingAlertService trackingAlertService;

    private final Map<Long, Boolean> vehicleInsideFenceCache = new ConcurrentHashMap<>();

    @Override
    public Long createFence(FenceCreateDTO dto) {
        validateFence(dto);
        ElectronicFence fence = new ElectronicFence();
        BeanUtils.copyProperties(dto, fence);
        save(fence);
        log.info("电子围栏创建成功, fenceId={}, waybillId={}", fence.getId(), dto.getWaybillId());
        return fence.getId();
    }

    @Override
    public ElectronicFence getFence(Long id) {
        ElectronicFence fence = getById(id);
        if (fence == null) {
            throw new BusinessException(ResultCode.NOT_FOUND, "电子围栏不存在");
        }
        return fence;
    }

    @Override
    public List<ElectronicFence> listByWaybill(Long waybillId) {
        LambdaQueryWrapper<ElectronicFence> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ElectronicFence::getWaybillId, waybillId);
        return list(wrapper);
    }

    @Override
    public void updateFence(Long id, FenceCreateDTO dto) {
        ElectronicFence fence = getById(id);
        if (fence == null) {
            throw new BusinessException(ResultCode.NOT_FOUND, "电子围栏不存在");
        }
        validateFence(dto);
        BeanUtils.copyProperties(dto, fence);
        fence.setId(id);
        updateById(fence);
        log.info("电子围栏更新成功, fenceId={}", id);
    }

    @Override
    public void deleteFence(Long id) {
        ElectronicFence fence = getById(id);
        if (fence == null) {
            throw new BusinessException(ResultCode.NOT_FOUND, "电子围栏不存在");
        }
        removeById(id);
        log.info("电子围栏删除成功, fenceId={}", id);
    }

    @Override
    public void checkFenceTrigger(GpsTrack track) {
        if (track.getWaybillId() == null || track.getLat() == null || track.getLon() == null) {
            return;
        }
        List<ElectronicFence> fences = listByWaybill(track.getWaybillId());
        for (ElectronicFence fence : fences) {
            boolean isInside = isPointInsideFence(fence, track.getLat().doubleValue(), track.getLon().doubleValue());
            Long cacheKey = fence.getId() * 100000 + (track.getVehicleId() == null ? 0 : track.getVehicleId());
            Boolean wasInside = vehicleInsideFenceCache.get(cacheKey);

            if (wasInside == null) {
                vehicleInsideFenceCache.put(cacheKey, isInside);
                continue;
            }

            if (!wasInside && isInside && (fence.getTriggerType() == 1 || fence.getTriggerType() == 3)) {
                createFenceAlert(track, fence, TrackingAlertTypeEnum.GEOFENCE_IN);
            }
            if (wasInside && !isInside && (fence.getTriggerType() == 2 || fence.getTriggerType() == 3)) {
                createFenceAlert(track, fence, TrackingAlertTypeEnum.GEOFENCE_OUT);
            }
            vehicleInsideFenceCache.put(cacheKey, isInside);
        }
    }

    private boolean isPointInsideFence(ElectronicFence fence, double lat, double lon) {
        if (fence.getFenceType() == 1) {
            return GeoUtils.isInsideCircle(
                    fence.getCenterLat().doubleValue(), fence.getCenterLon().doubleValue(),
                    fence.getRadiusKm().doubleValue(), lat, lon);
        } else if (fence.getFenceType() == 2) {
            List<BigDecimal> lats = fence.getVertexLats();
            List<BigDecimal> lons = fence.getVertexLons();
            if (lats == null || lons == null || lats.isEmpty() || lats.size() != lons.size()) {
                return false;
            }
            double[] polyLats = lats.stream().mapToDouble(BigDecimal::doubleValue).toArray();
            double[] polyLons = lons.stream().mapToDouble(BigDecimal::doubleValue).toArray();
            return GeoUtils.isInsidePolygon(polyLats, polyLons, lat, lon);
        }
        return false;
    }

    private void createFenceAlert(GpsTrack track, ElectronicFence fence, TrackingAlertTypeEnum alertType) {
        TrackingAlert alert = new TrackingAlert();
        alert.setWaybillId(track.getWaybillId());
        alert.setVehicleId(track.getVehicleId());
        alert.setAlertType(alertType.getCode());
        alert.setAlertLevel(2);
        alert.setAlertContent(alertType.getDesc() + ": " + fence.getFenceName());
        alert.setLat(track.getLat());
        alert.setLon(track.getLon());
        alert.setHandled(0);
        trackingAlertService.save(alert);
        log.info("电子围栏告警生成, alertType={}, fenceId={}, vehicleId={}", alertType.getCode(), fence.getId(), track.getVehicleId());
    }

    private void validateFence(FenceCreateDTO dto) {
        if (dto.getFenceType() == 1) {
            if (dto.getCenterLat() == null || dto.getCenterLon() == null || dto.getRadiusKm() == null) {
                throw new BusinessException(ResultCode.PARAM_VALIDATE_ERROR, "圆形围栏需要圆心坐标和半径");
            }
        } else if (dto.getFenceType() == 2) {
            if (dto.getVertexLats() == null || dto.getVertexLons() == null
                    || dto.getVertexLats().size() < 3 || dto.getVertexLats().size() != dto.getVertexLons().size()) {
                throw new BusinessException(ResultCode.PARAM_VALIDATE_ERROR, "多边形围栏至少需要3个顶点，且经纬度数量一致");
            }
        } else {
            throw new BusinessException(ResultCode.PARAM_VALIDATE_ERROR, "围栏类型错误");
        }
    }
}
