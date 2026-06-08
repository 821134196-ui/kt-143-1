package com.freight.cargo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.freight.cargo.dto.SelectQuoteDTO;
import com.freight.cargo.dto.ShipmentDemandCreateDTO;
import com.freight.cargo.dto.ShipmentDemandQueryDTO;
import com.freight.cargo.entity.CargoItem;
import com.freight.cargo.entity.Quote;
import com.freight.cargo.entity.ShipmentDemand;
import com.freight.cargo.mapper.CargoItemMapper;
import com.freight.cargo.mapper.QuoteMapper;
import com.freight.cargo.mapper.ShipmentDemandMapper;
import com.freight.cargo.service.ShipmentDemandService;
import com.freight.common.enums.DemandStatusEnum;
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
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ShipmentDemandServiceImpl extends ServiceImpl<ShipmentDemandMapper, ShipmentDemand>
        implements ShipmentDemandService {

    private final CargoItemMapper cargoItemMapper;
    private final QuoteMapper quoteMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createDemand(ShipmentDemandCreateDTO dto) {
        ShipmentDemand demand = new ShipmentDemand();
        BeanUtils.copyProperties(dto, demand);
        demand.setDemandNo(IdGenerator.orderNo("DEM"));
        demand.setStatus(DemandStatusEnum.DRAFT.getCode());
        demand.setExpireTime(LocalDateTime.now().plusDays(7));
        if (dto.getInsuranceRequired() != null) {
            demand.setInsuranceRequired(dto.getInsuranceRequired() ? "Y" : "N");
        }
        save(demand);

        if (dto.getCargoItems() != null && !dto.getCargoItems().isEmpty()) {
            List<Long> itemIds = new ArrayList<>();
            for (ShipmentDemandCreateDTO.CargoItemDTO itemDTO : dto.getCargoItems()) {
                CargoItem item = new CargoItem();
                BeanUtils.copyProperties(itemDTO, item);
                item.setDemandId(demand.getId());
                cargoItemMapper.insert(item);
                itemIds.add(item.getId());
            }
            demand.setCargoItemIds(itemIds);
            updateById(demand);
        }

        log.info("发货需求创建成功, demandId={}, demandNo={}", demand.getId(), demand.getDemandNo());
        return demand.getId();
    }

    @Override
    public ShipmentDemand getDetail(Long id) {
        ShipmentDemand demand = getById(id);
        if (demand == null) {
            throw new BusinessException(ResultCode.SHIPMENT_DEMAND_NOT_FOUND);
        }
        return demand;
    }

    @Override
    public PageResult<ShipmentDemand> pageQuery(ShipmentDemandQueryDTO dto) {
        LambdaQueryWrapper<ShipmentDemand> wrapper = new LambdaQueryWrapper<>();
        if (dto.getCargoOwnerId() != null) {
            wrapper.eq(ShipmentDemand::getCargoOwnerId, dto.getCargoOwnerId());
        }
        if (dto.getStatus() != null) {
            wrapper.eq(ShipmentDemand::getStatus, dto.getStatus());
        }
        if (dto.getCargoType() != null) {
            wrapper.eq(ShipmentDemand::getCargoType, dto.getCargoType());
        }
        if (StringUtils.hasText(dto.getLoadingCity())) {
            wrapper.eq(ShipmentDemand::getLoadingCity, dto.getLoadingCity());
        }
        if (StringUtils.hasText(dto.getUnloadingCity())) {
            wrapper.eq(ShipmentDemand::getUnloadingCity, dto.getUnloadingCity());
        }
        if (StringUtils.hasText(dto.getKeyword())) {
            wrapper.and(w -> w.like(ShipmentDemand::getDemandNo, dto.getKeyword())
                    .or().like(ShipmentDemand::getCargoName, dto.getKeyword()));
        }
        wrapper.orderByDesc(ShipmentDemand::getCreatedAt);

        Page<ShipmentDemand> page = page(new Page<>(dto.getCurrent(), dto.getSize()), wrapper);
        return PageResult.of(page);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void publishDemand(Long id) {
        ShipmentDemand demand = getById(id);
        if (demand == null) {
            throw new BusinessException(ResultCode.SHIPMENT_DEMAND_NOT_FOUND);
        }
        if (!DemandStatusEnum.DRAFT.getCode().equals(demand.getStatus())) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "只有草稿状态可以发布");
        }
        demand.setStatus(DemandStatusEnum.PUBLISHED.getCode());
        updateById(demand);
        log.info("发货需求已发布, demandId={}", id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void cancelDemand(Long id, String reason) {
        ShipmentDemand demand = getById(id);
        if (demand == null) {
            throw new BusinessException(ResultCode.SHIPMENT_DEMAND_NOT_FOUND);
        }
        DemandStatusEnum status = DemandStatusEnum.of(demand.getStatus());
        if (status == DemandStatusEnum.ORDERED || status == DemandStatusEnum.CANCELLED) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "当前状态不允许取消");
        }
        demand.setStatus(DemandStatusEnum.CANCELLED.getCode());
        demand.setRemark(reason);
        updateById(demand);
        log.info("发货需求已取消, demandId={}, reason={}", id, reason);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long selectQuoteAndOrder(SelectQuoteDTO dto) {
        ShipmentDemand demand = getById(dto.getDemandId());
        if (demand == null) {
            throw new BusinessException(ResultCode.SHIPMENT_DEMAND_NOT_FOUND);
        }
        Quote quote = quoteMapper.selectById(dto.getQuoteId());
        if (quote == null) {
            throw new BusinessException(ResultCode.QUOTE_NOT_FOUND);
        }
        if (!demand.getId().equals(quote.getDemandId())) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "报价与需求不匹配");
        }
        if (!QuoteStatusEnum.SUBMITTED.getCode().equals(quote.getStatus())) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "报价状态不允许被选中");
        }

        quote.setStatus(QuoteStatusEnum.SELECTED.getCode());
        quoteMapper.updateById(quote);

        demand.setStatus(DemandStatusEnum.SELECTED.getCode());
        demand.setSelectedQuoteId(quote.getId());
        demand.setSelectedCarrierId(quote.getCarrierId());
        updateById(demand);

        log.info("货主选中报价, demandId={}, quoteId={}, carrierId={}",
                demand.getId(), quote.getId(), quote.getCarrierId());

        return demand.getId();
    }
}
