package com.freight.common.result;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ResultCode {

    SUCCESS(200, "操作成功"),
    BAD_REQUEST(400, "请求参数错误"),
    UNAUTHORIZED(401, "未登录或token已过期"),
    FORBIDDEN(403, "没有相关权限"),
    NOT_FOUND(404, "请求资源不存在"),
    INTERNAL_SERVER_ERROR(500, "服务器内部错误"),

    PARAM_VALIDATE_ERROR(1001, "参数校验失败"),
    IDEMPOTENT_DUPLICATE(1002, "重复请求"),

    WAYBILL_NOT_FOUND(2001, "运单不存在"),
    WAYBILL_STATUS_ILLEGAL(2002, "运单状态不允许此操作"),
    WAYBILL_ASSIGN_DUPLICATE(2003, "运单改派请求重复"),
    WAYBILL_CANCEL_FAILED(2004, "运单取消失败"),

    CARRIER_NOT_FOUND(3001, "承运方不存在"),
    CARRIER_NOT_CERTIFIED(3002, "承运方未通过资质认证"),
    VEHICLE_NOT_FOUND(3003, "车辆不存在"),
    DRIVER_NOT_FOUND(3004, "司机不存在"),

    CARGO_OWNER_NOT_FOUND(4001, "货主不存在"),
    SHIPMENT_DEMAND_NOT_FOUND(4002, "发货需求不存在"),
    QUOTE_NOT_FOUND(4003, "报价不存在"),

    TRACKING_UPLOAD_FAILED(5001, "轨迹上报失败"),
    GEOFENCE_ALERT(5002, "电子围栏告警"),

    SETTLEMENT_NOT_FOUND(6001, "结算单不存在"),
    PRICE_CALCULATE_FAILED(6002, "运费计算失败"),

    INSURANCE_NOT_FOUND(7001, "保单不存在"),
    CLAIM_NOT_FOUND(7002, "理赔单不存在");

    private final Integer code;
    private final String message;
}
