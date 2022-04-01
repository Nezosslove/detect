package com.gdctjt.core.annotation;

import java.lang.annotation.*;

/**
 * 基础数据元数据注解
 * @author zhangke
 */
@Documented
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface FieldMetadataAnno
{
    /**
     * 字段标识Key，字符串数组，需要按顺序设置并与标识值对应.
     */
    String[] keys();
    /**
     * 字段标识值，字符串数组，需要按顺序设置并与标识Key对应.
     */
    String[] values();
    /**
     * 默认值.
     */
    String defaultValue() default "";
}
