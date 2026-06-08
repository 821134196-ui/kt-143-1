package com.freight.carrier.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.freight.carrier.dto.CarrierCertDTO;
import com.freight.carrier.dto.CarrierQueryDTO;
import com.freight.carrier.entity.Carrier;
import com.freight.carrier.mapper.CarrierMapper;
import com.freight.carrier.service.CarrierService;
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

@Slf4j
@Service
@RequiredArgsConstructor
public class CarrierServiceImpl extends ServiceImpl<CarrierMapper, Carrier>
        implements CarrierService {

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long submitCertification(CarrierCertDTO dto) {
        Carrier carrier = getById(dto.getCarrierId());
        if (carrier == null) {
            carrier = new Carrier();
        }

        CertificationStatusEnum currentStatus = CertificationStatusEnum.of(carrier.getCertificationStatus());
        if (currentStatus == CertificationStatusEnum.UNDER_REVIEW) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "认证审核中，请勿重复提交");
        }

        BeanUtils.copyProperties(dto, carrier);
        carrier.setCertificationStatus(CertificationStatusEnum.UNDER_REVIEW.getCode());
        carrier.setCertificationRemark(null);

        if (carrier.getId() == null) {
            carrier.setLevel(1);
            carrier.setCreditScore(100);
            carrier.setVehicleCount(0);
            carrier.setDriverCount(0);
            save(carrier);
        } else {
            updateById(carrier);
        }

        log.info("承运方资质认证提交成功, carrierId={}, carrierName={}", carrier.getId(), carrier.getCarrierName());
        return carrier.getId();
    }

    @Override
    public Carrier getDetail(Long id) {
        Carrier carrier = getById(id);
        if (carrier == null) {
            throw new BusinessException(ResultCode.CARRIER_NOT_FOUND);
        }
        return carrier;
    }

    @Override
    public PageResult<Carrier> pageQuery(CarrierQueryDTO dto) {
        LambdaQueryWrapper<Carrier> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(dto.getCarrierName())) {
            wrapper.like(Carrier::getCarrierName, dto.getCarrierName());
        }
        if (StringUtils.hasText(dto.getContactPhone())) {
            wrapper.eq(Carrier::getContactPhone, dto.getContactPhone());
        }
        if (dto.getCertificationStatus() != null) {
            wrapper.eq(Carrier::getCertificationStatus, dto.getCertificationStatus());
        }
        if (dto.getLevel() != null) {
            wrapper.eq(Carrier::getLevel, dto.getLevel());
        }
        if (StringUtils.hasText(dto.getCity())) {
            wrapper.eq(Carrier::getCity, dto.getCity());
        }
        if (StringUtils.hasText(dto.getKeyword())) {
            wrapper.and(w -> w.like(Carrier::getCarrierName, dto.getKeyword())
                    .or().like(Carrier::getCompanyName, dto.getKeyword())
                    .or().like(Carrier::getContactPhone, dto.getKeyword()));
        }
        wrapper.orderByDesc(Carrier::getCreatedAt);

        Page<Carrier> page = page(new Page<>(dto.getCurrent(), dto.getSize()), wrapper);
        return PageResult.of(page);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void approveCertification(Long id, String remark) {
        Carrier carrier = getById(id);
        if (carrier == null) {
            throw new BusinessException(ResultCode.CARRIER_NOT_FOUND);
        }
        if (!CertificationStatusEnum.UNDER_REVIEW.getCode().equals(carrier.getCertificationStatus())) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "当前状态不允许审核通过");
        }

        carrier.setCertificationStatus(CertificationStatusEnum.APPROVED.getCode());
        carrier.setCertificationRemark(remark);
        updateById(carrier);

        log.info("承运方资质认证审核通过, carrierId={}", id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void rejectCertification(Long id, String remark) {
        Carrier carrier = getById(id);
        if (carrier == null) {
            throw new BusinessException(ResultCode.CARRIER_NOT_FOUND);
        }
        if (!CertificationStatusEnum.UNDER_REVIEW.getCode().equals(carrier.getCertificationStatus())) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "当前状态不允许审核驳回");
        }

        carrier.setCertificationStatus(CertificationStatusEnum.REJECTED.getCode());
        carrier.setCertificationRemark(remark);
        updateById(carrier);

        log.info("承运方资质认证审核驳回, carrierId={}, reason={}", id, remark);
    }
}
