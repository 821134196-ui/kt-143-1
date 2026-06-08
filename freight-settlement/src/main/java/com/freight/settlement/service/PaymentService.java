package com.freight.settlement.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.freight.settlement.dto.PaymentCreateDTO;
import com.freight.settlement.entity.PaymentRecord;

import java.util.List;

public interface PaymentService extends IService<PaymentRecord> {

    Long createPayment(PaymentCreateDTO dto);

    PaymentRecord getDetail(Long id);

    List<PaymentRecord> getBySettlementId(Long settlementId);

    void confirmPayment(Long id);

    void markFailed(Long id, String reason);
}
