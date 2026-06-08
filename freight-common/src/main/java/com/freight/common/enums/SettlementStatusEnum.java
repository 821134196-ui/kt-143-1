package com.freight.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum SettlementStatusEnum {

    PENDING(10, "待确认"),
    CONFIRMED(20, "已确认待支付"),
    PARTIAL_PAID(30, "部分支付"),
    FULLY_PAID(40, "已结清"),
    DISPUTED(80, "有争议"),
    CANCELLED(99, "已取消");

    private final Integer code;
    private final String desc;

    public static SettlementStatusEnum of(Integer code) {
        if (code == null) return null;
        for (SettlementStatusEnum e : values()) {
            if (e.getCode().equals(code)) return e;
        }
        return null;
    }
}
