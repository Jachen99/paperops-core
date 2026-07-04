package com.paperops.core.enums;

/**
 * 可切换的数据源名称，需与 {@code sharding.yml} 中 {@code dataSources} 的键保持一致。
 *
 * <p>此处仅提供 PRIMARY/SECONDARY 两个示例数据源，接入实际业务时按需增删。
 */
public enum DataSourceName {
    PRIMARY("primary"),
    SECONDARY("secondary");

    private final String name;

    DataSourceName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
