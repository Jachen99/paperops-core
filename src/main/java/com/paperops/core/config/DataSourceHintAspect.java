package com.paperops.core.config;

import com.paperops.core.annotation.DS;
import com.paperops.core.enums.DataSourceName;
import lombok.extern.slf4j.Slf4j;
import org.apache.shardingsphere.infra.hint.HintManager;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

/**
 * 拦截所有标注了 {@link DS} 的方法，通过 ShardingSphere {@link HintManager} 将 SQL 强制路由到指定数据源，
 * 从而实现方法级别的多数据源动态切换。
 */
@Slf4j
@Aspect
@Component
public class DataSourceHintAspect {

    @Pointcut("@annotation(com.paperops.core.annotation.DS)")
    public void hintDataSourcePointcut() {}

    @Around("hintDataSourcePointcut()")
    public Object around(ProceedingJoinPoint joinPoint) throws Throwable {
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        DS annotation = signature.getMethod().getAnnotation(DS.class);
        if (annotation == null) {
            return joinPoint.proceed();
        }
        DataSourceName ds = annotation.value();
        try (HintManager instance = HintManager.getInstance()) {
            instance.setDataSourceName(ds.getName());
            return joinPoint.proceed();
        } catch (Throwable e) {
            log.error("Hint 数据源 [{}] 执行失败: {}", ds.getName(), joinPoint.getSignature(), e);
            throw e;
        }
    }
}
