package com.freight.waybill.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.freight.common.result.PageResult;
import com.freight.waybill.dto.*;
import com.freight.waybill.entity.Waybill;

public interface WaybillService extends IService<Waybill> {

    Long createWaybill(WaybillCreateDTO dto);

    Waybill getDetail(Long id);

    PageResult<Waybill> pageQuery(WaybillQueryDTO dto);

    void acceptWaybill(Long id, Long operatorId);

    void rejectWaybill(Long id, Long operatorId, String reason);

    void startTransit(Long id, Long operatorId);

    void reportException(Long id, Long operatorId, String reason);

    void resolveException(Long id, Long operatorId, String reason);

    void signWaybill(WaybillSignDTO dto);

    void cancelWaybill(WaybillCancelDTO dto);
}
