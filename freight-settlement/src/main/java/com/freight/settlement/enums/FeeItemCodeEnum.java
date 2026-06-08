package com.freight.settlement.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum FeeItemCodeEnum {

    MILEAGE_FEE("MILEAGE_FEE", "里程费"),
    WEIGHT_FEE("WEIGHT_FEE", "重量费"),
    VOLUME_FEE("VOLUME_FEE", "体积费"),
    VEHICLE_FEE("VEHICLE_FEE", "车型附加费"),
    LOADING_FEE("LOADING_FEE", "装货费"),
    UNLOADING_FEE("UNLOADING_FEE", "卸货费"),
    TOLL_FEE("TOLL_FEE", "过路费"),
    WAITING_FEE("WAITING_FEE", "等候费"),
    INSURANCE_FEE("INSURANCE_FEE", "保险费"),
    FLAT_FEE("FLAT_FEE", "包干费");

    private final String code;
    private final String desc;

    public static FeeItemCodeEnum of(String code) {
        if (code == null) return null;
        for (FeeItemCodeEnum e : values()) {
            if (e.getCode().equals(code)) return e;
        }
        return null;
    }
}
