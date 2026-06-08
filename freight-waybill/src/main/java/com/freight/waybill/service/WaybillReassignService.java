package com.freight.waybill.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.freight.waybill.dto.WaybillReassignDTO;
import com.freight.waybill.entity.WaybillReassign;

public interface WaybillReassignService extends IService<WaybillReassign> {

    Long reassign(WaybillReassignDTO dto);

    WaybillReassign getByRequestId(String requestId);
}
