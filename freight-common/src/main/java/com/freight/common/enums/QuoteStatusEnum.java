package com.freight.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum QuoteStatusEnum {

    SUBMITTED(10, "已报价"),
    SELECTED(20, "已被选中"),
    REJECTED(30, "已被拒绝"),
    EXPIRED(90, "已过期"),
    CANCELLED(99, "已取消");

    private final Integer code;
    private final String desc;

    public static QuoteStatusEnum of(Integer code) {
        if (code == null) return null;
        for (QuoteStatusEnum e : values()) {
            if (e.getCode().equals(code)) return e;
        }
        return null;
    }
}
