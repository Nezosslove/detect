package com.gdctjt.backstage.core.hikvision.netsdk;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.gdctjt.backstage.core.hikvision.constans.BaseConstants;
import com.gdctjt.backstage.core.netsdkcommon.FileData;
import com.gdctjt.backstage.core.netsdkcommon.INetSDKService;
import com.gdctjt.backstage.core.util.BaseUtils;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import com.sun.jna.Native;
import com.sun.jna.NativeLong;
import com.sun.jna.Pointer;
import com.sun.jna.ptr.IntByReference;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 海康NetSDK
 * @author leiyunhong
 * @date 2023-06-27 14:23:45
 */
@Data
@Slf4j
public class HCNetSDKClient implements INetSDKService
{
    /**
     * ip
     */
    private final String ip;
    /**
     * 端口
     */
    private final int port;
    /**
     * 用户名
     */
    private final String user;
    /**
     * 密码
     */
    private final String password;
    /**
     * 通道号
     */
    private final int channel;
    /**
     * 客户端实例
     */
    public HCNetSDK client = null;
    /**
     * 用户登录句柄
     */
    public int lUserID = -1;
    /**
     * 预览开始通道号
     */
    public int lDChannel;
    IntByReference intByReference = new IntByReference(-1);
    HCNetSDK.NET_DVR_USER_LOGIN_INFO loginInfo = null;
    HCNetSDK.NET_DVR_DEVICEINFO_V40 deviceInfo = null;

    public static FExceptionCallBack_Imp fExceptionCallBack;

    static class FExceptionCallBack_Imp implements HCNetSDK.FExceptionCallBack
    {
        public void invoke(int dwType, int lUserID, int lHandle, Pointer pUser)
        {
            log.error("异常事件类型:" + dwType);
        }
    }

    public HCNetSDKClient(String ip, int port, String user, String password, int channel)
    {
        this.ip = ip;
        this.port = port;
        this.user = user;
        this.password = password;
        this.channel = channel;
    }


    @Override
    public String init()
    {
        if (Util.blank.isBlank(lUserID) || lUserID == -1)
        {
            String sdkInstance = this.createSDKInstance();
            if (BaseUtils.blank.isNotBlank(sdkInstance))
            {
                return sdkInstance;
            }
            // SDK初始化，一个程序只需要调用一次
            boolean initSuc = client.NET_DVR_Init();
            if (!initSuc)
            {
                return "SDK初始化失败";
            }
            // 设置异常消息回调
            Pointer pUser = null;
            if (fExceptionCallBack == null)
            {
                fExceptionCallBack = new FExceptionCallBack_Imp();
            }
            if (!client.NET_DVR_SetExceptionCallBack_V30(0, 0, fExceptionCallBack, pUser))
            {
                return lastError();
            }
            // 设置连接时间与重连时间
            client.NET_DVR_SetConnectTime(2000, 1);
            client.NET_DVR_SetReconnect(10000, true);
            synchronized (this)
            {
                String login = this.login(ip, port, user, password);
                if (BaseUtils.blank.isNotBlank(login))
                {
                    return login;
                }
            }
        }
        return null;
    }

    private String checkInit()
    {
        String init = init();
        if (Util.blank.isNotBlank(init))
        {
            return init;
        }
        return null;
    }

    @Override
    public void destroy()
    {
        // 退出登录
        client.NET_DVR_Logout(lUserID);
        // SDK反初始化，释放资源，只需要退出时调用一次
        client.NET_DVR_Cleanup();
    }


    /**
     * 根据不同操作系统选择不同的库文件和库路径
     *
     * @return
     */
    public String createSDKInstance()
    {
        if (client == null)
        {
            synchronized (HCNetSDK.class)
            {
                String strDllPath = "";
                try
                {
                    if (BaseUtils.system.isWindows())
                    {
                        // win系统加载库路径
                        strDllPath = BaseConstants.isup.win64NetSDKPath + "HCNetSDK.dll";
                        client = Native.load(strDllPath, HCNetSDK.class);
                    }
                    else if (BaseUtils.system.isLinux())
                    {
                        // Linux系统加载库路径
                        strDllPath = BaseConstants.isup.linuxNetSDKPath + "libhcnetsdk.so";
                        client = Native.load(strDllPath, HCNetSDK.class);
                        // linux系统建议调用以下接口加载组件库
                        HCNetSDK.BYTE_ARRAY ptrByteArray1 = new HCNetSDK.BYTE_ARRAY(256);
                        HCNetSDK.BYTE_ARRAY ptrByteArray2 = new HCNetSDK.BYTE_ARRAY(256);
                        // 这里是库的绝对路径，请根据实际情况修改，注意改路径必须有访问权限
                        String strPath1 = BaseConstants.isup.linuxNetSDKPath + "libcrypto.so.1.1";
                        String strPath2 = BaseConstants.isup.linuxNetSDKPath + "libssl.so.1.1";
                        System.arraycopy(strPath1.getBytes(), 0, ptrByteArray1.byValue, 0, strPath1.length());
                        ptrByteArray1.write();
                        client.NET_DVR_SetSDKInitCfg(3, ptrByteArray1.getPointer());

                        System.arraycopy(strPath2.getBytes(), 0, ptrByteArray2.byValue, 0, strPath2.length());
                        ptrByteArray2.write();
                        client.NET_DVR_SetSDKInitCfg(4, ptrByteArray2.getPointer());

                        String strPathCom = BaseConstants.isup.linuxNetSDKPath;
                        HCNetSDK.NET_DVR_LOCAL_SDK_PATH struComPath = new HCNetSDK.NET_DVR_LOCAL_SDK_PATH();
                        System.arraycopy(strPathCom.getBytes(), 0, struComPath.sPath, 0, strPathCom.length());
                        struComPath.write();
                        client.NET_DVR_SetSDKInitCfg(2, struComPath.getPointer());
                    }
                }
                catch (Exception ex)
                {
                    return "loadLibrary: " + strDllPath + " Error: " + ex.getMessage();
                }
            }
        }
        return null;
    }

    /**
     * 设备登录V40 与V30功能一致
     * @param ip   设备IP
     * @param port SDK端口，默认设备的8000端口
     * @param user 设备用户名
     * @param psw  设备密码
     */
    public String login(String ip, int port, String user, String psw)
    {
        // 设备登录信息
        loginInfo = new HCNetSDK.NET_DVR_USER_LOGIN_INFO();

        String m_sDeviceIP = ip;// 设备ip地址
        loginInfo.sDeviceAddress = new byte[HCNetSDK.NET_DVR_DEV_ADDRESS_MAX_LEN];
        System.arraycopy(m_sDeviceIP.getBytes(), 0, loginInfo.sDeviceAddress, 0, m_sDeviceIP.length());

        String m_sUsername = user;// 设备用户名
        loginInfo.sUserName = new byte[HCNetSDK.NET_DVR_LOGIN_USERNAME_MAX_LEN];
        System.arraycopy(m_sUsername.getBytes(), 0, loginInfo.sUserName, 0, m_sUsername.length());

        String m_sPassword = psw;// 设备密码
        loginInfo.sPassword = new byte[HCNetSDK.NET_DVR_LOGIN_PASSWD_MAX_LEN];
        System.arraycopy(m_sPassword.getBytes(), 0, loginInfo.sPassword, 0, m_sPassword.length());

        loginInfo.wPort = (short) port;
        loginInfo.bUseAsynLogin = false; // 是否异步登录：0- 否，1- 是
        loginInfo.byLoginMode = 0;  // 0- SDK私有协议，1- ISAPI协议
        loginInfo.write();

        // 设备信息
        deviceInfo = new HCNetSDK.NET_DVR_DEVICEINFO_V40();
        lUserID = client.NET_DVR_Login_V40(loginInfo, deviceInfo);
        if (lUserID == -1)
        {
            return "登录失败，" + this.lastError();
        }
        else
        {
            log.info(ip + ":设备登录成功！");
            // 相机一般只有一个通道号，热成像相机有2个通道号，通道号为1或1,2
            // byStartDChan为IP通道起始通道号, 预览回放NVR的IP通道时需要根据起始通道号进行取值
            if ((int) deviceInfo.struDeviceV30.byStartDChan == 1 || (int) deviceInfo.struDeviceV30.byStartDChan == 33)
            {
                // byStartDChan为IP通道起始通道号, 预览回放NVR的IP通道时需要根据起始通道号进行取值,NVR起始通道号一般是33或者1开始
                lDChannel = deviceInfo.struDeviceV30.byStartDChan;
                log.info("预览起始通道号：" + lDChannel);
            }
        }
        return null;
    }

    @Override
    public RestResult<?> getDVRConfig()
    {
        String init = checkInit();
        if (Util.blank.isNotBlank(init))
        {
            return RestResult.failure(init);
        }
        return RestResult.ok(this.deviceInfo);
    }

    @Override
    public RestResult<List<Integer>> getChannelStatus()
    {
        String init = checkInit();
        if (Util.blank.isNotBlank(init))
        {
            return RestResult.failure(init);
        }
        List<Integer> devices = new ArrayList<>();
        IntByReference ibrBytesReturned = new IntByReference(0);// 获取IP接入配置参数
        // ip参数
        HCNetSDK.NET_DVR_IPPARACFG_V40 m_strIpparaCfg = new HCNetSDK.NET_DVR_IPPARACFG_V40();
        m_strIpparaCfg.write();
        // lpIpParaConfig 接收数据的缓冲指针
        Pointer lpIpParaConfig = m_strIpparaCfg.getPointer();
        boolean bRet = client.NET_DVR_GetDVRConfig(lUserID, HCNetSDK.NET_DVR_GET_IPPARACFG_V40, 0, lpIpParaConfig,
                m_strIpparaCfg.size(), ibrBytesReturned);
        if (!bRet)
        {
            return RestResult.failure(lastError());
        }
        m_strIpparaCfg.read();

        System.out.println("起始数字通道号：" + m_strIpparaCfg.dwStartDChan);
        for (int iChannum = 0; iChannum < m_strIpparaCfg.dwDChanNum; iChannum++)
        {
            int channum = iChannum + m_strIpparaCfg.dwStartDChan;
            HCNetSDK.NET_DVR_PICCFG_V40 strPicCfg = new HCNetSDK.NET_DVR_PICCFG_V40();
            strPicCfg.dwSize = strPicCfg.size();
            strPicCfg.write();
            Pointer pStrPicCfg = strPicCfg.getPointer();
            NativeLong lChannel = new NativeLong(channum);
            IntByReference pInt = new IntByReference(0);
            boolean b_GetPicCfg = client.NET_DVR_GetDVRConfig(lUserID, HCNetSDK.NET_DVR_GET_PICCFG_V40, lChannel.intValue(),
                    pStrPicCfg, strPicCfg.size(), pInt);
            if (!b_GetPicCfg)
            {
                log.error("获取图像参数失败，错误码：" + lastError());
            }
            strPicCfg.read();
            m_strIpparaCfg.struStreamMode[iChannum].read();
            if (m_strIpparaCfg.struStreamMode[iChannum].byGetStreamType == 0)
            {
                m_strIpparaCfg.struStreamMode[iChannum].uGetStream.setType(HCNetSDK.NET_DVR_IPCHANINFO.class);
                m_strIpparaCfg.struStreamMode[iChannum].uGetStream.struChanInfo.read();
                log.info("--------------第" + (iChannum + 1) + "个通道------------------");
                log.info("channel:" + (iChannum + 1));
                if (channel > 0)
                {
                    log.info("ip： " + new String(m_strIpparaCfg.struIPDevInfo[channel - 1].struIP.sIpV4).trim());
                }
                log.info("name： " + StrUtil.str(strPicCfg.sChanName, "GBK").trim());
                // 摄像头是否在线
                if (m_strIpparaCfg.struStreamMode[iChannum].uGetStream.struChanInfo.byEnable == 1)
                {
                    log.info("IP通道" + (iChannum + 1) + "在线");
                    devices.add(iChannum + 1);

                }
                else
                {
                    log.info("IP通道" + (iChannum + 1) + "不在线");
                }
            }
        }
        return RestResult.ok(devices);
    }

    @Override
    public RestResult<?> getPic(String filePath)
    {
        String init = checkInit();
        if (Util.blank.isNotBlank(init))
        {
            return RestResult.failure(init);
        }
        HCNetSDK.NET_DVR_JPEGPARA lpJpegPara = new HCNetSDK.NET_DVR_JPEGPARA();
        lpJpegPara.read();
        lpJpegPara.wPicSize = 2;
        lpJpegPara.wPicQuality = 0;
        lpJpegPara.write();
        boolean b_GetPic = client.NET_DVR_CaptureJPEGPicture(lUserID, getChannel(), lpJpegPara, filePath.getBytes(StandardCharsets.UTF_8));
        return b_GetPic ? RestResult.ok() : RestResult.failure(lastError());
    }

    @Override
    public RestResult<?> getMonthVideoRecord(int year, int month)
    {
        String init = checkInit();
        if (Util.blank.isNotBlank(init))
        {
            return RestResult.failure(init);
        }
        HCNetSDK.NET_DVR_MRD_SEARCH_PARAM struMrdSeaParam = new HCNetSDK.NET_DVR_MRD_SEARCH_PARAM();
        struMrdSeaParam.read();
        struMrdSeaParam.dwSize = struMrdSeaParam.size();
        struMrdSeaParam.wYear = (short) year;
        struMrdSeaParam.byMonth = (byte) month;
        // 通道号说明：一般IPC/IPD通道号为1，32路以及以下路数的NVR的IP通道通道号从33开始，64路及以上路数的NVR的IP通道通道号从1开始。
        struMrdSeaParam.struStreamInfo.dwChannel = getChannel();
        struMrdSeaParam.write();
        HCNetSDK.NET_DVR_MRD_SEARCH_RESULT struMrdSeaResu = new HCNetSDK.NET_DVR_MRD_SEARCH_RESULT();
        struMrdSeaResu.read();
        struMrdSeaResu.dwSize = struMrdSeaResu.size();
        struMrdSeaResu.write();
        boolean b_GetResult = client.NET_DVR_GetDeviceConfig(lUserID, HCNetSDK.NET_DVR_GET_MONTHLY_RECORD_DISTRIBUTION, 0, struMrdSeaParam.getPointer(),
                struMrdSeaParam.size(), intByReference.getPointer(), struMrdSeaResu.getPointer(), struMrdSeaResu.size());
        if (!b_GetResult)
        {
            return RestResult.failure(lastError());
        }
        struMrdSeaResu.read();
        for (int i = 0; i < struMrdSeaResu.byRecordDistribution.length; i++)
        {
            int day = i + 1;
            System.out.println(day + "号是否录像文件" + struMrdSeaResu.byRecordDistribution[i]);
        }
        return RestResult.ok();
    }

    @Override
    public RestResult<?> getVideoRecordTime()
    {
        String init = checkInit();
        if (Util.blank.isNotBlank(init))
        {
            return RestResult.failure(init);
        }
        HCNetSDK.NET_DVR_RECORD_TIME_SPAN_INQUIRY struRecInq = new HCNetSDK.NET_DVR_RECORD_TIME_SPAN_INQUIRY();
        struRecInq.read();
        struRecInq.dwSize = struRecInq.size();
        struRecInq.byType = 0;
        struRecInq.write();
        HCNetSDK.NET_DVR_RECORD_TIME_SPAN struRecSpan = new HCNetSDK.NET_DVR_RECORD_TIME_SPAN();
        // 通道号说明：一般IPC/IPD通道号为1，32路以及以下路数的NVR的IP通道通道号从33开始，64路及以上路数的NVR的IP通道通道号从1开始。
        if (!client.NET_DVR_InquiryRecordTimeSpan(lUserID, getChannel(), struRecInq, struRecSpan))
        {
            return RestResult.failure(lastError());
        }
        else
        {
            // 录像起止时间查询成功
            struRecSpan.read();
            System.out.println("开启时间：" + "年：" + struRecSpan.strBeginTime.dwYear + "\n");
            System.out.println("开启时间：" + "月：" + struRecSpan.strBeginTime.dwMonth + "\n");
            System.out.println("开启时间：" + "日：" + struRecSpan.strBeginTime.dwDay + "\n");
            System.out.println("开启时间：" + "时：" + struRecSpan.strBeginTime.dwHour + "\n");
            System.out.println("开启时间：" + "分：" + struRecSpan.strBeginTime.dwMinute + "\n");
            System.out.println("停止时间：" + "年：" + struRecSpan.strEndTime.dwYear + "\n");
            System.out.println("停止时间：" + "月：" + struRecSpan.strEndTime.dwMonth + "\n");
            System.out.println("停止时间：" + "日：" + struRecSpan.strEndTime.dwDay + "\n");
            System.out.println("停止时间：" + "时：" + struRecSpan.strEndTime.dwHour + "\n");
            System.out.println("停止时间：" + "分：" + struRecSpan.strEndTime.dwMinute + "\n");
        }
        return RestResult.ok();
    }

    @Override
    public RestResult<?> getVideoRecordFileList(Date startDate, Date endDate)
    {
        String init = checkInit();
        if (Util.blank.isNotBlank(init))
        {
            return RestResult.failure(init);
        }
        // 通道信息
        HCNetSDK.NET_DVR_STREAM_INFO struStreamID = new HCNetSDK.NET_DVR_STREAM_INFO();
        struStreamID.read();
        // 设置结构体大小
        struStreamID.dwSize = struStreamID.size();
        // 设置通道
        struStreamID.dwChannel = getChannel();
        struStreamID.write();
        // 开始时间
        HCNetSDK.NET_DVR_TIME_SEARCH_COND struStartTime = new HCNetSDK.NET_DVR_TIME_SEARCH_COND();
        struStartTime.read();
        struStartTime.wYear = (short) DateUtil.year(startDate);
        struStartTime.byMonth = (byte) (DateUtil.month(startDate) + 1);
        struStartTime.byDay = (byte) DateUtil.dayOfMonth(startDate);
        struStartTime.byHour = (byte) DateUtil.hour(startDate, true);
        struStartTime.byMinute = (byte) DateUtil.minute(startDate);
        struStartTime.bySecond = (byte) DateUtil.second(startDate);
        // 0-时差无效，设备本地时间，即设备OSD时间  1-时差有效
        struStartTime.byLocalOrUTC = 0;
        struStartTime.write();
        // 结束时间
        HCNetSDK.NET_DVR_TIME_SEARCH_COND struStopTime = new HCNetSDK.NET_DVR_TIME_SEARCH_COND();
        struStopTime.read();
        struStopTime.wYear = (short) DateUtil.year(endDate);
        struStopTime.byMonth = (byte) (DateUtil.month(endDate) + 1);
        struStopTime.byDay = (byte) DateUtil.dayOfMonth(endDate);
        struStopTime.byHour = (byte) DateUtil.hour(endDate, true);
        struStopTime.byMinute = (byte) DateUtil.minute(endDate);
        struStopTime.bySecond = (byte) DateUtil.second(endDate);
        // 0-时差无效，设备本地时间，即设备OSD时间  1-时差有效
        struStopTime.byLocalOrUTC = 0;
        struStopTime.write();
        HCNetSDK.NET_DVR_FILECOND_V50 filecondV50 = new HCNetSDK.NET_DVR_FILECOND_V50();
        filecondV50.read();
        filecondV50.struStreamID = struStreamID;
        filecondV50.struStartTime = struStartTime;
        filecondV50.struStopTime = struStopTime;
        // 0-查询普通卷，1-查询存档卷 2-查询N+1录像文件
        filecondV50.byFindType = 0;
        // 是否抽帧 0-不抽帧 1-抽帧
        filecondV50.byDrawFrame = 0;
        // 0-普通查询，1-快速（日历）查询
        filecondV50.byQuickSearch = 0;
        // 0-主码流，1-子码流，2-3码流，0xff-全部
        filecondV50.byStreamType = 0;
        // 是否锁定 0-正常文件,1-锁定文件, 0xff表示所有文件
        filecondV50.byIsLocked = 0;
        // 是否需要查询卡，0-不需要 1-需要
        filecondV50.byNeedCard = 0;
        // 音频文件 0-视频文件 1-音频文件
        filecondV50.byOnlyAudioFile = 0;
        filecondV50.write();
        // 查找设备录像文件
        int findFlag = client.NET_DVR_FindFile_V50(lUserID, filecondV50);
        if (findFlag <= -1)
        {
            return RestResult.failure(lastError());
        }
        List<FileData> fileDataList = new ArrayList<>();
        while (true)
        {
            HCNetSDK.NET_DVR_FINDDATA_V50 struFindData = new HCNetSDK.NET_DVR_FINDDATA_V50();
            // 逐个获取查找到的文件信息
            long findNextFileV50 = client.NET_DVR_FindNextFile_V50(findFlag, struFindData);
            if (findNextFileV50 <= -1)
            {
                return RestResult.failure(lastError());
            }
            else if (findNextFileV50 == 1000)  // 获取文件信息成功
            {
                struFindData.read();
                String fileName = new String(struFindData.sFileName, StandardCharsets.UTF_8).trim();
                // log.info("文件名称：" + fileName);
                // log.info("文件大小:" + struFindData.dwFileSize);
                // log.info("文件开始时间:" + struFindData.struStartTime.toDate());
                // log.info("文件结束时间:" + struFindData.struStopTime.toDate());
                FileData fileData = new FileData();
                fileData.setFilename(fileName);
                fileData.setStartDate(struFindData.struStartTime.toDate());
                fileData.setStopDate(struFindData.struStopTime.toDate());
                fileDataList.add(fileData);
            }
            else if (findNextFileV50 == 1001) // 未查找到文件
            {
                // log.info("未查找到文件");
                break;
            }
            else if (findNextFileV50 == 1002) // 正在查找请等待
            {
                // log.info("正在查找，请等待");
            }
            else if (findNextFileV50 == 1003) // 没有更多的文件，查找结束
            {
                // log.info("没有更多的文件，查找结束");
                break;
            }
            else if (findNextFileV50 == 1004) // 查找文件时异常
            {

                // log.info("没有更多的文件，查找结束");
                break;
            }
            else if (findNextFileV50 == 1005) // 查找文件超时
            {

                // log.info("没有更多的文件，查找结束");
                break;
            }
        }
        // 关闭文件查找，释放资源
        boolean closeFlag = client.NET_DVR_FindClose_V30(findFlag);
        if (!closeFlag)
        {
            return RestResult.failure(lastError());
        }
        return RestResult.ok(fileDataList);
    }

    @Override
    public RestResult<?> getVideoRecordFile(Date startDate, Date endDate, String filePath)
    {
        String init = checkInit();
        if (Util.blank.isNotBlank(init))
        {
            return RestResult.failure(init);
        }
        HCNetSDK.NET_DVR_PLAYCOND pDownloadCond = new HCNetSDK.NET_DVR_PLAYCOND();
        // 通道号
        pDownloadCond.dwChannel = getChannel();
        // 开始时间
        HCNetSDK.NET_DVR_TIME struStartTime = new HCNetSDK.NET_DVR_TIME();
        struStartTime.read();
        struStartTime.dwYear = (short) DateUtil.year(startDate);
        struStartTime.dwMonth = (byte) (DateUtil.month(startDate) + 1);
        struStartTime.dwDay = (byte) DateUtil.dayOfMonth(startDate);
        struStartTime.dwHour = (byte) DateUtil.hour(startDate, true);
        struStartTime.dwMinute = (byte) DateUtil.minute(startDate);
        struStartTime.dwSecond = (byte) DateUtil.second(startDate);
        struStartTime.write();
        pDownloadCond.struStartTime = struStartTime;
        // 结束时间
        HCNetSDK.NET_DVR_TIME struStopTime = new HCNetSDK.NET_DVR_TIME();
        struStopTime.read();
        struStopTime.dwYear = (short) DateUtil.year(startDate);
        struStopTime.dwMonth = (byte) (DateUtil.month(startDate) + 1);
        struStopTime.dwDay = (byte) DateUtil.dayOfMonth(startDate);
        struStopTime.dwHour = (byte) DateUtil.hour(startDate, true);
        struStopTime.dwMinute = (byte) DateUtil.minute(startDate);
        struStopTime.dwSecond = (byte) DateUtil.second(startDate);
        struStopTime.write();
        pDownloadCond.struStopTime = struStopTime;
        //0:不抽帧，1：抽帧
        pDownloadCond.byDrawFrame = 0;
        //码流类型，0-主码流 1-子码流 2-码流三
        pDownloadCond.byStreamType = 0;
        pDownloadCond.write();
        int lFileHandle = client.NET_DVR_GetFileByTime_V40(lUserID, filePath, pDownloadCond);
        if (lFileHandle <= -1)
        {
            return RestResult.failure(lastError());
        }
        // 获取下载进度
        int downloadFlag = client.NET_DVR_GetDownloadPos(lFileHandle);
        // 1 表示失败，0～100 表示下载的进度，100 表示下载结束。正常范围 0-100，返回 200 表明出现网络异常。
        if (downloadFlag == 1)
        {
            return RestResult.failure(lastError());
        }
        return RestResult.ok();
    }

    @Override
    public RestResult<?> control(int command, int stop, int speed)
    {
        String init = checkInit();
        if (Util.blank.isNotBlank(init))
        {
            return RestResult.failure(init);
        }
        boolean result = client.NET_DVR_PTZControlWithSpeed_Other(lUserID, getChannel(), command, stop, speed);
        return result ? RestResult.ok() : RestResult.failure(lastError());
    }

    @Override
    public RestResult<?> controlStart(int command, int speed)
    {
        return control(command, 0, speed);
    }

    @Override
    public RestResult<?> controlStop(int command, int speed)
    {
        return control(command, 1, speed);
    }

    @Override
    public RestResult<?> preset(int presetCommand, int presetIndex)
    {
        String init = checkInit();
        if (Util.blank.isNotBlank(init))
        {
            return RestResult.failure(init);
        }
        boolean result = client.NET_DVR_PTZPreset_Other(lUserID, getChannel(), presetCommand, presetIndex);
        return result ? RestResult.ok() : RestResult.failure(lastError());
    }

    @Override
    public RestResult<?> presetSet(int presetIndex)
    {
        return preset(HCNetSDK.SET_PRESET, presetIndex);
    }

    @Override
    public RestResult<?> presetClean(int presetIndex)
    {
        return preset(HCNetSDK.CLE_PRESET, presetIndex);
    }

    @Override
    public RestResult<?> presetGoto(int presetIndex)
    {
        return preset(HCNetSDK.GOTO_PRESET, presetIndex);
    }

    @Override
    public RestResult<?> cruise(int cruiseCommand, int cruiseRoute, int cruisePoint, int speed)
    {
        String init = checkInit();
        if (Util.blank.isNotBlank(init))
        {
            return RestResult.failure(init);
        }
        boolean result = client.NET_DVR_PTZCruise_Other(lUserID, getChannel(), cruiseCommand, (byte) cruiseRoute, (byte) cruisePoint, (byte) speed);
        return result ? RestResult.ok() : RestResult.failure(lastError());
    }

    @Override
    public RestResult<?> cruiseRun(int cruiseRoute)
    {
        return cruise(HCNetSDK.RUN_SEQ, cruiseRoute, 0, 0);
    }

    @Override
    public RestResult<?> cruiseStop(int cruiseRoute)
    {
        return cruise(HCNetSDK.STOP_SEQ, cruiseRoute, 0, 0);
    }

    @Override
    public RestResult<?> cruiseFillPreset(int cruiseRoute, int cruisePoint)
    {
        return cruise(HCNetSDK.FILL_PRE_SEQ, cruiseRoute, cruisePoint, 0);
    }

    @Override
    public RestResult<?> track(int trackCommand)
    {
        String init = checkInit();
        if (Util.blank.isNotBlank(init))
        {
            return RestResult.failure(init);
        }
        boolean result = client.NET_DVR_PTZTrack_Other(lUserID, getChannel(), trackCommand);
        return result ? RestResult.ok() : RestResult.failure(lastError());
    }

    @Override
    public RestResult<?> trackStartRecord()
    {
        return track(HCNetSDK.STA_MEM_CRUISE);
    }

    @Override
    public RestResult<?> trackStopRecord()
    {
        return track(HCNetSDK.STO_MEM_CRUISE);
    }

    @Override
    public RestResult<?> trackRun()
    {
        return track(HCNetSDK.STA_MEM_CRUISE);
    }

    @Override
    public RestResult<?> trackStop()
    {
        return track(HCNetSDK.STO_MEM_CRUISE);
    }

    @Override
    public RestResult<?> zoom(int xTop, int yTop, int xBottom, int yBottom)
    {
        String init = checkInit();
        if (Util.blank.isNotBlank(init))
        {
            return RestResult.failure(init);
        }
        HCNetSDK.NET_DVR_POINT_FRAME point = new HCNetSDK.NET_DVR_POINT_FRAME();
        point.xTop = xTop;
        point.yTop = yTop;
        point.xBottom = xBottom;
        point.yBottom = yBottom;
        point.write();
        boolean result = client.NET_DVR_PTZSelZoomIn_EX(lUserID, getChannel(), point);
        return result ? RestResult.ok() : RestResult.failure(lastError());
    }

    private String lastError()
    {
        int code = client.NET_DVR_GetLastError();
        String msg = client.NET_DVR_GetErrorMsg(intByReference);
        return code + "：" + msg;
    }

    /**
     * 通道号说明：一般IPC/IPD通道号为1，32路以及以下路数的NVR的IP通道通道号从33开始，64路及以上路数的NVR的IP通道通道号从1开始
     * @author leiyunhong
     * @date 2023-06-29 09:28:18
     * @param
     */
    private int getChannel()
    {
        return lDChannel + channel - 1;
    }

    public static void main(String[] args)
    {
        INetSDKService hcNetSDKClient = new HCNetSDKClient("121.8.234.93", 32971, "admin", "gzca123456", 15);
        hcNetSDKClient.init();
        // 抓图
        SimpleDateFormat sf = new SimpleDateFormat("yyyyMMddHHmmss");
        String newName = sf.format(new Date());
        String parentPath = Util.fileUtil.getFilePath() + File.separator + "pic" + File.separator;
        // FileUtil.mkdir(parentPath);
        // log.info(JSONObject.toJSONString(hcNetSDKClient.getPic(parentPath + newName + ".jpeg")));
        // 通道状态查询
        // RestResult<List<Integer>> channelStatus = hcNetSDKClient.getChannelStatus();
        // log.info(JSONObject.toJSONString(channelStatus.getData()));
        // 月份录像查询
        // System.out.println(hcNetSDKClient.getMonthVideoRecord(2023, 6));
        // 录像起止时间查询
        // hcNetSDKClient.getVideoRecordTime();
        // 根据文件类型、时间查找设备录像文件
        RestResult<?> videoRecordFile = hcNetSDKClient.getVideoRecordFileList(DateUtil.parseDateTime("2023-06-29 07:00:00"), DateUtil.parseDateTime("2023-06-29 09:00:00"));
        log.info(JSONObject.toJSONString(videoRecordFile.getData()));
        hcNetSDKClient.destroy();
    }

}
