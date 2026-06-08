package com.freight.carrier.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.freight.carrier.dto.VehicleAddDTO;
import com.freight.carrier.dto.VehicleQueryDTO;
import com.freight.carrier.entity.Carrier;
import com.freight.carrier.entity.Vehicle;
import com.freight.carrier.mapper.CarrierMapper;
import com.freight.carrier.mapper.VehicleMapper;
import com.freight.carrier.service.VehicleService;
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
public class VehicleServiceImpl extends ServiceImpl<VehicleMapper, Vehicle>
        implements VehicleService {

    private final CarrierMapper carrierMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long addVehicle(VehicleAddDTO dto) {
        Carrier carrier = carrierMapper.selectById(dto.getCarrierId());
        if (carrier == null) {
            throw new BusinessException(ResultCode.CARRIER_NOT_FOUND);
        }
        if (!CertificationStatusEnum.APPROVED.getCode().equals(carrier.getCertificationStatus())) {
            throw new BusinessException(ResultCode.CARRIER_NOT_CERTIFIED);
        }

        LambdaQueryWrapper<Vehicle> existWrapper = new LambdaQueryWrapper<>();
        existWrapper.eq(Vehicle::getPlateNumber, dto.getPlateNumber());
        Long existCount = count(existWrapper);
        if (existCount > 0) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "车牌号已存在");
        }

        Vehicle vehicle = new Vehicle();
        BeanUtils.copyProperties(dto, vehicle);
        vehicle.setStatus(1);
        save(vehicle);

        carrier.setVehicleCount(carrier.getVehicleCount() + 1);
        carrierMapper.updateById(carrier);

        log.info("车辆添加成功, vehicleId={}, plateNumber={}, carrierId={}",
                vehicle.getId(), vehicle.getPlateNumber(), dto.getCarrierId());
        return vehicle.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateVehicle(Long id, VehicleAddDTO dto) {
        Vehicle vehicle = getById(id);
        if (vehicle == null) {
            throw new BusinessException(ResultCode.VEHICLE_NOT_FOUND);
        }

        if (!vehicle.getPlateNumber().equals(dto.getPlateNumber())) {
            LambdaQueryWrapper<Vehicle> existWrapper = new LambdaQueryWrapper<>();
            existWrapper.eq(Vehicle::getPlateNumber, dto.getPlateNumber());
            Long existCount = count(existWrapper);
            if (existCount > 0) {
                throw new BusinessException(ResultCode.BAD_REQUEST, "车牌号已存在");
            }
        }

        BeanUtils.copyProperties(dto, vehicle);
        vehicle.setId(id);
        updateById(vehicle);

        log.info("车辆信息更新成功, vehicleId={}", id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteVehicle(Long id) {
        Vehicle vehicle = getById(id);
        if (vehicle == null) {
            throw new BusinessException(ResultCode.VEHICLE_NOT_FOUND);
        }

        removeById(id);

        Carrier carrier = carrierMapper.selectById(vehicle.getCarrierId());
        if (carrier != null && carrier.getVehicleCount() > 0) {
            carrier.setVehicleCount(carrier.getVehicleCount() - 1);
            carrierMapper.updateById(carrier);
        }

        log.info("车辆删除成功, vehicleId={}", id);
    }

    @Override
    public Vehicle getDetail(Long id) {
        Vehicle vehicle = getById(id);
        if (vehicle == null) {
            throw new BusinessException(ResultCode.VEHICLE_NOT_FOUND);
        }
        return vehicle;
    }

    @Override
    public PageResult<Vehicle> pageQuery(VehicleQueryDTO dto) {
        LambdaQueryWrapper<Vehicle> wrapper = new LambdaQueryWrapper<>();
        if (dto.getCarrierId() != null) {
            wrapper.eq(Vehicle::getCarrierId, dto.getCarrierId());
        }
        if (StringUtils.hasText(dto.getPlateNumber())) {
            wrapper.like(Vehicle::getPlateNumber, dto.getPlateNumber());
        }
        if (dto.getVehicleType() != null) {
            wrapper.eq(Vehicle::getVehicleType, dto.getVehicleType());
        }
        if (dto.getStatus() != null) {
            wrapper.eq(Vehicle::getStatus, dto.getStatus());
        }
        if (StringUtils.hasText(dto.getKeyword())) {
            wrapper.and(w -> w.like(Vehicle::getPlateNumber, dto.getKeyword())
                    .or().like(Vehicle::getVehicleBrand, dto.getKeyword()));
        }
        wrapper.orderByDesc(Vehicle::getCreatedAt);

        Page<Vehicle> page = page(new Page<>(dto.getCurrent(), dto.getSize()), wrapper);
        return PageResult.of(page);
    }

    @Override
    public List<Vehicle> listByCarrierId(Long carrierId) {
        LambdaQueryWrapper<Vehicle> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Vehicle::getCarrierId, carrierId);
        wrapper.orderByDesc(Vehicle::getCreatedAt);
        return list(wrapper);
    }
}
