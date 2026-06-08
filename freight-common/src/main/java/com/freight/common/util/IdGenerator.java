package com.freight.common.util;

import cn.hutool.core.util.IdUtil;

public final class IdGenerator {

    private IdGenerator() {
    }

    public static Long nextId() {
        return IdUtil.getSnowflakeNextId();
    }

    public static String nextIdStr() {
        return IdUtil.getSnowflakeNextIdStr();
    }

    public static String orderNo(String prefix) {
        return prefix + IdUtil.getSnowflakeNextIdStr();
    }
}
