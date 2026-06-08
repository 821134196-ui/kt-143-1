package com.freight.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
@AllArgsConstructor
public enum VehicleTypeEnum {

    VAN_SMALL(1, "小型面包车", new BigDecimal("2.0"), new BigDecimal("1.0"), new BigDecimal("3.5")),
    VAN_MEDIUM(2, "中型面包车", new BigDecimal("3.5"), new BigDecimal("1.5"), new BigDecimal("5.0")),
    TRUCK_4_2(3, "4.2米厢货", new BigDecimal("5.0"), new BigDecimal("2.3"), new BigDecimal("8.0")),
    TRUCK_6_8(4, "6.8米厢货", new BigDecimal("10.0"), new BigDecimal("3.0"), new BigDecimal("15.0")),
    TRUCK_9_6(5, "9.6米厢货", new BigDecimal("18.0"), new BigDecimal("4.0"), new BigDecimal("25.0")),
    TRUCK_13_0(6, "13米半挂", new BigDecimal("32.0"), new BigDecimal("4.5"), new BigDecimal("40.0")),
    REFRIGERATED(7, "冷藏车", new BigDecimal("10.0"), new BigDecimal("2.5"), new BigDecimal("18.0")),
    TANKER(8, "罐车", new BigDecimal("25.0"), new BigDecimal("3.0"), new BigDecimal("30.0"));

    private final Integer code;
    private final String desc;
    private final BigDecimal maxWeight;
    private final BigDecimal maxVolume;
    private final BigDecimal basePricePerKm;

    public static VehicleTypeEnum of(Integer code) {
        if (code == null) return null;
        for (VehicleTypeEnum e : values()) {
            if (e.getCode().equals(code)) return e;
        }
        return null;
    }
}
