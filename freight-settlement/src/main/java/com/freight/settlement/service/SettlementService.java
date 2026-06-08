package com.freight.settlement.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.freight.common.result.PageResult;
import com.freight.settlement.dto.SettlementQueryDTO;
import com.freight.settlement.entity.PriceDetail;
import com.freight.settlement.entity.SettlementBill;

import java.util.List;

public interface SettlementService extends IService<SettlementBill> {

    Long createSettlement(SettlementBill bill, List<PriceDetail> details);

    SettlementBill getDetail(Long id);

    List<PriceDetail> getPriceDetails(Long settlementId);

    PageResult<SettlementBill> pageQuery(SettlementQueryDTO dto);

    void confirmSettlement(Long id);

    void disputeSettlement(Long id, String reason);

    void cancelSettlement(Long id, String reason);
}
