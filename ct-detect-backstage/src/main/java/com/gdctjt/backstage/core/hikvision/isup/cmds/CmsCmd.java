package com.gdctjt.backstage.core.hikvision.isup.cmds;

import java.io.IOException;

import org.springframework.stereotype.Component;

import com.gdctjt.backstage.core.hikvision.configs.HikvisionISUPConfig;
import com.gdctjt.backstage.core.hikvision.constans.BaseConstants;
import com.gdctjt.backstage.core.hikvision.isup.librarys.HCISUPCMS;
import com.gdctjt.backstage.core.util.BaseUtils;
import com.sun.jna.Native;
import com.sun.jna.Pointer;
import lombok.extern.slf4j.Slf4j;


/**
 * 注册服务命令方法.
 * @author liyuci
 * @date 2023-04-01 16:57:03
 */
@Slf4j
@Component
public class CmsCmd
{
	public static HCISUPCMS hCEhomeCMS = null;
	public static int CmsHandle = -1; // CMS监听句柄
	static FRegisterCallBack fRegisterCallBack;// 注册回调函数实现
	HCISUPCMS.NET_EHOME_CMS_LISTEN_PARAM struCMSListenPara = new HCISUPCMS.NET_EHOME_CMS_LISTEN_PARAM();
	HikvisionISUPConfig hikvisionISUPConfig;
	
	/**
	 * 根据不同操作系统选择不同的库文件和库路径
	 *
	 * @return
	 */
	private static boolean CreateSDKInstance()
	{
		if(hCEhomeCMS == null)
		{
			synchronized(HCISUPCMS.class)
			{
				String strDllPath = "";
				try
				{
					if(BaseUtils.system.isWindows())
						// win系统加载库路径(路径不要带中文)
						strDllPath = BaseConstants.isup.win64Path + "HCISUPCMS.dll";
					else if(BaseUtils.system.isLinux())
						// Linux系统加载库路径(路径不要带中文)
						strDllPath = BaseConstants.isup.linuxPath + "libHCISUPCMS.so";
					hCEhomeCMS = (HCISUPCMS)Native.loadLibrary(strDllPath, HCISUPCMS.class);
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

	/**
	 * cms服务初始化，开启监听
	 * @throws IOException
	 */
	public void cMS_Init() throws IOException
	{

		if(hCEhomeCMS == null)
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
			hCEhomeCMS.NET_ECMS_SetSDKInitCfg(0, ptrByteArrayCrypto.getPointer());

			// 设置libssl.so所在路径
			HCISUPCMS.BYTE_ARRAY ptrByteArraySsl = new HCISUPCMS.BYTE_ARRAY(256);
			String strPathSsl = BaseConstants.isup.win64Path + "ssleay32.dll";
			System.arraycopy(strPathSsl.getBytes(), 0, ptrByteArraySsl.byValue, 0, strPathSsl.length());
			ptrByteArraySsl.write();
			hCEhomeCMS.NET_ECMS_SetSDKInitCfg(1, ptrByteArraySsl.getPointer());
			// 注册服务初始化
			hCEhomeCMS.NET_ECMS_Init();
			// 设置HCAapSDKCom组件库文件夹所在路径
			HCISUPCMS.BYTE_ARRAY ptrByteArrayCom = new HCISUPCMS.BYTE_ARRAY(256);
			String strPathCom = BaseConstants.isup.win64Path + "HCAapSDKCom";
			System.arraycopy(strPathCom.getBytes(), 0, ptrByteArrayCom.byValue, 0, strPathCom.length());
			ptrByteArrayCom.write();
			hCEhomeCMS.NET_ECMS_SetSDKLocalCfg(5, ptrByteArrayCom.getPointer());

		}
		else if(BaseUtils.system.isLinux())
		{
			HCISUPCMS.BYTE_ARRAY ptrByteArrayCrypto = new HCISUPCMS.BYTE_ARRAY(256);
			String strPathCrypto = BaseConstants.isup.linuxPath + "libcrypto.so";
			System.arraycopy(strPathCrypto.getBytes(), 0, ptrByteArrayCrypto.byValue, 0, strPathCrypto.length());
			ptrByteArrayCrypto.write();
			hCEhomeCMS.NET_ECMS_SetSDKInitCfg(0, ptrByteArrayCrypto.getPointer());

			// 设置libssl.so所在路径
			HCISUPCMS.BYTE_ARRAY ptrByteArraySsl = new HCISUPCMS.BYTE_ARRAY(256);
			String strPathSsl = BaseConstants.isup.linuxPath + "libssl.so";
			System.arraycopy(strPathSsl.getBytes(), 0, ptrByteArraySsl.byValue, 0, strPathSsl.length());
			ptrByteArraySsl.write();
			hCEhomeCMS.NET_ECMS_SetSDKInitCfg(1, ptrByteArraySsl.getPointer());
			// 注册服务初始化
			hCEhomeCMS.NET_ECMS_Init();
			// 设置HCAapSDKCom组件库文件夹所在路径
			HCISUPCMS.BYTE_ARRAY ptrByteArrayCom = new HCISUPCMS.BYTE_ARRAY(256);
			String strPathCom = BaseConstants.isup.linuxPath + "HCAapSDKCom/";
			System.arraycopy(strPathCom.getBytes(), 0, ptrByteArrayCom.byValue, 0, strPathCom.length());
			ptrByteArrayCom.write();
			hCEhomeCMS.NET_ECMS_SetSDKLocalCfg(5, ptrByteArrayCom.getPointer());

		}
		// 启用SDK写日志
		hCEhomeCMS.NET_ECMS_SetLogToFile(3, System.getProperty("user.dir") + "/EHomeSDKLog", false);
	}

	public void startCmsListen(HikvisionISUPConfig hikvisionISUPConfigParam)
	{
		hikvisionISUPConfig = hikvisionISUPConfigParam;
		if(fRegisterCallBack == null)
		{
			fRegisterCallBack = new FRegisterCallBack();
		}
		// 内部地址
		System.arraycopy(hikvisionISUPConfig.getCmsInnerIp().getBytes(), 0, struCMSListenPara.struAddress.szIP, 0,
				hikvisionISUPConfig.getCmsInnerIp().length());
		struCMSListenPara.struAddress.wPort = hikvisionISUPConfig.getCmsInnerPort().shortValue();
		struCMSListenPara.fnCB = fRegisterCallBack;
		struCMSListenPara.write();
		// 启动监听，接收设备注册信息
		CmsHandle = hCEhomeCMS.NET_ECMS_StartListen(struCMSListenPara);
		if(CmsHandle < -1)
		{
			log.error("NET_ECMS_StartListen failed, error code:" + hCEhomeCMS.NET_ECMS_GetLastError());
			hCEhomeCMS.NET_ECMS_Fini();
			return;
		}
		String CmsListenInfo = new String(struCMSListenPara.struAddress.szIP).trim() + "_" + struCMSListenPara.struAddress.wPort;
		log.info("注册服务器:" + CmsListenInfo + ",NET_ECMS_StartListen succeed!");
	}

	// 注册回调函数
	public class FRegisterCallBack implements HCISUPCMS.DEVICE_REGISTER_CB
	{
		public boolean invoke(int lUserID, int dwDataType, Pointer pOutBuffer, int dwOutLen, Pointer pInBuffer, int dwInLen, Pointer pUser)
		{
			log.info("FRegisterCallBack, dwDataType:" + dwDataType + ", lUserID:" + lUserID);
			switch(dwDataType)
			{
				case 0: // ENUM_DEV_ON：下发相关的地址给注册的设备（外部地址）
					HCISUPCMS.NET_EHOME_DEV_REG_INFO_V12 strDevRegInfo = new HCISUPCMS.NET_EHOME_DEV_REG_INFO_V12();
					strDevRegInfo.write();
					Pointer pDevRegInfo = strDevRegInfo.getPointer();
					pDevRegInfo.write(0, pOutBuffer.getByteArray(0, strDevRegInfo.size()), 0, strDevRegInfo.size());
					strDevRegInfo.read();
					HCISUPCMS.NET_EHOME_SERVER_INFO_V50 strEhomeServerInfo = new HCISUPCMS.NET_EHOME_SERVER_INFO_V50();
					strEhomeServerInfo.read();
					// strEhomeServerInfo.dwSize = strEhomeServerInfo.size();
					byte[] byCmsIP = new byte[0];
					// 设置报警服务器地址、端口、类型（外部地址）
					byCmsIP = hikvisionISUPConfig.getAlarmOuterIp().getBytes();
					System.arraycopy(byCmsIP, 0, strEhomeServerInfo.struUDPAlarmSever.szIP, 0, byCmsIP.length);
					System.arraycopy(byCmsIP, 0, strEhomeServerInfo.struTCPAlarmSever.szIP, 0, byCmsIP.length);

					// 报警服务器类型：0- 只支持UDP协议上报，1- 支持UDP、TCP两种协议上报 2-MQTT（外部地址）
					strEhomeServerInfo.dwAlarmServerType = hikvisionISUPConfig.getAlarmType();
					strEhomeServerInfo.struTCPAlarmSever.wPort = hikvisionISUPConfig.getAlarmOuterTcpPort().shortValue();
					strEhomeServerInfo.struUDPAlarmSever.wPort = hikvisionISUPConfig.getAlarmOuterUdpPort().shortValue();
					
					strEhomeServerInfo.write();
					dwInLen = strEhomeServerInfo.size();
					pInBuffer.write(0, strEhomeServerInfo.getPointer().getByteArray(0, dwInLen), 0, dwInLen);

					log.info("Device online, DeviceID is:" + new String(strDevRegInfo.struRegInfo.byDeviceID).trim());
					BaseConstants.isup.lLoginID = lUserID;
					return true;
				case 3: // ENUM_DEV_AUTH
					strDevRegInfo = new HCISUPCMS.NET_EHOME_DEV_REG_INFO_V12();
					strDevRegInfo.write();
					pDevRegInfo = strDevRegInfo.getPointer();
					pDevRegInfo.write(0, pOutBuffer.getByteArray(0, strDevRegInfo.size()), 0, strDevRegInfo.size());
					strDevRegInfo.read();
					byte[] bs = new byte[0];
					String szEHomeKey = hikvisionISUPConfig.getSecretKey();
					bs = szEHomeKey.getBytes();
					pInBuffer.write(0, bs, 0, szEHomeKey.length());
					break;
				case 4: // HCISUPCMS.ENUM_DEV_SESSIONKEY：分配设备的连接会话
					strDevRegInfo = new HCISUPCMS.NET_EHOME_DEV_REG_INFO_V12();
					strDevRegInfo.write();
					pDevRegInfo = strDevRegInfo.getPointer();
					pDevRegInfo.write(0, pOutBuffer.getByteArray(0, strDevRegInfo.size()), 0, strDevRegInfo.size());
					strDevRegInfo.read();
					HCISUPCMS.NET_EHOME_DEV_SESSIONKEY struSessionKey = new HCISUPCMS.NET_EHOME_DEV_SESSIONKEY();
					System.arraycopy(strDevRegInfo.struRegInfo.byDeviceID, 0, struSessionKey.sDeviceID, 0,
							strDevRegInfo.struRegInfo.byDeviceID.length);
					System.arraycopy(strDevRegInfo.struRegInfo.bySessionKey, 0, struSessionKey.sSessionKey, 0,
							strDevRegInfo.struRegInfo.bySessionKey.length);
					struSessionKey.write();
					Pointer pSessionKey = struSessionKey.getPointer();
					hCEhomeCMS.NET_ECMS_SetDeviceSessionKey(pSessionKey);
					AlarmCmd.hcEHomeAlarm.NET_EALARM_SetDeviceSessionKey(pSessionKey);
					break;
				case 5: // HCISUPCMS.ENUM_DEV_DAS_REQ：下发CMS外部地址
					// 外部地址
					String dasInfo = "{\n" + 
							" \"Type\":\"DAS\",\n" + 
							" \"DasInfo\":{\n" + 
							" \"Address\":\""+ hikvisionISUPConfig.getCmsOuterIp() + "\",\n" + 
							" \"Domain\":\"\",\n" + "        \"ServerID\":\"\",\n"+ 
							" \"Port\":" + hikvisionISUPConfig.getCmsOuterPort() + ",\n" + 
							" \"UdpPort\":\n" + 
							" }\n" + "}";
					byte[] bs1 = dasInfo.getBytes();
					pInBuffer.write(0, bs1, 0, dasInfo.length());
					break;
				default:
					log.info("FRegisterCallBack default type:" + dwDataType);
					break;
			}
			return true;
		}
	}

}
