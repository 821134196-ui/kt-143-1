package com.freight.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ClaimStatusEnum {

    SUBMITTED(10, "已提交"),
    UNDER_INVESTIGATION(20, "调查中"),
    APPROVED(30, "理赔通过"),
    REJECTED(40, "理赔拒绝"),
    PAID(50, "已赔付"),
    CLOSED(99, "已关闭");

    private final Integer code;
    private final String desc;

    public static ClaimStatusEnum of(Integer code) {
        if (code == null) return null;
        for (ClaimStatusEnum e : values()) {
            if (e.getCode().equals(code)) return e;
        }
        return null;
    }
}
