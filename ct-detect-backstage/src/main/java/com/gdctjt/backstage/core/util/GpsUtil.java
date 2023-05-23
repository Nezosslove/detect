package com.gdctjt.backstage.core.util;

/**
 * GPS工具类.
 * @author liyuci
 * @date 2023-04-02 10:11:04
 */
public class GpsUtil
{
	/**
	 * 转换为经纬度.
	 * @author liyuci
	 * @date 2023-04-02 10:29:51
	 * @param val		整型数字的经纬度
	 * @return
	 */
	public String transToCoordinate(String val)
	{
		StringBuilder result = new StringBuilder("");
		if(BaseUtils.blank.isNotBlank(val) && BaseUtils.string.isNumber(val))
		{
			Integer value = new Integer(val);
			
			int du = value / 3600 / 100;
			int m = (value - du * 3600 * 100) / 100 / 60;
			int s = (value - du * 3600 * 100 - m * 60 * 100) / 100;
			int ss = value - du * 3600 * 100 - m * 60 * 100 - s * 100;

			result.append(du + ".");
			if(m < 10)
			{
				result.append("0" + m);
			}
			else
			{
				result.append(m);
			}
			if(s < 10)
			{
				result.append("0" + s);
			}
			else
			{
				result.append(s);
			}
			if(ss < 10)
			{
				result.append("0" + ss);
			}
			else
			{
				result.append(ss);
			}
		}
		return result.toString();
	}
}
