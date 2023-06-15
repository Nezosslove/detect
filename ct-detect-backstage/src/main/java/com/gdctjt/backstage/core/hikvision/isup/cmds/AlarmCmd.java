package com.gdctjt.backstage.core.hikvision.isup.cmds;


import java.io.File;
import java.util.UUID;

import cn.hutool.core.io.FileUtil;
import com.gdctjt.backstage.core.util.JarUtils;
import org.springframework.amqp.rabbit.connection.CorrelationData;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.alibaba.fastjson.JSONObject;
import com.gdctjt.backstage.core.hikvision.configs.HikvisionISUPConfig;
import com.gdctjt.backstage.core.hikvision.constans.BaseConstants;
import com.gdctjt.backstage.core.hikvision.isup.librarys.HCISUPAlarm;
import com.gdctjt.backstage.core.hikvision.isup.librarys.HCISUPCMS;
import com.gdctjt.backstage.core.hikvision.vo.GPSDataVO;
import com.gdctjt.backstage.core.util.BaseUtils;
import com.gdctjt.rabbitmq.base.constant.DetectRabbitMQConstant;
import com.sun.jna.Native;
import com.sun.jna.Pointer;

import cn.hutool.json.JSONArray;
import lombok.extern.slf4j.Slf4j;

/**
 * 报警服务命令方法.
 * @author liyuci
 * @date 2023-04-01 16:39:00
 */
@Slf4j
@Component
public class AlarmCmd
{
	
	@Autowired
	private RabbitTemplate rabbitTemplate;
	
	public static HCISUPAlarm hcEHomeAlarm = null;
	public static int AlarmHandle = -1; // Alarm监听句柄
	static EHomeMsgCallBack cbEHomeMsgCallBack;// 报警监听回调函数实现
	static HCISUPAlarm.NET_EHOME_ALARM_LISTEN_PARAM net_ehome_alarm_listen_param = new HCISUPAlarm.NET_EHOME_ALARM_LISTEN_PARAM();
	
	/**
	 * 根据不同操作系统选择不同的库文件和库路径
	 *
	 * @return
	 */
	private static boolean CreateSDKInstance()
	{
		if(hcEHomeAlarm == null)
		{
			synchronized(HCISUPAlarm.class)
			{
				String strDllPath = "";
				try
				{
					if(BaseUtils.system.isWindows())
					{
						// win系统加载库路径(路径不要带中文)
						strDllPath = BaseConstants.isup.win64Path + "HCISUPAlarm.dll";
					}
					else if(BaseUtils.system.isLinux())
					{
						// Linux系统加载库路径(路径不要带中文)
						strDllPath = BaseConstants.isup.linuxPath + "libHCISUPAlarm.so";

//						// 解压jar中BOOT-INF/classes/linux-x86-64中的库文件到 配置路径 ${hk_car_speed_check.jna_lib_path} 中
//						String targetFolderInJar = "BOOT-INF/classes/linux-x86-64";
//						// String destDir = "E:/git/gw_iPark/dll/windows_test1";
//						String destDir = strDllPath;
//						File file = new File(destDir);
//						file.mkdirs();
//						JarUtils.extractFilesFromJar(targetFolderInJar, destDir);
					}
//					hcEHomeAlarm = (HCISUPAlarm)Native.loadLibrary(strDllPath, HCISUPAlarm.class);
					hcEHomeAlarm = (HCISUPAlarm)Native.loadLibrary("HCISUPAlarm", HCISUPAlarm.class);
				}
				catch(Exception ex)
				{
					log.error("loadLibrary: " + strDllPath + " Error: " + ex.getMessage());
					return false;
				}
			}
		}
		return true;
	}

	public void eAlarm_Init()
	{
		if(hcEHomeAlarm == null)
		{
			if(!CreateSDKInstance())
			{
				log.error("Load CMS SDK fail");
				return;
			}
		}
		if(BaseUtils.system.isWindows())
		{
			HCISUPCMS.BYTE_ARRAY ptrByteArrayCrypto = new HCISUPCMS.BYTE_ARRAY(256);
			String strPathCrypto = BaseConstants.isup.win64Path + "libeay32.dll";
			System.arraycopy(strPathCrypto.getBytes(), 0, ptrByteArrayCrypto.byValue, 0, strPathCrypto.length());
			ptrByteArrayCrypto.write();
			hcEHomeAlarm.NET_EALARM_SetSDKInitCfg(0, ptrByteArrayCrypto.getPointer());

			// 设置libssl.so所在路径
			HCISUPCMS.BYTE_ARRAY ptrByteArraySsl = new HCISUPCMS.BYTE_ARRAY(256);
			String strPathSsl = BaseConstants.isup.win64Path + "ssleay32.dll";
			System.arraycopy(strPathSsl.getBytes(), 0, ptrByteArraySsl.byValue, 0, strPathSsl.length());
			ptrByteArraySsl.write();
			hcEHomeAlarm.NET_EALARM_SetSDKInitCfg(1, ptrByteArraySsl.getPointer());

			// 报警服务初始化
			boolean bRet = hcEHomeAlarm.NET_EALARM_Init();
			if(!bRet)
			{
				log.error("NET_EALARM_Init failed!");
			}
			// 设置HCAapSDKCom组件库文件夹所在路径
			HCISUPCMS.BYTE_ARRAY ptrByteArrayCom = new HCISUPCMS.BYTE_ARRAY(256);
			String strPathCom = BaseConstants.isup.win64Path + "HCAapSDKCom";
			System.arraycopy(strPathCom.getBytes(), 0, ptrByteArrayCom.byValue, 0, strPathCom.length());
			ptrByteArrayCom.write();
			hcEHomeAlarm.NET_EALARM_SetSDKLocalCfg(5, ptrByteArrayCom.getPointer());
		}
		else if(BaseUtils.system.isLinux())
		{
			HCISUPCMS.BYTE_ARRAY ptrByteArrayCrypto = new HCISUPCMS.BYTE_ARRAY(256);
			String strPathCrypto = BaseConstants.isup.linuxPath + "libcrypto.so";
			System.arraycopy(strPathCrypto.getBytes(), 0, ptrByteArrayCrypto.byValue, 0, strPathCrypto.length());
			ptrByteArrayCrypto.write();
			hcEHomeAlarm.NET_EALARM_SetSDKInitCfg(0, ptrByteArrayCrypto.getPointer());

			// 设置libssl.so所在路径
			HCISUPCMS.BYTE_ARRAY ptrByteArraySsl = new HCISUPCMS.BYTE_ARRAY(256);
			String strPathSsl = BaseConstants.isup.linuxPath + "libssl.so";
			System.arraycopy(strPathSsl.getBytes(), 0, ptrByteArraySsl.byValue, 0, strPathSsl.length());
			ptrByteArraySsl.write();
			hcEHomeAlarm.NET_EALARM_SetSDKInitCfg(1, ptrByteArraySsl.getPointer());
			// 报警服务初始化
			boolean bRet = hcEHomeAlarm.NET_EALARM_Init();
			if(!bRet)
			{
				log.error("NET_EALARM_Init failed!");
			}
			// 设置HCAapSDKCom组件库文件夹所在路径
			HCISUPCMS.BYTE_ARRAY ptrByteArrayCom = new HCISUPCMS.BYTE_ARRAY(256);
			String strPathCom = BaseConstants.isup.linuxPath + "HCAapSDKCom/";
			System.arraycopy(strPathCom.getBytes(), 0, ptrByteArrayCom.byValue, 0, strPathCom.length());
			ptrByteArrayCom.write();
			hcEHomeAlarm.NET_EALARM_SetSDKLocalCfg(5, ptrByteArrayCom.getPointer());
		}

		// 启用SDK写日志
		hcEHomeAlarm.NET_EALARM_SetLogToFile(3, System.getProperty("user.dir") + "/EHomeSDKLog", false);
	}

	/**
	 * 开启报警服务监听
	 */
	public void startAlarmListen(HikvisionISUPConfig hikvisionISUPConfig)
	{
		if(cbEHomeMsgCallBack == null)
		{
			cbEHomeMsgCallBack = new EHomeMsgCallBack();
		}
		// 内部地址
		System.arraycopy(hikvisionISUPConfig.getAlarmInnerIp().getBytes(), 0, net_ehome_alarm_listen_param.struAddress.szIP, 0,
				hikvisionISUPConfig.getAlarmInnerIp().length());
		if(hikvisionISUPConfig.getAlarmType() == 2)
		{
			net_ehome_alarm_listen_param.struAddress.wPort = hikvisionISUPConfig.getAlarmInnerTcpPort().shortValue();
			net_ehome_alarm_listen_param.byProtocolType = 2; // 协议类型：0- TCP，1- UDP, 2-MQTT
		}
		else
		{
			net_ehome_alarm_listen_param.struAddress.wPort = hikvisionISUPConfig.getAlarmInnerUdpPort().shortValue();
			net_ehome_alarm_listen_param.byProtocolType = 1; // 协议类型：0- TCP，1- UDP, 2-MQTT
		}
		net_ehome_alarm_listen_param.fnMsgCb = cbEHomeMsgCallBack;
		net_ehome_alarm_listen_param.byUseCmsPort = 0; // 是否复用CMS端口：0- 不复用，非0- 复用
		net_ehome_alarm_listen_param.write();

		// 启动报警服务器监听
		AlarmHandle = hcEHomeAlarm.NET_EALARM_StartListen(net_ehome_alarm_listen_param);
		if(AlarmHandle < 0)
		{
			log.error("NET_EALARM_StartListen failed, error:" + hcEHomeAlarm.NET_EALARM_GetLastError());
			hcEHomeAlarm.NET_EALARM_Fini();
			return;
		}
		else
		{
			String AlarmListenInfo = new String(net_ehome_alarm_listen_param.struAddress.szIP).trim() + "_"
					+ net_ehome_alarm_listen_param.struAddress.wPort;
			log.info("报警服务器：" + AlarmListenInfo + ",NET_EALARM_StartListen succeed");
		}
	}

	/**
	 * 报警回调函数实现，设备上传事件通过回调函数上传进行解析
	 */
	class EHomeMsgCallBack implements HCISUPAlarm.EHomeMsgCallBack
	{
		@Override
		public boolean invoke(int iHandle, HCISUPAlarm.NET_EHOME_ALARM_MSG pAlarmMsg, Pointer pUser)
		{
//			log.info(new String("AlarmType: ") + pAlarmMsg.dwAlarmType + ",dwAlarmInfoLen:" + pAlarmMsg.dwAlarmInfoLen + ",dwXmlBufLen:"
//					+ pAlarmMsg.dwXmlBufLen);
			if(pAlarmMsg.dwXmlBufLen != 0)
			{
				HCISUPAlarm.BYTE_ARRAY strXMLData = new HCISUPAlarm.BYTE_ARRAY(pAlarmMsg.dwXmlBufLen);
				strXMLData.write();
				Pointer pPlateInfo = strXMLData.getPointer();
				pPlateInfo.write(0, pAlarmMsg.pXmlBuf.getByteArray(0, strXMLData.size()), 0, strXMLData.size());
				strXMLData.read();
				String strXML = new String(strXMLData.byValue).trim();
				log.info(strXML);
			}
			switch(pAlarmMsg.dwAlarmType)
			{
				case 13:
					if(pAlarmMsg.pAlarmInfo != null)
					{
						HCISUPAlarm.NET_EHOME_ALARM_ISAPI_INFO strISAPIData = new HCISUPAlarm.NET_EHOME_ALARM_ISAPI_INFO();
						strISAPIData.write();
						Pointer pISAPIInfo = strISAPIData.getPointer();
						pISAPIInfo.write(0, pAlarmMsg.pAlarmInfo.getByteArray(0, strISAPIData.size()), 0, strISAPIData.size());
						strISAPIData.read();
						if(strISAPIData.dwAlarmDataLen != 0)// Json或者XML数据
						{
							HCISUPAlarm.BYTE_ARRAY m_strISAPIData = new HCISUPAlarm.BYTE_ARRAY(strISAPIData.dwAlarmDataLen);
							m_strISAPIData.write();
							Pointer pPlateInfo = m_strISAPIData.getPointer();
							pPlateInfo.write(0, strISAPIData.pAlarmData.getByteArray(0, m_strISAPIData.size()), 0, m_strISAPIData.size());
							m_strISAPIData.read();
							String json = new String(m_strISAPIData.byValue).trim();
							handlerJson(json);
						}
					}
					break;
				default:
					break;
			}
			return true;
		}
	}
	
	/**
	 * 处理json数据信息.
	 * @author liyuci
	 * @date 2023-04-02 08:55:14
	 * @param json
	 */
	private void handlerJson(String json)
	{
		if(BaseUtils.blank.isNotBlank(json) && BaseUtils.json.isTypeJSON(json))
		{
			// 1、将数据转换成Map
			try
			{
				JSONArray jsonArray = BaseUtils.json.parseArray(json);
				
				// 2、判断是否存在GPS数据信息
				Object gps = BaseUtils.json.getByPath(jsonArray, BaseConstants.isup.alarmDataGPS, null);
				if(BaseUtils.blank.isNotBlank(gps))
				{
					String ipAddress = BaseUtils.json.getByPath(jsonArray, BaseConstants.isup.alarmDataIpAddress, "");
			        String dateTime = BaseUtils.json.getByPath(jsonArray, BaseConstants.isup.alarmDataDateTime, "");
			        String deviceID = BaseUtils.json.getByPath(jsonArray, BaseConstants.isup.alarmDataDeviceID, "");
			        String channelID = BaseUtils.json.getByPath(jsonArray, BaseConstants.isup.alarmDataChannelID, "");
			        String longitude = BaseUtils.json.getByPath(jsonArray, BaseConstants.isup.alarmDataGPSLongitude, "");
			        longitude = BaseUtils.gps.transToCoordinate(longitude);
			        String latitude = BaseUtils.json.getByPath(jsonArray, BaseConstants.isup.alarmDataGPSLatitude, "");
			        latitude = BaseUtils.gps.transToCoordinate(latitude);
			        
			        if(BaseUtils.blank.isNotBlank(dateTime))
			        {
			        	dateTime = dateTime.replaceAll("T", " ");
			        	if(dateTime.length() > 19)
			        	{
			        		dateTime = dateTime.substring(0, 19);
			        	}
			        }
			        String divisionEW = BaseUtils.json.getByPath(jsonArray, BaseConstants.isup.alarmDataGPSDivisionEW, "");
			        String divisionNS = BaseUtils.json.getByPath(jsonArray, BaseConstants.isup.alarmDataGPSDivisionNS, "");
			        // TODO 将坐标信息发送到MQ
			        GPSDataVO gpsDataVO = new GPSDataVO(ipAddress, dateTime, deviceID, channelID, longitude, divisionEW, latitude, divisionNS);
			        CorrelationData correlationData = new CorrelationData(UUID.randomUUID().toString());
					rabbitTemplate.convertAndSend("", DetectRabbitMQConstant.DETECT_VIDEO_CHANNEL_GPS_QUEUE, JSONObject.toJSONString(gpsDataVO),
							correlationData);
				}
			}
			catch(Exception e)
			{
				e.printStackTrace();
				log.error("解析GPS坐标数据有误：" + json);
			}
		}
		else
		{
			log.error("解析GPS坐标数据有误（非Json数据信息）：" + json);
		}
	}
}
