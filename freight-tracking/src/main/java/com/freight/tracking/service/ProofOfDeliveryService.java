package com.freight.tracking.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.freight.tracking.dto.SignProofDTO;
import com.freight.tracking.entity.ProofOfDelivery;

public interface ProofOfDeliveryService extends IService<ProofOfDelivery> {

    Long createProof(SignProofDTO dto);

    ProofOfDelivery getProof(Long id);

    ProofOfDelivery getByWaybill(Long waybillId);

    void updateProof(Long id, SignProofDTO dto);

    void deleteProof(Long id);
}
