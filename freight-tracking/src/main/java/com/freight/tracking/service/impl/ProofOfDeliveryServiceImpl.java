package com.freight.tracking.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.freight.common.exception.BusinessException;
import com.freight.common.result.ResultCode;
import com.freight.tracking.dto.SignProofDTO;
import com.freight.tracking.entity.ProofOfDelivery;
import com.freight.tracking.mapper.ProofOfDeliveryMapper;
import com.freight.tracking.service.ProofOfDeliveryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProofOfDeliveryServiceImpl extends ServiceImpl<ProofOfDeliveryMapper, ProofOfDelivery>
        implements ProofOfDeliveryService {

    @Override
    public Long createProof(SignProofDTO dto) {
        ProofOfDelivery existing = getByWaybill(dto.getWaybillId());
        if (existing != null) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "该运单已存在签收凭证");
        }
        ProofOfDelivery proof = new ProofOfDelivery();
        BeanUtils.copyProperties(dto, proof);
        save(proof);
        log.info("签收凭证创建成功, proofId={}, waybillId={}", proof.getId(), dto.getWaybillId());
        return proof.getId();
    }

    @Override
    public ProofOfDelivery getProof(Long id) {
        ProofOfDelivery proof = getById(id);
        if (proof == null) {
            throw new BusinessException(ResultCode.NOT_FOUND, "签收凭证不存在");
        }
        return proof;
    }

    @Override
    public ProofOfDelivery getByWaybill(Long waybillId) {
        LambdaQueryWrapper<ProofOfDelivery> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ProofOfDelivery::getWaybillId, waybillId);
        return getOne(wrapper, false);
    }

    @Override
    public void updateProof(Long id, SignProofDTO dto) {
        ProofOfDelivery proof = getById(id);
        if (proof == null) {
            throw new BusinessException(ResultCode.NOT_FOUND, "签收凭证不存在");
        }
        BeanUtils.copyProperties(dto, proof);
        proof.setId(id);
        updateById(proof);
        log.info("签收凭证更新成功, proofId={}", id);
    }

    @Override
    public void deleteProof(Long id) {
        ProofOfDelivery proof = getById(id);
        if (proof == null) {
            throw new BusinessException(ResultCode.NOT_FOUND, "签收凭证不存在");
        }
        removeById(id);
        log.info("签收凭证删除成功, proofId={}", id);
    }
}
