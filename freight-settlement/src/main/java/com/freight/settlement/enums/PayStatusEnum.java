package com.freight.settlement.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum PayStatusEnum {

    PENDING(10, "待支付"),
    PAID(20, "已支付"),
    FAILED(30, "支付失败"),
    REFUNDED(40, "已退款");

    private final Integer code;
    private final String desc;

    public static PayStatusEnum of(Integer code) {
        if (code == null) return null;
        for (PayStatusEnum e : values()) {
            if (e.getCode().equals(code)) return e;
        }
        return null;
    }
}
