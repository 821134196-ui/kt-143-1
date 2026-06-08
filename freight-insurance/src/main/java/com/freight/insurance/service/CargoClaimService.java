package com.freight.insurance.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.freight.common.result.PageResult;
import com.freight.insurance.dto.ClaimApproveDTO;
import com.freight.insurance.dto.ClaimInvestigateDTO;
import com.freight.insurance.dto.ClaimQueryDTO;
import com.freight.insurance.dto.ClaimSubmitDTO;
import com.freight.insurance.entity.CargoClaim;

import java.math.BigDecimal;

public interface CargoClaimService extends IService<CargoClaim> {

    Long submitClaim(ClaimSubmitDTO dto);

    CargoClaim getDetail(Long id);

    PageResult<CargoClaim> pageQuery(ClaimQueryDTO dto);

    void investigate(ClaimInvestigateDTO dto);

    void approve(ClaimApproveDTO dto);

    void pay(Long claimId, BigDecimal paidAmount);

    void close(Long claimId);
}
