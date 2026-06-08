package com.freight.common.annotation;

import java.lang.annotation.*;
import java.util.concurrent.TimeUnit;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface Idempotent {

    String prefix() default "idempotent:";

    String key() default "";

    String[] paramNames() default {};

    long expire() default 60;

    TimeUnit timeUnit() default TimeUnit.SECONDS;

    String message() default "请勿重复提交";
}
