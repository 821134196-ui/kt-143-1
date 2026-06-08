package com.freight.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum TrackingAlertTypeEnum {

    ABNORMAL_STOP(1, "异常停车", "车辆在非允许区域停车超过阈值时间"),
    DEVIATION(2, "偏航告警", "车辆偏离规划路线超过阈值距离"),
    GEOFENCE_IN(3, "进入电子围栏", "车辆进入指定地理围栏区域"),
    GEOFENCE_OUT(4, "离开电子围栏", "车辆离开指定地理围栏区域"),
    OVERSPEED(5, "超速告警", "车辆行驶速度超过限制"),
    LOW_FUEL(6, "油量告警", "车辆油量低于安全阈值"),
    TEMPERATURE(7, "温度告警", "冷链运输温度超出范围");

    private final Integer code;
    private final String desc;
    private final String detail;

    public static TrackingAlertTypeEnum of(Integer code) {
        if (code == null) return null;
        for (TrackingAlertTypeEnum e : values()) {
            if (e.getCode().equals(code)) return e;
        }
        return null;
    }
}
