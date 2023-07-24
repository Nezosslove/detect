package com.gdctjt.backstage.core.dahuatech.netsdk;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.thread.ThreadUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.gdctjt.backstage.core.dahuatech.netsdk.common.ErrorCode;
import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;
import com.gdctjt.backstage.core.hikvision.constans.BaseConstants;
import com.gdctjt.backstage.core.hikvision.netsdk.HCNetSDK;
import com.gdctjt.backstage.core.netsdkcommon.FileData;
import com.gdctjt.backstage.core.netsdkcommon.INetSDKService;
import com.gdctjt.backstage.core.util.BaseUtils;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import com.sun.jna.Memory;
import com.sun.jna.Native;
import com.sun.jna.Pointer;
import com.sun.jna.Structure;
import com.sun.jna.ptr.IntByReference;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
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
public class DHNetSDKClient implements INetSDKService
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
    public DHNetSDK client = null;
    public DHNetSDK config = null;
    /**
     * 用户登录句柄
     */
    public DHNetSDK.LLong lLoginID = new DHNetSDK.LLong(0);
    /**
     * 文件保存位置
     */
    public String strFileName;
    IntByReference intByReference = new IntByReference(-1);
    DHNetSDK.NET_DEVICEINFO_Ex deviceInfo = new DHNetSDK.NET_DEVICEINFO_Ex();

    // 重连回调
    public static DHNetSDK.fHaveReConnect haveReConnect = new fHaveReConnect_Imp();

    static class fHaveReConnect_Imp implements DHNetSDK.fHaveReConnect
    {
        @Override
        public void invoke(DHNetSDK.LLong lLoginID, String pchDVRIP, int nDVRPort, Pointer dwUser)
        {
            System.out.printf("ReConnect Device[%s] Port[%d]\n", pchDVRIP, nDVRPort);
        }
    }

    // 离线回调
    public static DHNetSDK.fDisConnect disConnect = new fDisConnect_Imp();

    static class fDisConnect_Imp implements DHNetSDK.fDisConnect
    {
        @Override
        public void invoke(DHNetSDK.LLong lLoginID, String pchDVRIP, int nDVRPort, Pointer dwUser)
        {
            System.out.printf("Device[%s] Port[%d] DisConnect!\n", pchDVRIP, nDVRPort);
        }
    }

    // 抓图回调
    public DHNetSDK.fSnapRev  m_CaptureReceiveCB = new fCaptureReceiveCB();

    class fCaptureReceiveCB implements DHNetSDK.fSnapRev
    {
        BufferedImage bufferedImage = null;
        @Override
        public void invoke(DHNetSDK.LLong lLoginID, Pointer pBuf, int RevLen, int EncodeType, int CmdSerial, Pointer dwUser)
        {
            if(pBuf != null && RevLen > 0)
            {
                byte[] buf = pBuf.getByteArray(0, RevLen);
                ByteArrayInputStream byteArrInput = new ByteArrayInputStream(buf);
                try
                {
                    bufferedImage = ImageIO.read(byteArrInput);
                    if (bufferedImage == null)
                    {
                        return;
                    }
                    ImageIO.write(bufferedImage, "jpeg", new File(strFileName));
                }
                catch (IOException e)
                {
                    e.printStackTrace();
                }
            }
        }
    }

    public DHNetSDKClient(String ip, int port, String user, String password, int channel)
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
        if (lLoginID.longValue() == 0)
        {
            String sdkInstance = this.createSDKInstance();
            if (BaseUtils.blank.isNotBlank(sdkInstance))
            {
                return sdkInstance;
            }
            // SDK初始化，一个程序只需要调用一次
            boolean initSuc = client.CLIENT_Init(disConnect, null);
            if (!initSuc)
            {
                return "SDK初始化失败";
            }
            // 设置断线重连回调接口，设置过断线重连成功回调函数后，当设备出现断线情况，SDK内部会自动进行重连操作
            // 此操作为可选操作，但建议用户进行设置
            client.CLIENT_SetAutoReconnect(haveReConnect, null);

            // 设置登录超时时间和尝试次数，可选
            int waitTime = 5000; // 登录请求响应超时时间设置为5S
            int tryTimes = 1;    // 登录时尝试建立链接1次
            client.CLIENT_SetConnectTime(waitTime, tryTimes);

            // 设置更多网络参数，NET_PARAM的nWaittime，nConnectTryNum成员与CLIENT_SetConnectTime
            // 接口设置的登录设备超时时间和尝试次数意义相同,可选
            DHNetSDK.NET_PARAM netParam = new DHNetSDK.NET_PARAM();
            netParam.nConnectTime = 10000;      // 登录时尝试建立链接的超时时间
            netParam.nGetConnInfoTime = 3000;   // 设置子连接的超时时间
            netParam.nGetDevInfoTime = 3000;// 获取设备信息超时时间，为0默认1000ms
            client.CLIENT_SetNetworkParam(netParam);
            // 修改默认内存大小
            DHNetSDK.NET_PARAM stuNetParam = new DHNetSDK.NET_PARAM();
            // nPicBufSize 默认为 2M
            stuNetParam.nPicBufSize = 4000 * 1024 * 1024;
            client.CLIENT_SetNetworkParam(stuNetParam);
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
        client.CLIENT_LogClose();
        // SDK反初始化，释放资源，只需要退出时调用一次
        client.CLIENT_Cleanup();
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
            synchronized (DHNetSDK.class)
            {
                String strDllPath = "";
                try
                {
                    if (BaseUtils.system.isWindows())
                    {
                        // win系统加载库路径
                        strDllPath = BaseConstants.isup.win64DHNetSDKPath + "dhnetsdk.dll";
                        client = Native.load(strDllPath, DHNetSDK.class);
                        config = Native.load(BaseConstants.isup.win64DHNetSDKPath + "dhconfigsdk.dll", DHNetSDK.class);
                    }
                    else if (BaseUtils.system.isLinux())
                    {
                        // Linux系统加载库路径
                        strDllPath = BaseConstants.isup.linuxDHNetSDKPath + "libdhnetsdk.so";
                        client = Native.load(strDllPath, DHNetSDK.class);
                        config = Native.load(BaseConstants.isup.linuxDHNetSDKPath + "libdhconfigsdk.so", DHNetSDK.class);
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
        // 入参
        DHNetSDK.NET_IN_LOGIN_WITH_HIGHLEVEL_SECURITY pstInParam = new DHNetSDK.NET_IN_LOGIN_WITH_HIGHLEVEL_SECURITY();
        pstInParam.nPort = port;
        pstInParam.szIP = ip.getBytes();
        pstInParam.szPassword = psw.getBytes();
        pstInParam.szUserName = user.getBytes();
        // 出参
        DHNetSDK.NET_OUT_LOGIN_WITH_HIGHLEVEL_SECURITY pstOutParam = new DHNetSDK.NET_OUT_LOGIN_WITH_HIGHLEVEL_SECURITY();
        pstOutParam.stuDeviceInfo = deviceInfo;
        // 登录
        lLoginID = client.CLIENT_LoginWithHighLevelSecurity(pstInParam, pstOutParam);
        if (lLoginID.longValue() == 0)
        {
            return "登录失败，" + this.lastError();
        }
        else
        {
            log.info(ip + ":设备登录成功！");
        }
        // 设置抓图回调函数
        client.CLIENT_SetSnapRevCallBack(m_CaptureReceiveCB, null);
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
        int nBufferLen = 2 * 1024 * 1024;
        byte[] strBuffer = new byte[nBufferLen];
        // nChn 通道号，-1 表示全通道
        int nChn = -1;
        DHNetSDK.CFG_DVRIP_INFO cmdObject = new DHNetSDK.CFG_DVRIP_INFO();
        boolean bRet = client.CLIENT_GetNewDevConfig(lLoginID, DHNetSDK.CFG_CMD_REMOTEDEVICE, nChn, strBuffer, nBufferLen, intByReference, 3000);
        if (bRet)
        {
            cmdObject.write();
            if (config.CLIENT_ParseData(DHNetSDK.CFG_CMD_DVRIP, strBuffer, cmdObject.getPointer(), cmdObject.size(), null))
            {
                cmdObject.read();
            }
            else
            {
                return RestResult.failure(lastError());
            }
        }
        else
        {
            return RestResult.failure(lastError());
        }
        return RestResult.ok(cmdObject);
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
        for (int iChannum = 0; iChannum < deviceInfo.byChanNum; iChannum++)
        {
            int nBufferLen = 2 * 1024 * 1024;
            byte[] strBuffer = new byte[nBufferLen];
            DHNetSDK.CFG_VIDEO_IN_INFO cmdObject = new DHNetSDK.CFG_VIDEO_IN_INFO();
            boolean bRet = client.CLIENT_GetNewDevConfig(lLoginID, DHNetSDK.CFG_CMD_VIDEOIN, iChannum, strBuffer, nBufferLen, intByReference, 3000);
            if (bRet)
            {
                cmdObject.write();
                if (config.CLIENT_ParseData(DHNetSDK.CFG_CMD_VIDEOIN, strBuffer, cmdObject.getPointer(), cmdObject.size(), null))
                {
                    cmdObject.read();
                }
                else
                {
                    return RestResult.failure(lastError());
                }
            }
            else
            {
                return RestResult.failure(lastError());
            }
            log.info("--------------第" + (iChannum + 1) + "个通道------------------");
            log.info("channel:" + (iChannum + 1));
            log.info("name： " + StrUtil.str(cmdObject.szChnName, "GBK").trim());
            // 摄像头是否在线
            if (cmdObject.bEnable == 1)
            {
                log.info("IP通道" + (iChannum + 1) + "在线");
                devices.add(iChannum + 1);

            }
            else
            {
                log.info("IP通道" + (iChannum + 1) + "不在线");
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
        DHNetSDK.SNAP_PARAMS stuSnapParams = new DHNetSDK.SNAP_PARAMS();
        // 抓图的通道
        stuSnapParams.Channel = getChannel();
        // 抓图模式；-1:表示停止抓图, 0：表示请求一帧, 1：表示定时发送请求, 2：表示连续请求
        stuSnapParams.mode = 0;
        // 画质；1~6
        stuSnapParams.Quality = 3;
        // 时间单位秒；若mode=1表示定时发送请求时
        stuSnapParams.InterSnap = 0;
        // 请求序列号，有效值范围 0~65535，超过范围会被截断为 unsigned short
        stuSnapParams.CmdSerial = 0;
        strFileName = filePath;
        boolean b_GetPic = client.CLIENT_SnapPictureEx(lLoginID, stuSnapParams, intByReference);
        if (b_GetPic)
        {
            long totalSize = 0;
            while (true)
            {
                ThreadUtil.sleep(3000);
                long size = FileUtil.size(new File(filePath));
                log.info("当前文件大小：" + size);
                if (totalSize == size)
                {
                    break;
                }
                else
                {
                    totalSize = size;
                }
            }
        }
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
        // boolean b_GetResult = client.NET_DVR_GetDeviceConfig(lUserID, HCNetSDK.NET_DVR_GET_MONTHLY_RECORD_DISTRIBUTION, 0, struMrdSeaParam.getPointer(),
        //         struMrdSeaParam.size(), intByReference.getPointer(), struMrdSeaResu.getPointer(), struMrdSeaResu.size());
        // if (!b_GetResult)
        // {
        //     return RestResult.failure(lastError());
        // }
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
        // 通道号说明：一般IPC/IPD通道号为1，32路以及以下路数的NVR的IP通道通道号从33开始，64路及以上路数的NVR的IP通道通道号从1开始。
        // if (!client.NET_DVR_InquiryRecordTimeSpan(lUserID, getChannel(), struRecInq, struRecSpan))
        // {
        //     return RestResult.failure(lastError());
        // }
        // else
        // {
        //     // 录像起止时间查询成功
        //     struRecSpan.read();
        //     System.out.println("开启时间：" + "年：" + struRecSpan.strBeginTime.dwYear + "\n");
        //     System.out.println("开启时间：" + "月：" + struRecSpan.strBeginTime.dwMonth + "\n");
        //     System.out.println("开启时间：" + "日：" + struRecSpan.strBeginTime.dwDay + "\n");
        //     System.out.println("开启时间：" + "时：" + struRecSpan.strBeginTime.dwHour + "\n");
        //     System.out.println("开启时间：" + "分：" + struRecSpan.strBeginTime.dwMinute + "\n");
        //     System.out.println("停止时间：" + "年：" + struRecSpan.strEndTime.dwYear + "\n");
        //     System.out.println("停止时间：" + "月：" + struRecSpan.strEndTime.dwMonth + "\n");
        //     System.out.println("停止时间：" + "日：" + struRecSpan.strEndTime.dwDay + "\n");
        //     System.out.println("停止时间：" + "时：" + struRecSpan.strEndTime.dwHour + "\n");
        //     System.out.println("停止时间：" + "分：" + struRecSpan.strEndTime.dwMinute + "\n");
        // }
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
        DHNetSDK.NET_TIME stTimeStart = new DHNetSDK.NET_TIME();
        stTimeStart.setTime(DateUtil.year(startDate), DateUtil.month(startDate) + 1, DateUtil.dayOfMonth(startDate),
                DateUtil.hour(startDate, true), DateUtil.minute(startDate), DateUtil.second(startDate));
        DHNetSDK.NET_TIME stTimeEnd = new DHNetSDK.NET_TIME();
        stTimeEnd.setTime(DateUtil.year(endDate), DateUtil.month(endDate) + 1, DateUtil.dayOfMonth(endDate),
                DateUtil.hour(endDate, true), DateUtil.minute(endDate), DateUtil.second(endDate));
        DHNetSDK.NET_RECORDFILE_INFO[] stFileInfo = (DHNetSDK.NET_RECORDFILE_INFO[]) new DHNetSDK.NET_RECORDFILE_INFO().toArray(2000);
        // RecordFileType 录像类型 0:所有录像 1:外部报警 2:动态监测报警 3:所有报警 4:卡号查询 5:组合条件查询
        // 6:录像位置与偏移量长度 8:按卡号查询图片(目前仅 HB-U 和 NVS 特殊型号的设备支持)9:查询图片(目前仅 HB - U 和 NVS 特殊型号的设备支持)
        // 10:按字段查询 15:返回网络数据结构(金桥网吧) 16:查询所有透明串数据录像文件
        int nRecordFileType = 0;
        boolean bRet = client.CLIENT_QueryRecordFile(lLoginID, getChannel(), nRecordFileType, stTimeStart, stTimeEnd, null,
                stFileInfo, stFileInfo.length * stFileInfo[0].size(), intByReference, 5000, false);
        List<FileData> fileDataList = new ArrayList<>();
        if (bRet)
        {
            System.out.println("QueryRecordFile Succeed! \n" + "查询到的视频个数：" + intByReference.getValue());
            for (int i = 0; i < intByReference.getValue(); i++)
            {
                String fileName = StrUtil.str(stFileInfo[i].filename, "GBK");
                // log.info("视频录像文件" + i + "：通道号" + (stFileInfo[i].ch) + fileName);
                // log.info("开始时间：" + stFileInfo[i].starttime.toDate());
                // log.info("结束时间：" + stFileInfo[i].endtime.toDate());
                FileData fileData = new FileData();
                fileData.setFilename(fileName);
                fileData.setStartDate(stFileInfo[i].starttime.toDate());
                fileData.setStopDate(stFileInfo[i].endtime.toDate());
                fileDataList.add(fileData);
            }
        }
        else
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
        DHNetSDK.NET_TIME stTimeStart = new DHNetSDK.NET_TIME();
        stTimeStart.setTime(DateUtil.year(startDate), DateUtil.month(startDate) + 1, DateUtil.dayOfMonth(startDate),
                DateUtil.hour(startDate, true), DateUtil.minute(startDate), DateUtil.second(startDate));
        DHNetSDK.NET_TIME stTimeEnd = new DHNetSDK.NET_TIME();
        stTimeEnd.setTime(DateUtil.year(endDate), DateUtil.month(endDate) + 1, DateUtil.dayOfMonth(endDate),
                DateUtil.hour(endDate, true), DateUtil.minute(endDate), DateUtil.second(endDate));
        // 录像下载进度
        DHNetSDK.LLong m_hDownLoadHandle = client.CLIENT_DownloadByTimeEx(lLoginID, getChannel(), DHNetSDK.EM_QUERY_RECORD_TYPE.EM_RECORD_TYPE_ALL,
                stTimeStart, stTimeEnd, filePath, null, null, null, null, null);
        if (m_hDownLoadHandle.longValue() == 0)
        {
            return RestResult.failure(lastError());
        }
        long totalSize = 0;
        // 下载完成后停止下载录像
        while (true)
        {
            ThreadUtil.sleep(5000);
            long size = FileUtil.size(new File(filePath));
            // log.info("当前文件大小：" + size);
            if (totalSize == size)
            {
                client.CLIENT_StopDownload(m_hDownLoadHandle);
                break;
            }
            else
            {
                totalSize = size;
            }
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
        boolean result = client.CLIENT_DHPTZControlEx(lLoginID, getChannel(), command, speed, speed, 0, stop);
        return result ? RestResult.ok() : RestResult.failure(lastError());
    }

    @Override
    public RestResult<?> controlStart(int command, int speed)
    {
        // 开始水平旋转
        if (command == DHNetSDK.NET_EXTPTZ_ControlType.NET_EXTPTZ_STARTPANCRUISE)
        {
            return control(command, 1, speed);
        }
        else
        {
            return control(command, 0, speed);
        }
    }

    @Override
    public RestResult<?> controlStop(int command, int speed)
    {
        // 开始水平旋转
        if (command == DHNetSDK.NET_EXTPTZ_ControlType.NET_EXTPTZ_STARTPANCRUISE)
        {
            return control(DHNetSDK.NET_EXTPTZ_ControlType.NET_EXTPTZ_STOPPANCRUISE, 1, speed);
        }
        else
        {
            return control(command, 1, speed);
        }
    }

    @Override
    public RestResult<?> preset(int presetCommand, int presetIndex)
    {
        String init = checkInit();
        if (Util.blank.isNotBlank(init))
        {
            return RestResult.failure(init);
        }
        boolean result = client.CLIENT_DHPTZControlEx(lLoginID, getChannel(), presetCommand, 0, presetIndex, 0, 1);
        return result ? RestResult.ok() : RestResult.failure(lastError());
    }

    @Override
    public RestResult<?> presetSet(int presetIndex)
    {
        return preset(DHNetSDK.NET_PTZ_ControlType.NET_PTZ_POINT_SET_CONTROL, presetIndex);
    }

    @Override
    public RestResult<?> presetClean(int presetIndex)
    {
        return preset(DHNetSDK.NET_PTZ_ControlType.NET_PTZ_POINT_DEL_CONTROL, presetIndex);
    }

    @Override
    public RestResult<?> presetGoto(int presetIndex)
    {
        return preset(DHNetSDK.NET_PTZ_ControlType.NET_PTZ_POINT_MOVE_CONTROL, presetIndex);
    }

    @Override
    public RestResult<?> cruise(int cruiseCommand, int cruiseRoute, int cruisePoint, int speed)
    {
        String init = checkInit();
        if (Util.blank.isNotBlank(init))
        {
            return RestResult.failure(init);
        }
        boolean result = client.CLIENT_DHPTZControlEx(lLoginID, getChannel(), cruiseCommand, cruiseRoute, cruisePoint, speed, 1);
        return result ? RestResult.ok() : RestResult.failure(lastError());
    }

    @Override
    public RestResult<?> cruiseRun(int cruiseRoute)
    {
        // 76：开始
        return cruise(DHNetSDK.NET_PTZ_ControlType.NET_PTZ_POINT_LOOP_CONTROL, cruiseRoute, 0, 76);
    }

    @Override
    public RestResult<?> cruiseStop(int cruiseRoute)
    {
        // 96：停止
        return cruise(DHNetSDK.NET_PTZ_ControlType.NET_PTZ_POINT_LOOP_CONTROL, cruiseRoute, 0, 96);
    }

    @Override
    public RestResult<?> cruiseFillPreset(int cruiseRoute, int cruisePoint)
    {
        return cruise(DHNetSDK.NET_EXTPTZ_ControlType.NET_EXTPTZ_ADDTOLOOP, cruiseRoute, cruisePoint, 0);
    }

    @Override
    public RestResult<?> track(int trackCommand)
    {
        String init = checkInit();
        if (Util.blank.isNotBlank(init))
        {
            return RestResult.failure(init);
        }
        boolean result = client.CLIENT_DHPTZControlEx(lLoginID, getChannel(), trackCommand, 0, 0, 0, 1);
        return result ? RestResult.ok() : RestResult.failure(lastError());
    }

    @Override
    public RestResult<?> trackStartRecord()
    {
        return track(DHNetSDK.NET_EXTPTZ_ControlType.NET_EXTPTZ_SETMODESTART);
    }

    @Override
    public RestResult<?> trackStopRecord()
    {
        return track(DHNetSDK.NET_EXTPTZ_ControlType.NET_EXTPTZ_SETMODESTOP);
    }

    @Override
    public RestResult<?> trackRun()
    {
        return track(DHNetSDK.NET_EXTPTZ_ControlType.NET_EXTPTZ_RUNMODE);
    }

    @Override
    public RestResult<?> trackStop()
    {
        return track(DHNetSDK.NET_EXTPTZ_ControlType.NET_EXTPTZ_STOPMODE);
    }

    @Override
    public RestResult<?> zoom(int xTop, int yTop, int xBottom, int yBottom)
    {
        String init = checkInit();
        if (Util.blank.isNotBlank(init))
        {
            return RestResult.failure(init);
        }
        boolean result = client.CLIENT_DHPTZControlEx(lLoginID, getChannel(), DHNetSDK.NET_EXTPTZ_ControlType.NET_EXTPTZ_FASTGOTO, xTop, yTop, 4, 1);
        return result ? RestResult.ok() : RestResult.failure(lastError());
    }

    private String lastError()
    {
        int code = client.CLIENT_GetLastError();
        String msg = ErrorCode.getErrorCode(code);
        return code + "：" + msg;
    }

    /**
     * 视频通道号，从 0 开始递增的整数
     * @author leiyunhong
     * @date 2023-06-29 09:28:18
     * @param
     */
    private int getChannel()
    {
        return channel;
    }

    public static void main(String[] args)
    {
        INetSDKService hcNetSDKClient = new DHNetSDKClient("121.8.234.94", (short) 32967, "admin", "calqgs168", 0);
        hcNetSDKClient.init();
        // 抓图
        SimpleDateFormat sf = new SimpleDateFormat("yyyyMMddHHmmss");
        String newName = sf.format(new Date());
        // String parentPath = Util.fileUtil.getFilePath() + File.separator + "pic" + File.separator;
        // FileUtil.mkdir(parentPath);
        // log.info(JSONObject.toJSONString(hcNetSDKClient.getPic(parentPath + newName + ".jpeg")));
        // 配置信息
        // hcNetSDKClient.getDVRConfig();
        // 通道状态查询
        // log.info(JSONObject.toJSONString(hcNetSDKClient.getChannelStatus()));
        // 月份录像查询
        // System.out.println(hcNetSDKClient.getMonthVideoRecord(2023, 6));
        // 录像起止时间查询
        // hcNetSDKClient.getVideoRecordTime();
        // 根据文件类型、时间查找设备录像文件
        RestResult<?> videoRecordFile = hcNetSDKClient.getVideoRecordFileList(DateUtil.parseDateTime("2023-06-29 07:00:00"), DateUtil.parseDateTime("2023-06-29 09:00:00"));
        log.info(JSONObject.toJSONString(videoRecordFile.getData()));
        // String parentPath = Util.fileUtil.getFilePath() + File.separator + "video" + File.separator;
        // FileUtil.mkdir(parentPath);
        // hcNetSDKClient.getVideoRecordFile(DateUtil.parseDateTime("2023-06-29 07:00:00"), DateUtil.parseDateTime("2023-06-29 07:00:30"), parentPath + newName + ".mp4");
        hcNetSDKClient.destroy();
    }

}
