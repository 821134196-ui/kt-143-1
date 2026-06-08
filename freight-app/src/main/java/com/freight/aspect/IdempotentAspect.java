package com.freight.aspect;

import cn.hutool.crypto.digest.DigestUtil;
import com.freight.common.annotation.Idempotent;
import com.freight.common.exception.IdempotentException;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.expression.EvaluationContext;
import org.springframework.expression.ExpressionParser;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.expression.spel.support.StandardEvaluationContext;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.util.concurrent.TimeUnit;

@Slf4j
@Aspect
@Component
@RequiredArgsConstructor
public class IdempotentAspect {

    private final RedisTemplate<String, Object> redisTemplate;
    private final ExpressionParser parser = new SpelExpressionParser();

    @Around("@annotation(idempotent)")
    public Object around(ProceedingJoinPoint pjp, Idempotent idempotent) throws Throwable {
        String key = buildKey(pjp, idempotent);
        String cacheKey = idempotent.prefix() + key;

        Boolean success = redisTemplate.opsForValue()
                .setIfAbsent(cacheKey, "1", idempotent.expire(), idempotent.timeUnit());

        if (Boolean.FALSE.equals(success)) {
            log.warn("幂等校验不通过, cacheKey={}", cacheKey);
            throw new IdempotentException(idempotent.message());
        }

        try {
            return pjp.proceed();
        } catch (Throwable e) {
            redisTemplate.delete(cacheKey);
            throw e;
        }
    }

    private String buildKey(ProceedingJoinPoint pjp, Idempotent idempotent) {
        if (idempotent.key().isEmpty() && idempotent.paramNames().length == 0) {
            return defaultKey();
        }

        if (!idempotent.key().isEmpty()) {
            return parseSpelKey(pjp, idempotent.key());
        }

        return parseParamNames(pjp, idempotent.paramNames());
    }

    private String defaultKey() {
        ServletRequestAttributes attrs = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attrs != null) {
            HttpServletRequest request = attrs.getRequest();
            String uri = request.getRequestURI();
            String method = request.getMethod();
            return DigestUtil.md5Hex(method + ":" + uri);
        }
        return String.valueOf(System.currentTimeMillis());
    }

    private String parseSpelKey(ProceedingJoinPoint pjp, String keyExpression) {
        MethodSignature signature = (MethodSignature) pjp.getSignature();
        Method method = signature.getMethod();
        Parameter[] parameters = method.getParameters();
        Object[] args = pjp.getArgs();

        EvaluationContext context = new StandardEvaluationContext();
        for (int i = 0; i < parameters.length; i++) {
            context.setVariable(parameters[i].getName(), args[i]);
        }

        Object value = parser.parseExpression(keyExpression).getValue(context);
        return value != null ? String.valueOf(value.hashCode()) : defaultKey();
    }

    private String parseParamNames(ProceedingJoinPoint pjp, String[] paramNames) {
        MethodSignature signature = (MethodSignature) pjp.getSignature();
        Method method = signature.getMethod();
        Parameter[] parameters = method.getParameters();
        Object[] args = pjp.getArgs();

        StringBuilder sb = new StringBuilder();
        for (String paramName : paramNames) {
            for (int i = 0; i < parameters.length; i++) {
                if (paramName.equals(parameters[i].getName())) {
                    sb.append(args[i]).append(":");
                    break;
                }
            }
        }
        return DigestUtil.md5Hex(sb.toString());
    }
}
