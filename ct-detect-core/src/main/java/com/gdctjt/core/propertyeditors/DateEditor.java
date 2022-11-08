package com.gdctjt.core.propertyeditors;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;

import java.beans.PropertyEditorSupport;

/**
 *  格式化日期
 * @author gongjuncheng
 * @date 2019-07-01 09:15:27
 */
public class DateEditor extends PropertyEditorSupport
{
	@Override
    public void setAsText(String text) throws IllegalArgumentException
	{
	    if (StrUtil.isBlank(text) || StrUtil.equals(text.trim(), "undefined") || StrUtil.equals(text.trim(), "null") || text.trim().length() > 23)
        {
            return;
        }
	    String format = "yyyy-MM-dd HH:mm:ss.SSS".substring(0, text.trim().length());
        DateTime dateTime = DateUtil.parse(text, format);
        setValue(dateTime);
    }
}