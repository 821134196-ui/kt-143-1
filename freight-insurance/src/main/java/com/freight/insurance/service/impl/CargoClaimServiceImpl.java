package com.freight.insurance.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.freight.common.enums.ClaimStatusEnum;
import com.freight.common.exception.BusinessException;
import com.freight.common.result.PageResult;
import com.freight.common.result.ResultCode;
import com.freight.common.util.IdGenerator;
import com.freight.insurance.dto.ClaimApproveDTO;
import com.freight.insurance.dto.ClaimInvestigateDTO;
import com.freight.insurance.dto.ClaimQueryDTO;
import com.freight.insurance.dto.ClaimSubmitDTO;
import com.freight.insurance.entity.CargoClaim;
import com.freight.insurance.entity.CargoInsurance;
import com.freight.insurance.mapper.CargoClaimMapper;
import com.freight.insurance.service.CargoClaimService;
import com.freight.insurance.service.CargoInsuranceService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class CargoClaimServiceImpl extends ServiceImpl<CargoClaimMapper, CargoClaim>
        implements CargoClaimService {

    private final CargoInsuranceService cargoInsuranceService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long submitClaim(ClaimSubmitDTO dto) {
        CargoInsurance insurance = cargoInsuranceService.getById(dto.getInsuranceId());
        if (insurance == null) {
            throw new BusinessException(ResultCode.INSURANCE_NOT_FOUND);
        }

        CargoClaim claim = new CargoClaim();
        claim.setClaimNo(IdGenerator.orderNo("CLM"));
        claim.setInsuranceId(dto.getInsuranceId());
        claim.setWaybillId(dto.getWaybillId());
        claim.setClaimantId(dto.getClaimantId());
        claim.setClaimantType(dto.getClaimantType());
        claim.setClaimAmount(dto.getClaimAmount());
        claim.setDamageDesc(dto.getDamageDesc());
        claim.setDamagePhotos(dto.getDamagePhotos());
        claim.setStatus(ClaimStatusEnum.SUBMITTED.getCode());
        claim.setPaidAmount(BigDecimal.ZERO);
        save(claim);

        log.info("理赔单提交成功, claimId={}, claimNo={}, insuranceId={}",
                claim.getId(), claim.getClaimNo(), claim.getInsuranceId());
        return claim.getId();
    }

    @Override
    public CargoClaim getDetail(Long id) {
        CargoClaim claim = getById(id);
        if (claim == null) {
            throw new BusinessException(ResultCode.CLAIM_NOT_FOUND);
        }
        return claim;
    }

    @Override
    public PageResult<CargoClaim> pageQuery(ClaimQueryDTO dto) {
        LambdaQueryWrapper<CargoClaim> wrapper = new LambdaQueryWrapper<>();
        if (dto.getInsuranceId() != null) {
            wrapper.eq(CargoClaim::getInsuranceId, dto.getInsuranceId());
        }
        if (dto.getWaybillId() != null) {
            wrapper.eq(CargoClaim::getWaybillId, dto.getWaybillId());
        }
        if (dto.getClaimantId() != null) {
            wrapper.eq(CargoClaim::getClaimantId, dto.getClaimantId());
        }
        if (dto.getClaimantType() != null) {
            wrapper.eq(CargoClaim::getClaimantType, dto.getClaimantType());
        }
        if (StringUtils.hasText(dto.getClaimNo())) {
            wrapper.eq(CargoClaim::getClaimNo, dto.getClaimNo());
        }
        if (dto.getStatus() != null) {
            wrapper.eq(CargoClaim::getStatus, dto.getStatus());
        }
        if (StringUtils.hasText(dto.getKeyword())) {
            wrapper.and(w -> w.like(CargoClaim::getClaimNo, dto.getKeyword())
                    .or().like(CargoClaim::getDamageDesc, dto.getKeyword()));
        }
        wrapper.orderByDesc(CargoClaim::getCreatedAt);

        Page<CargoClaim> page = page(new Page<>(dto.getCurrent(), dto.getSize()), wrapper);
        return PageResult.of(page);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void investigate(ClaimInvestigateDTO dto) {
        CargoClaim claim = getById(dto.getClaimId());
        if (claim == null) {
            throw new BusinessException(ResultCode.CLAIM_NOT_FOUND);
        }
        ClaimStatusEnum currentStatus = ClaimStatusEnum.of(claim.getStatus());
        if (currentStatus != ClaimStatusEnum.SUBMITTED && currentStatus != ClaimStatusEnum.UNDER_INVESTIGATION) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "当前状态不允许调查处理");
        }
        claim.setStatus(ClaimStatusEnum.UNDER_INVESTIGATION.getCode());
        claim.setInvestigationReport(dto.getInvestigationReport());
        updateById(claim);
        log.info("理赔调查处理完成, claimId={}", dto.getClaimId());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void approve(ClaimApproveDTO dto) {
        CargoClaim claim = getById(dto.getClaimId());
        if (claim == null) {
            throw new BusinessException(ResultCode.CLAIM_NOT_FOUND);
        }
        ClaimStatusEnum currentStatus = ClaimStatusEnum.of(claim.getStatus());
        if (currentStatus != ClaimStatusEnum.UNDER_INVESTIGATION) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "只有调查中状态可以审核");
        }
        if (Boolean.TRUE.equals(dto.getApproved())) {
            if (dto.getApproveAmount() == null) {
                throw new BusinessException(ResultCode.BAD_REQUEST, "理赔通过时必须指定审核金额");
            }
            claim.setStatus(ClaimStatusEnum.APPROVED.getCode());
            claim.setApproveAmount(dto.getApproveAmount());
            claim.setRejectReason(null);
            log.info("理赔审核通过, claimId={}, approveAmount={}", dto.getClaimId(), dto.getApproveAmount());
        } else {
            if (!StringUtils.hasText(dto.getRejectReason())) {
                throw new BusinessException(ResultCode.BAD_REQUEST, "理赔拒绝时必须指定拒绝原因");
            }
            claim.setStatus(ClaimStatusEnum.REJECTED.getCode());
            claim.setRejectReason(dto.getRejectReason());
            claim.setApproveAmount(null);
            log.info("理赔审核拒绝, claimId={}, reason={}", dto.getClaimId(), dto.getRejectReason());
        }
        updateById(claim);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void pay(Long claimId, BigDecimal paidAmount) {
        CargoClaim claim = getById(claimId);
        if (claim == null) {
            throw new BusinessException(ResultCode.CLAIM_NOT_FOUND);
        }
        ClaimStatusEnum currentStatus = ClaimStatusEnum.of(claim.getStatus());
        if (currentStatus != ClaimStatusEnum.APPROVED) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "只有理赔通过状态可以赔付");
        }
        if (paidAmount == null || paidAmount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "赔付金额必须大于0");
        }
        if (paidAmount.compareTo(claim.getApproveAmount()) > 0) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "赔付金额不能超过审核金额");
        }
        claim.setStatus(ClaimStatusEnum.PAID.getCode());
        claim.setPaidAmount(paidAmount);
        updateById(claim);
        log.info("理赔赔付完成, claimId={}, paidAmount={}", claimId, paidAmount);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void close(Long claimId) {
        CargoClaim claim = getById(claimId);
        if (claim == null) {
            throw new BusinessException(ResultCode.CLAIM_NOT_FOUND);
        }
        ClaimStatusEnum currentStatus = ClaimStatusEnum.of(claim.getStatus());
        if (currentStatus == ClaimStatusEnum.CLOSED) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "理赔单已关闭");
        }
        if (currentStatus != ClaimStatusEnum.PAID && currentStatus != ClaimStatusEnum.REJECTED) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "只有已赔付或已拒绝状态可以结案");
        }
        claim.setStatus(ClaimStatusEnum.CLOSED.getCode());
        claim.setClosedAt(LocalDateTime.now());
        updateById(claim);
        log.info("理赔单结案成功, claimId={}", claimId);
    }
}
