package com.gdctjt.backstage.core.netsdkcommon;

import com.gdctjt.core.model.RestResult;

import java.util.Date;
import java.util.List;

/**
 * NetSDK相关接口
 * @author leiyunhong
 * @date 2023-06-27 16:42:48
 */
public interface INetSDKService
{
    /**
     * 初始化.
     */
    String init();

    /**
     * 销毁.
     */
    void destroy();

    /**
     * 获取设备配置
     */
    RestResult<?> getDVRConfig();

    /**
     * 获取在线通道号
     */
    RestResult<List<Integer>> getChannelStatus();

    /**
     * 设备抓图
     * @author leiyunhong
     * @date 2023-06-27 17:44:43
     * @param filePath 文件路径
     */
    RestResult<?> getPic(String filePath);

    /** 录像接口 **/
    /**
     * 月度通道录像情况
     * @author leiyunhong
     * @date 2023-06-28 19:05:28
     * @param year 年份
     * @param month 月份
     */
    RestResult<?> getMonthVideoRecord(int year, int month);
    /**
     * 录像起止时间查询
     * @author leiyunhong
     * @date 2023-06-28 19:05:28
     */
    RestResult<?> getVideoRecordTime();
    /**
     * 根据文件类型、时间查找设备录像文件
     * @author leiyunhong
     * @date 2023-06-29 09:40:31
     * @param startDate 开始时间
     * @param endDate 结束时间
     * */
    RestResult<?> getVideoRecordFileList(Date startDate, Date endDate);
    /**
     * 按文件下载录像
     * @author leiyunhong
     * @date 2023-06-29 09:40:31
     * @param startDate 开始时间
     * @param endDate 结束时间
     * @param filePath 下载路径
     */
    RestResult<?> getVideoRecordFile(Date startDate, Date endDate, String filePath);

    /** 云台操作 **/
    /**
     * 带速度的云台控制操作
     * @author leiyunhong
     * @date 2023-06-28 14:03:05
     * @param command 云台控制命令
     * @param stop 云台停止动作或开始动作：0-开始；1-停止
     * @param speed 云台控制的速度，用户按不同解码器的速度控制值设置。取值范围[1,7]
     */
    RestResult<?> control(int command, int stop, int speed);
    /**
     * 云台控制开始
     */
    RestResult<?> controlStart(int command, int speed);
    /**
     * 云台控制停止
     */
    RestResult<?> controlStop(int command, int speed);
    /**
     * 云台点位控制
     * @author leiyunhong
     * @date 2023-06-28 17:26:14
     * @param presetCommand 云台控制命令
     * @param presetIndex 预置点的序号（从 1 开始），最多支持 255 个预置点
     */
    RestResult<?> preset(int presetCommand, int presetIndex);
    /**
     * 云台点位设置.
     */
    RestResult<?> presetSet(int presetIndex);
    /**
     * 云台点位清除.
     */
    RestResult<?> presetClean(int presetIndex);
    /**
     * 云台点位跳转.
     */
    RestResult<?> presetGoto(int presetIndex);
    /**
     * 云台巡航
     * @author leiyunhong
     * @date 2023-06-28 17:41:19
     * @param cruiseCommand 操作云台巡航命令
     * @param cruiseRoute 巡航路径，最多支持 32 条路径（序号从 1 开始）
     * @param cruisePoint 巡航点，最多支持 32 个点（序号从 1 开始）
     * @param speed 速度(最大 40)
     */
    RestResult<?> cruise(int cruiseCommand, int cruiseRoute, int cruisePoint, int speed);
    /**
     * 云台巡航运行.
     */
    RestResult<?> cruiseRun(int cruiseRoute);
    /**
     * 云台巡航运行.
     */
    RestResult<?> cruiseStop(int cruiseRoute);
    /**
     * 云台巡航添加点位.
     */
    RestResult<?> cruiseFillPreset(int cruiseRoute, int cruisePoint);
    /**
     * 云台轨迹操作
     * @author leiyunhong
     * @date 2023-06-28 17:46:38
     * @param trackCommand 操作云台花样扫描命令
     */
    RestResult<?> track(int trackCommand);
    /**
     * 云台轨迹开始记录.
     */
    RestResult<?> trackStartRecord();
    /**
     * 云台轨迹停止记录.
     */
    RestResult<?> trackStopRecord();
    /**
     * 云台轨迹运行.
     */
    RestResult<?> trackRun();
    /**
     * 云台轨迹运行.
     */
    RestResult<?> trackStop();
    /**
     * 云台图像缩放.
     */
    RestResult<?> zoom(int xTop, int yTop, int xBottom, int yBottom);

}
