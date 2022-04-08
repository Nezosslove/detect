package com.gdctjt.core.annotation;

import java.lang.annotation.*;

/**
 * 查询字段映射注解
 * @author leiyunhong
 * @date 2021-09-02 16:33:44
 */
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface SearchField
{
    /**
     * 映射字段名(如：前端返回updateBy对应updateUserId，不填即关联本身)
     */
    String mappingField() default "";
    /**
     * 关联表名(如：User)
     */
    String tableName();
    /**
     * 查询字段名(如：userName)
     */
    String searchField();
    /**
     * 数据字段value值(数据字典使用)
     */
    String dictionaryValue() default "";

    /**
     * 查询字段名(空代表当前服务，如：supervision-backstage)
     */
    String serviceName() default "";

    /**
     * 查询结果字段名(如：id)
     */
    String resultField() default "id";

    /**
     * 映射字段（mappingField）是否是多个值（用逗号分隔）的字符串(如：8a713d807b3848f5017b39070fb20002,8a713d807b3848f5017b390a4f600003)
     */
    boolean isMultiValues() default false;
}
