package com.gdctjt.core.annotation;

import java.lang.annotation.*;

/**
 * 业务类型元数据注解
 * @author zhangke
 */
@Documented
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface TableMetadataAnno
{
    /**
     * 编号，存在多个时任选其一.
     */
    String code();
    /**
     * 检测记录表名称.
     */
    String name();
}
