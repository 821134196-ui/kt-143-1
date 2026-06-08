package com.freight.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;
import java.util.List;

@Getter
@AllArgsConstructor
public enum WaybillStatusEnum {

    PENDING_ASSIGN(10, "待派单", "运单已创建，等待系统或调度指派承运方",
            Arrays.asList(20, 99)),

    PENDING_ACCEPT(20, "待接单", "已指派承运方，等待承运方确认接单",
            Arrays.asList(30, 91, 99)),

    IN_TRANSIT(30, "运输中", "承运方已接单，货物在途运输",
            Arrays.asList(40, 80, 99)),

    DELIVERED(40, "已签收", "货物已送达并完成签收",
            Arrays.asList()),

    EXCEPTION(80, "异常", "运输过程出现异常，等待处理",
            Arrays.asList(30, 40, 99)),

    REASSIGNED(90, "已改派", "运单已改派给其他承运方",
            Arrays.asList(20)),

    CARRIER_REJECTED(91, "承运方拒单", "承运方拒绝接单",
            Arrays.asList(20, 99)),

    CANCELLED(99, "已取消", "运单被取消，可能产生违约金",
            Arrays.asList());

    private final Integer code;
    private final String desc;
    private final String detail;
    private final List<Integer> allowedNextStatus;

    public boolean canTransitionTo(WaybillStatusEnum target) {
        return this.allowedNextStatus.contains(target.getCode());
    }

    public static WaybillStatusEnum of(Integer code) {
        if (code == null) return null;
        for (WaybillStatusEnum e : values()) {
            if (e.getCode().equals(code)) return e;
        }
        return null;
    }

    public boolean isTerminal() {
        return this.allowedNextStatus.isEmpty();
    }

    public boolean canCancel() {
        return this == PENDING_ASSIGN || this == PENDING_ACCEPT || this == IN_TRANSIT;
    }

    public boolean canReassign() {
        return this == PENDING_ASSIGN || this == CARRIER_REJECTED;
    }
}
