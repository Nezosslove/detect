package com.gdctjt.core.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 数据字典注解.
 * @author liyuci
 * @date 2022-03-02 09:13:28
 */
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Dict
{
	// 对应着数据字典的value字段，必须填入
	String value();
}
