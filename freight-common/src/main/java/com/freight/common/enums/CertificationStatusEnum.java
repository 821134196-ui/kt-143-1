package com.freight.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum CertificationStatusEnum {

    NOT_SUBMITTED(0, "未提交"),
    UNDER_REVIEW(10, "审核中"),
    APPROVED(20, "已认证"),
    REJECTED(30, "审核未通过"),
    EXPIRED(40, "已过期");

    private final Integer code;
    private final String desc;

    public static CertificationStatusEnum of(Integer code) {
        if (code == null) return null;
        for (CertificationStatusEnum e : values()) {
            if (e.getCode().equals(code)) return e;
        }
        return null;
    }
}
