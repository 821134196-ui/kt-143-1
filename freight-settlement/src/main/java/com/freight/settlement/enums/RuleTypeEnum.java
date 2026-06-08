package com.freight.settlement.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum RuleTypeEnum {

    MILEAGE(1, "按里程计价"),
    WEIGHT(2, "按重量计价"),
    VOLUME(3, "按体积计价"),
    VEHICLE(4, "按车型计价"),
    FLAT(5, "包干价");

    private final Integer code;
    private final String desc;

    public static RuleTypeEnum of(Integer code) {
        if (code == null) return null;
        for (RuleTypeEnum e : values()) {
            if (e.getCode().equals(code)) return e;
        }
        return null;
    }
}
