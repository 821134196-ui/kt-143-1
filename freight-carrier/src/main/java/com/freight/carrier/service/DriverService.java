package com.freight.carrier.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.freight.carrier.dto.DriverAddDTO;
import com.freight.carrier.dto.DriverQueryDTO;
import com.freight.carrier.entity.Driver;
import com.freight.common.result.PageResult;

import java.util.List;

public interface DriverService extends IService<Driver> {

    Long addDriver(DriverAddDTO dto);

    void updateDriver(Long id, DriverAddDTO dto);

    void deleteDriver(Long id);

    Driver getDetail(Long id);

    PageResult<Driver> pageQuery(DriverQueryDTO dto);

    List<Driver> listByCarrierId(Long carrierId);
}
