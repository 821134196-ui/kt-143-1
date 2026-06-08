package com.freight.cargo.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.freight.cargo.dto.SelectQuoteDTO;
import com.freight.cargo.dto.ShipmentDemandCreateDTO;
import com.freight.cargo.dto.ShipmentDemandQueryDTO;
import com.freight.cargo.entity.ShipmentDemand;
import com.freight.common.result.PageResult;

public interface ShipmentDemandService extends IService<ShipmentDemand> {

    Long createDemand(ShipmentDemandCreateDTO dto);

    ShipmentDemand getDetail(Long id);

    PageResult<ShipmentDemand> pageQuery(ShipmentDemandQueryDTO dto);

    void publishDemand(Long id);

    void cancelDemand(Long id, String reason);

    Long selectQuoteAndOrder(SelectQuoteDTO dto);
}
