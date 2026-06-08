package com.freight.insurance.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.freight.common.result.PageResult;
import com.freight.insurance.dto.InsuranceCreateDTO;
import com.freight.insurance.dto.InsuranceQueryDTO;
import com.freight.insurance.entity.CargoInsurance;

public interface CargoInsuranceService extends IService<CargoInsurance> {

    Long createInsurance(InsuranceCreateDTO dto);

    CargoInsurance getDetail(Long id);

    PageResult<CargoInsurance> pageQuery(InsuranceQueryDTO dto);

    void activate(Long id);

    void deactivate(Long id);
}
