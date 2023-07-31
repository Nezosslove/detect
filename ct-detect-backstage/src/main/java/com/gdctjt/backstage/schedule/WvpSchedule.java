package com.gdctjt.backstage.schedule;

import com.gdctjt.backstage.testdetect.monitormanager.IMonitorManagerService;
import com.gdctjt.core.utils.Util;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * Wvp拉流代理定时任务
 * @author leiyunhong
 * @date 2022-10-14 10:51:50
 */
@Component
@Slf4j
public class WvpSchedule
{
    @Autowired
    private IMonitorManagerService monitorManagerService;

    /**
     * 每三天重新构建摄像头的拉流代理
     * @author leiyunhong
     * @date 2022-06-17 16:26:32
     * @param
     */
    @Scheduled(cron = "0 0 3 */3 * ?")
    private void rebuildWvpStreamProxyTasks()
    {
        String resultResult = monitorManagerService.rebuildWvpStreamProxy();
        if (Util.blank.isNotBlank(resultResult))
        {
            log.error("*****重新构建摄像头的拉流代理失败，失败原因：" + resultResult + "*****");
        }
    }

    /**
     * 定时删除回放拉流代理
     * @author leiyunhong
     * @date 2023-07-11 14:15:02
     * @param
     */
    @Scheduled(cron = "0 0 3 * * ?")
    private void removeWvpTracksProxy()
    {
        this.monitorManagerService.removeWvpTracksProxy();
    }
}
