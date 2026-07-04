package com.paperops.core.annotation;

import com.paperops.core.enums.DataSourceName;

import java.lang.annotation.*;

/**
 * 标注在方法上，声明该方法应路由到哪个数据源执行（配合 {@link com.paperops.core.config.DataSourceHintAspect} 使用）。
 */
@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface DS {

    /**
     * 数据源名称
     */
    DataSourceName value();

}
