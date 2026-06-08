package com.freight.carrier.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.freight.carrier.dto.CapacityPublishDTO;
import com.freight.carrier.dto.CapacityQueryDTO;
import com.freight.carrier.dto.QuoteSubmitDTO;
import com.freight.carrier.entity.CapacityPublish;
import com.freight.carrier.entity.Carrier;
import com.freight.carrier.mapper.CapacityPublishMapper;
import com.freight.carrier.mapper.CarrierMapper;
import com.freight.carrier.service.CapacityService;
import com.freight.cargo.entity.Quote;
import com.freight.cargo.entity.ShipmentDemand;
import com.freight.cargo.mapper.QuoteMapper;
import com.freight.cargo.mapper.ShipmentDemandMapper;
import com.freight.common.enums.CertificationStatusEnum;
import com.freight.common.enums.QuoteStatusEnum;
import com.freight.common.exception.BusinessException;
import com.freight.common.result.PageResult;
import com.freight.common.result.ResultCode;
import com.freight.common.util.IdGenerator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class CapacityServiceImpl extends ServiceImpl<CapacityPublishMapper, CapacityPublish>
        implements CapacityService {

    private final CarrierMapper carrierMapper;
    private final QuoteMapper quoteMapper;
    private final ShipmentDemandMapper shipmentDemandMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long publishCapacity(CapacityPublishDTO dto) {
        Carrier carrier = carrierMapper.selectById(dto.getCarrierId());
        if (carrier == null) {
            throw new BusinessException(ResultCode.CARRIER_NOT_FOUND);
        }
        if (!CertificationStatusEnum.APPROVED.getCode().equals(carrier.getCertificationStatus())) {
            throw new BusinessException(ResultCode.CARRIER_NOT_CERTIFIED);
        }

        if (dto.getAvailableEndTime().isBefore(dto.getAvailableStartTime())) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "可用结束时间不能早于开始时间");
        }

        CapacityPublish capacity = new CapacityPublish();
        BeanUtils.copyProperties(dto, capacity);
        capacity.setCapacityNo(IdGenerator.orderNo("CAP"));
        capacity.setStatus(1);
        save(capacity);

        log.info("运力发布成功, capacityId={}, capacityNo={}, carrierId={}",
                capacity.getId(), capacity.getCapacityNo(), dto.getCarrierId());
        return capacity.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void offlineCapacity(Long id) {
        CapacityPublish capacity = getById(id);
        if (capacity == null) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "运力信息不存在");
        }

        capacity.setStatus(0);
        updateById(capacity);

        log.info("运力已下线, capacityId={}", id);
    }

    @Override
    public CapacityPublish getDetail(Long id) {
        CapacityPublish capacity = getById(id);
        if (capacity == null) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "运力信息不存在");
        }
        return capacity;
    }

    @Override
    public PageResult<CapacityPublish> pageQuery(CapacityQueryDTO dto) {
        LambdaQueryWrapper<CapacityPublish> wrapper = new LambdaQueryWrapper<>();
        if (dto.getCarrierId() != null) {
            wrapper.eq(CapacityPublish::getCarrierId, dto.getCarrierId());
        }
        if (dto.getVehicleType() != null) {
            wrapper.eq(CapacityPublish::getVehicleType, dto.getVehicleType());
        }
        if (StringUtils.hasText(dto.getDepartureCity())) {
            wrapper.eq(CapacityPublish::getDepartureCity, dto.getDepartureCity());
        }
        if (StringUtils.hasText(dto.getArrivalCity())) {
            wrapper.eq(CapacityPublish::getArrivalCity, dto.getArrivalCity());
        }
        if (dto.getStatus() != null) {
            wrapper.eq(CapacityPublish::getStatus, dto.getStatus());
        }
        if (StringUtils.hasText(dto.getKeyword())) {
            wrapper.and(w -> w.like(CapacityPublish::getCapacityNo, dto.getKeyword())
                    .or().like(CapacityPublish::getDepartureCity, dto.getKeyword())
                    .or().like(CapacityPublish::getArrivalCity, dto.getKeyword()));
        }
        wrapper.orderByDesc(CapacityPublish::getCreatedAt);

        Page<CapacityPublish> page = page(new Page<>(dto.getCurrent(), dto.getSize()), wrapper);
        return PageResult.of(page);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long submitQuote(QuoteSubmitDTO dto) {
        Carrier carrier = carrierMapper.selectById(dto.getCarrierId());
        if (carrier == null) {
            throw new BusinessException(ResultCode.CARRIER_NOT_FOUND);
        }
        if (!CertificationStatusEnum.APPROVED.getCode().equals(carrier.getCertificationStatus())) {
            throw new BusinessException(ResultCode.CARRIER_NOT_CERTIFIED);
        }

        ShipmentDemand demand = shipmentDemandMapper.selectById(dto.getDemandId());
        if (demand == null) {
            throw new BusinessException(ResultCode.SHIPMENT_DEMAND_NOT_FOUND);
        }

        LambdaQueryWrapper<Quote> existWrapper = new LambdaQueryWrapper<>();
        existWrapper.eq(Quote::getDemandId, dto.getDemandId())
                .eq(Quote::getCarrierId, dto.getCarrierId())
                .eq(Quote::getStatus, QuoteStatusEnum.SUBMITTED.getCode());
        Long existCount = quoteMapper.selectCount(existWrapper);
        if (existCount > 0) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "该需求已报价，请勿重复提交");
        }

        if (dto.getEstimatedArrivalTime().isBefore(dto.getEstimatedDepartureTime())) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "预计到达时间不能早于出发时间");
        }

        Quote quote = new Quote();
        BeanUtils.copyProperties(dto, quote);
        quote.setQuoteNo(IdGenerator.orderNo("QTE"));
        quote.setStatus(QuoteStatusEnum.SUBMITTED.getCode());

        int expireHours = dto.getExpireHours() != null ? dto.getExpireHours() : 48;
        quote.setExpireTime(LocalDateTime.now().plusHours(expireHours));

        quoteMapper.insert(quote);

        log.info("报价提交成功, quoteId={}, quoteNo={}, demandId={}, carrierId={}",
                quote.getId(), quote.getQuoteNo(), dto.getDemandId(), dto.getCarrierId());
        return quote.getId();
    }
}
