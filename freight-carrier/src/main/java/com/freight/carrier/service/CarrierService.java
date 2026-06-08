package com.freight.carrier.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.freight.carrier.dto.CarrierCertDTO;
import com.freight.carrier.dto.CarrierQueryDTO;
import com.freight.carrier.entity.Carrier;
import com.freight.common.result.PageResult;

public interface CarrierService extends IService<Carrier> {

    Long submitCertification(CarrierCertDTO dto);

    Carrier getDetail(Long id);

    PageResult<Carrier> pageQuery(CarrierQueryDTO dto);

    void approveCertification(Long id, String remark);

    void rejectCertification(Long id, String remark);
}
