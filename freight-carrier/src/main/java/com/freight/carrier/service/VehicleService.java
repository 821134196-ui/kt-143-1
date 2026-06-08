package com.freight.carrier.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.freight.carrier.dto.VehicleAddDTO;
import com.freight.carrier.dto.VehicleQueryDTO;
import com.freight.carrier.entity.Vehicle;
import com.freight.common.result.PageResult;

import java.util.List;

public interface VehicleService extends IService<Vehicle> {

    Long addVehicle(VehicleAddDTO dto);

    void updateVehicle(Long id, VehicleAddDTO dto);

    void deleteVehicle(Long id);

    Vehicle getDetail(Long id);

    PageResult<Vehicle> pageQuery(VehicleQueryDTO dto);

    List<Vehicle> listByCarrierId(Long carrierId);
}
