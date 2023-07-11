package com.gdctjt.backstage.testdetect.monitormanager;

import com.gdctjt.backstage.core.service.IBackService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * 监控设备管理接口
 * @author leiyunhong
 * @date 2023-02-21 10:07:07
 */
public interface IMonitorManagerService extends IBackService<MonitorManager>
{
    /**
     * 监控设备管理列表
     * @author leiyunhong
     * @date 2023-02-21 10:30:43
     * @param deptName 实验室名称
     * @param name 设备名称
     * @param code 设备编码
     * @param location 设备连接地址
     * @param rangDeptIdOriginList 有权查看机构ids
     * @param pageable 分页信息
     */
    Page<MonitorManager> listJson(String deptName, String name, String code, String location, List<String> rangDeptIdOriginList, Pageable pageable);

    /**
     * 获取摄像头播放地址
     * @author leiyunhong
     * @date 2023-02-21 14:18:08
     * @param id 监控设备管理id
     */
    String getVideoUrl(String id);

    /**
     * 保存设备管理
     * @author leiyunhong
     * @date 2023-02-21 14:33:32
     * @param monitorManager 设备管理
     */
    MonitorManager saveMonitorManager(MonitorManager monitorManager);

    /**
     * 删除设备管理
     * @author leiyunhong
     * @date 2023-02-21 14:18:08
     * @param ids 监控设备管理ids
     */
    void removeMonitorManager(List<String> ids);

    /**
     * 重建拉流代理
     * @author leiyunhong
     * @date 2022-10-14 10:34:02
     * @param
     */
    String rebuildWvpStreamProxy();

    /**
     * 批量删除录像回放代理
     * @author leiyunhong
     * @date 2023-07-11 14:18:14
     * @param  
     */
    void removeWvpTracksProxy();
}
