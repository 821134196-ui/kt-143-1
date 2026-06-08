package com.freight.carrier.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.freight.carrier.dto.CapacityPublishDTO;
import com.freight.carrier.dto.CapacityQueryDTO;
import com.freight.carrier.dto.QuoteSubmitDTO;
import com.freight.carrier.entity.CapacityPublish;
import com.freight.common.result.PageResult;

public interface CapacityService extends IService<CapacityPublish> {

    Long publishCapacity(CapacityPublishDTO dto);

    void offlineCapacity(Long id);

    CapacityPublish getDetail(Long id);

    PageResult<CapacityPublish> pageQuery(CapacityQueryDTO dto);

    Long submitQuote(QuoteSubmitDTO dto);
}
