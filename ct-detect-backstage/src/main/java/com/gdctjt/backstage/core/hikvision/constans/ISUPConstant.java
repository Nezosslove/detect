package com.gdctjt.backstage.core.hikvision.constans;

/**
 * ISUP常量.
 * @author liyuci
 * @date 2023-04-01 16:50:55
 */
public class ISUPConstant
{
	/**
	 * Windows动态库地址.
	 */
	public final String win64Path = System.getProperty("user.dir") + "\\ct-detect-backstage\\src\\main\\resources\\lib\\win64\\";
/**
	 * Linux动态库地址.
	 */
//	public final String linuxPath = System.getProperty("user.dir") + "/data/lib/linux/";
	public final String linuxPath = "/data/lib/linux/";
	/**
	 * 海康NetSDK动态库地址
	 */
	public final String win64NetSDKPath = System.getProperty("user.dir") + "\\ct-detect-backstage\\src\\main\\resources\\lib\\hknetsdk\\win64\\";
	public final String linuxNetSDKPath = "/data/lib/hknetsdk/linux/";
	/**
	 * 大华NetSDK动态库地址
	 */
	public final String win64DHNetSDKPath = System.getProperty("user.dir") + "\\ct-detect-backstage\\src\\main\\resources\\lib\\dhnetsdk\\win64\\";
	public final String linuxDHNetSDKPath = "/data/lib/dhnetsdk/linux/";
	/**
	 * 登录句柄.
	 */
	public int lLoginID = -1;
	
	/**
	 * 警告的GPS信息.
	 */
	public final String alarmDataGPS = "GPS";
	/**
	 * 警告的设备IP.
	 */
	public final String alarmDataIpAddress = "ipAddress";
	/**
	 * 警告的时间.
	 */
	public final String alarmDataDateTime = "dateTime";
	/**
	 * 警告的设备标识.
	 */
	public final String alarmDataDeviceID = "deviceID";
	/**
	 * 警告的设备通道.
	 */
	public final String alarmDataChannelID = "channelID";
	/**
	 * 警告的经度.
	 */
	public final String alarmDataGPSLongitude = "GPS.longitude";
	/**
	 * 经度方位：E：东半球，W：西半球.
	 */
	public final String alarmDataGPSDivisionEW = "GPS.divisionEW";
	/**
	 * 警告的纬度.
	 */
	public final String alarmDataGPSLatitude = "GPS.latitude";
	/**
	 * 纬度：N：北半球，S：南半球.
	 */
	public final String alarmDataGPSDivisionNS = "GPS.divisionNS";
}
