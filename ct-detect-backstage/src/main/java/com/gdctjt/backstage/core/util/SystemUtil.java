package com.gdctjt.backstage.core.util;

/**
 * 操作系统工具类.
 * @author liyuci
 * @date 2022-11-12 10:06:55
 */
public class SystemUtil
{
	/**
	 * 判断操作系统是否为Windows.
	 * @author liyuci
	 * @date 2022-11-12 10:08:18
	 * @return
	 */
	public boolean isWindows()
	{
		String osName = getOsName();
		return osName != null && osName.toLowerCase().startsWith("windows");
	}

	/**
	 * 判断操作系统是否为MacOS.
	 * @author liyuci
	 * @date 2022-11-12 10:08:09
	 * @return
	 */
	public boolean isMacOs()
	{
		String osName = getOsName();
		return osName != null && osName.toLowerCase().startsWith("mac");
	}

	/**
	 * 判断操作系统是否为Linux.
	 * @author liyuci
	 * @date 2022-11-12 10:07:39
	 * @return
	 */
	public boolean isLinux()
	{
		String osName = getOsName();
		return (osName != null && osName.toLowerCase().startsWith("linux")) || (!isWindows() && !isMacOs());
	}

	/**
	 * 获取操作系统名称.
	 * @author liyuci
	 * @date 2022-11-12 10:07:24
	 * @return
	 */
	public String getOsName()
	{
		return System.getProperty("os.name");
	}
	
}
