package com.freight.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum DemandStatusEnum {

    DRAFT(0, "草稿"),
    PUBLISHED(10, "已发布待询价"),
    QUOTING(20, "报价中"),
    SELECTED(30, "已选承运方"),
    ORDERED(40, "已生成运单"),
    EXPIRED(90, "已过期"),
    CANCELLED(99, "已取消");

    private final Integer code;
    private final String desc;

    public static DemandStatusEnum of(Integer code) {
        if (code == null) return null;
        for (DemandStatusEnum e : values()) {
            if (e.getCode().equals(code)) return e;
        }
        return null;
    }
}
