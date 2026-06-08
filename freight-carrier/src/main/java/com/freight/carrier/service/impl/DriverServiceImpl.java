package com.freight.carrier.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.freight.carrier.dto.DriverAddDTO;
import com.freight.carrier.dto.DriverQueryDTO;
import com.freight.carrier.entity.Carrier;
import com.freight.carrier.entity.Driver;
import com.freight.carrier.mapper.CarrierMapper;
import com.freight.carrier.mapper.DriverMapper;
import com.freight.carrier.service.DriverService;
import com.freight.common.enums.CertificationStatusEnum;
import com.freight.common.exception.BusinessException;
import com.freight.common.result.PageResult;
import com.freight.common.result.ResultCode;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class DriverServiceImpl extends ServiceImpl<DriverMapper, Driver>
        implements DriverService {

    private final CarrierMapper carrierMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long addDriver(DriverAddDTO dto) {
        Carrier carrier = carrierMapper.selectById(dto.getCarrierId());
        if (carrier == null) {
            throw new BusinessException(ResultCode.CARRIER_NOT_FOUND);
        }
        if (!CertificationStatusEnum.APPROVED.getCode().equals(carrier.getCertificationStatus())) {
            throw new BusinessException(ResultCode.CARRIER_NOT_CERTIFIED);
        }

        LambdaQueryWrapper<Driver> existWrapper = new LambdaQueryWrapper<>();
        existWrapper.eq(Driver::getIdCard, dto.getIdCard());
        Long existCount = count(existWrapper);
        if (existCount > 0) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "该身份证号已登记");
        }

        Driver driver = new Driver();
        BeanUtils.copyProperties(dto, driver);
        driver.setStatus(1);
        save(driver);

        carrier.setDriverCount(carrier.getDriverCount() + 1);
        carrierMapper.updateById(carrier);

        log.info("司机添加成功, driverId={}, driverName={}, carrierId={}",
                driver.getId(), driver.getDriverName(), dto.getCarrierId());
        return driver.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateDriver(Long id, DriverAddDTO dto) {
        Driver driver = getById(id);
        if (driver == null) {
            throw new BusinessException(ResultCode.DRIVER_NOT_FOUND);
        }

        if (!driver.getIdCard().equals(dto.getIdCard())) {
            LambdaQueryWrapper<Driver> existWrapper = new LambdaQueryWrapper<>();
            existWrapper.eq(Driver::getIdCard, dto.getIdCard());
            Long existCount = count(existWrapper);
            if (existCount > 0) {
                throw new BusinessException(ResultCode.BAD_REQUEST, "该身份证号已登记");
            }
        }

        BeanUtils.copyProperties(dto, driver);
        driver.setId(id);
        updateById(driver);

        log.info("司机信息更新成功, driverId={}", id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteDriver(Long id) {
        Driver driver = getById(id);
        if (driver == null) {
            throw new BusinessException(ResultCode.DRIVER_NOT_FOUND);
        }

        removeById(id);

        Carrier carrier = carrierMapper.selectById(driver.getCarrierId());
        if (carrier != null && carrier.getDriverCount() > 0) {
            carrier.setDriverCount(carrier.getDriverCount() - 1);
            carrierMapper.updateById(carrier);
        }

        log.info("司机删除成功, driverId={}", id);
    }

    @Override
    public Driver getDetail(Long id) {
        Driver driver = getById(id);
        if (driver == null) {
            throw new BusinessException(ResultCode.DRIVER_NOT_FOUND);
        }
        return driver;
    }

    @Override
    public PageResult<Driver> pageQuery(DriverQueryDTO dto) {
        LambdaQueryWrapper<Driver> wrapper = new LambdaQueryWrapper<>();
        if (dto.getCarrierId() != null) {
            wrapper.eq(Driver::getCarrierId, dto.getCarrierId());
        }
        if (StringUtils.hasText(dto.getDriverName())) {
            wrapper.like(Driver::getDriverName, dto.getDriverName());
        }
        if (StringUtils.hasText(dto.getPhone())) {
            wrapper.eq(Driver::getPhone, dto.getPhone());
        }
        if (dto.getStatus() != null) {
            wrapper.eq(Driver::getStatus, dto.getStatus());
        }
        if (StringUtils.hasText(dto.getKeyword())) {
            wrapper.and(w -> w.like(Driver::getDriverName, dto.getKeyword())
                    .or().like(Driver::getPhone, dto.getKeyword())
                    .or().like(Driver::getIdCard, dto.getKeyword()));
        }
        wrapper.orderByDesc(Driver::getCreatedAt);

        Page<Driver> page = page(new Page<>(dto.getCurrent(), dto.getSize()), wrapper);
        return PageResult.of(page);
    }

    @Override
    public List<Driver> listByCarrierId(Long carrierId) {
        LambdaQueryWrapper<Driver> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Driver::getCarrierId, carrierId);
        wrapper.orderByDesc(Driver::getCreatedAt);
        return list(wrapper);
    }
}
