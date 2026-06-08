package com.freight.settlement.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum SurchargeCalcTypeEnum {

    FIXED(1, "固定金额"),
    PERCENTAGE(2, "百分比");

    private final Integer code;
    private final String desc;

    public static SurchargeCalcTypeEnum of(Integer code) {
        if (code == null) return null;
        for (SurchargeCalcTypeEnum e : values()) {
            if (e.getCode().equals(code)) return e;
        }
        return null;
    }
}
