package com.freight.insurance.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.freight.common.exception.BusinessException;
import com.freight.common.result.PageResult;
import com.freight.common.result.ResultCode;
import com.freight.common.util.IdGenerator;
import com.freight.insurance.dto.InsuranceCreateDTO;
import com.freight.insurance.dto.InsuranceQueryDTO;
import com.freight.insurance.entity.CargoInsurance;
import com.freight.insurance.mapper.CargoInsuranceMapper;
import com.freight.insurance.service.CargoInsuranceService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

@Slf4j
@Service
@RequiredArgsConstructor
public class CargoInsuranceServiceImpl extends ServiceImpl<CargoInsuranceMapper, CargoInsurance>
        implements CargoInsuranceService {

    private static final int STATUS_PENDING = 1;
    private static final int STATUS_ACTIVE = 2;
    private static final int STATUS_INACTIVE = 3;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createInsurance(InsuranceCreateDTO dto) {
        CargoInsurance insurance = new CargoInsurance();
        insurance.setInsuranceNo(IdGenerator.orderNo("INS"));
        insurance.setWaybillId(dto.getWaybillId());
        insurance.setCargoOwnerId(dto.getCargoOwnerId());
        insurance.setCarrierId(dto.getCarrierId());
        insurance.setPolicyNo(dto.getPolicyNo());
        insurance.setInsurerName(dto.getInsurerName());
        insurance.setInsuredAmount(dto.getInsuredAmount());
        insurance.setPremium(dto.getPremium());
        insurance.setCoverageStartAt(dto.getCoverageStartAt());
        insurance.setCoverageEndAt(dto.getCoverageEndAt());
        insurance.setStatus(STATUS_PENDING);
        insurance.setTerms(dto.getTerms());
        save(insurance);

        log.info("货运险保单创建成功, insuranceId={}, insuranceNo={}, waybillId={}",
                insurance.getId(), insurance.getInsuranceNo(), insurance.getWaybillId());
        return insurance.getId();
    }

    @Override
    public CargoInsurance getDetail(Long id) {
        CargoInsurance insurance = getById(id);
        if (insurance == null) {
            throw new BusinessException(ResultCode.INSURANCE_NOT_FOUND);
        }
        return insurance;
    }

    @Override
    public PageResult<CargoInsurance> pageQuery(InsuranceQueryDTO dto) {
        LambdaQueryWrapper<CargoInsurance> wrapper = new LambdaQueryWrapper<>();
        if (dto.getWaybillId() != null) {
            wrapper.eq(CargoInsurance::getWaybillId, dto.getWaybillId());
        }
        if (dto.getCargoOwnerId() != null) {
            wrapper.eq(CargoInsurance::getCargoOwnerId, dto.getCargoOwnerId());
        }
        if (dto.getCarrierId() != null) {
            wrapper.eq(CargoInsurance::getCarrierId, dto.getCarrierId());
        }
        if (StringUtils.hasText(dto.getInsuranceNo())) {
            wrapper.eq(CargoInsurance::getInsuranceNo, dto.getInsuranceNo());
        }
        if (StringUtils.hasText(dto.getPolicyNo())) {
            wrapper.eq(CargoInsurance::getPolicyNo, dto.getPolicyNo());
        }
        if (dto.getStatus() != null) {
            wrapper.eq(CargoInsurance::getStatus, dto.getStatus());
        }
        if (StringUtils.hasText(dto.getKeyword())) {
            wrapper.and(w -> w.like(CargoInsurance::getInsuranceNo, dto.getKeyword())
                    .or().like(CargoInsurance::getPolicyNo, dto.getKeyword()));
        }
        wrapper.orderByDesc(CargoInsurance::getCreatedAt);

        Page<CargoInsurance> page = page(new Page<>(dto.getCurrent(), dto.getSize()), wrapper);
        return PageResult.of(page);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void activate(Long id) {
        CargoInsurance insurance = getById(id);
        if (insurance == null) {
            throw new BusinessException(ResultCode.INSURANCE_NOT_FOUND);
        }
        if (STATUS_ACTIVE == insurance.getStatus()) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "保单已生效");
        }
        if (STATUS_INACTIVE == insurance.getStatus()) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "保单已失效，无法生效");
        }
        insurance.setStatus(STATUS_ACTIVE);
        updateById(insurance);
        log.info("保单生效成功, insuranceId={}", id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deactivate(Long id) {
        CargoInsurance insurance = getById(id);
        if (insurance == null) {
            throw new BusinessException(ResultCode.INSURANCE_NOT_FOUND);
        }
        if (STATUS_INACTIVE == insurance.getStatus()) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "保单已失效");
        }
        insurance.setStatus(STATUS_INACTIVE);
        updateById(insurance);
        log.info("保单失效成功, insuranceId={}", id);
    }
}
