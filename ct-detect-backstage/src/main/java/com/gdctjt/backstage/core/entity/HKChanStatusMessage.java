package com.gdctjt.backstage.core.entity;

import lombok.Data;
import lombok.ToString;

import java.util.List;

/**
 * 海康摄像头设备状态 实体
 * @author leiyunhong
 * @date 2022-10-11 10:45:59
 */
@Data
@ToString
public class HKChanStatusMessage
{
    private ChanStatusList ChanStatusList;

    @Data
    public static class ChanStatusList
    {
        private List<ChanStatus> ChanStatus;
    }

    @Data
    public static class ChanStatus
    {
        /**
         * 通道号（默认从1开始）
         */
        private int chanNo;
        /**
         * 设备名称
         */
        private String name;
        /**
         * 在线状态（0-offline, 1-online）
         */
        private int online;
        /**
         * 设备是否在录音，0-否，1-是
         */
        private int record;
        /**
         * 记录状态:0-记录，1-记录异常(硬盘异常)，2-记录异常(网络摄像头离线)、3-记录异常(其他原因)
         */
        private int recordStatus;
        /**
         * 信号状态:0-正常，1-信号丢失
         */
        private int signal;
        /**
         * 连接到此通道的软件客户端数量
         */
        private int linkNum;
        /**
         * 信道比特率，单位:Kpbs
         */
        private long bitRate;
        /**
         * 硬件状态
         */
        private String hardwareStatus;
        /**
         * 客户端IP列表
         */
        private List<String> ClientIPList;
    }
}
