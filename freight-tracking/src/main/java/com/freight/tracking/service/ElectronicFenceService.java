package com.freight.tracking.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.freight.tracking.dto.FenceCreateDTO;
import com.freight.tracking.entity.ElectronicFence;
import com.freight.tracking.entity.GpsTrack;

import java.util.List;

public interface ElectronicFenceService extends IService<ElectronicFence> {

    Long createFence(FenceCreateDTO dto);

    ElectronicFence getFence(Long id);

    List<ElectronicFence> listByWaybill(Long waybillId);

    void updateFence(Long id, FenceCreateDTO dto);

    void deleteFence(Long id);

    void checkFenceTrigger(GpsTrack track);
}
