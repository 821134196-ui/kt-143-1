package com.freight.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum CargoTypeEnum {

    GENERAL(1, "普通货物"),
    FRAGILE(2, "易碎品"),
    HAZARDOUS(3, "危险品"),
    REFRIGERATED(4, "冷链货物"),
    BULK(5, "散货"),
    CONTAINER(6, "集装箱"),
    LIVE_STOCK(7, "活体");

    private final Integer code;
    private final String desc;

    public static CargoTypeEnum of(Integer code) {
        if (code == null) return null;
        for (CargoTypeEnum e : values()) {
            if (e.getCode().equals(code)) return e;
        }
        return null;
    }
}
