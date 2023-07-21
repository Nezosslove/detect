package com.gdctjt.backstage.testdetect.monitormanager;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.core.util.WvpApiUtil;
import com.gdctjt.backstage.properties.WvpConfigPropertier;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.utils.Util;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;
import java.net.HttpCookie;
import java.util.Enumeration;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 监控设备管理 Service
 * @author leiyunhong
 * @date 2023-02-21 10:07:53
 */
@Service
@RequiredArgsConstructor
public class MonitorManagerService extends BackService<MonitorManager> implements IMonitorManagerService
{
    private final MonitorManagerRepository monitorManagerRepository;
    private final WvpConfigPropertier wvpConfigPropertier;


    @Override
    public Page<MonitorManager> listJson(String deptName, String name, String code, String location, List<String> rangDeptIdOriginList, Pageable pageable)
    {
        return this.monitorManagerRepository.findByDeptNameAndNameAndCodeAndLocationAndDeptIdInAndDelFlag(deptName, name, code, location, rangDeptIdOriginList, Constant.operate.YES, pageable);
    }

    @Override
    public String getVideoUrl(String id)
    {
        MonitorManager monitorManager = this.getOne(id);
        HttpServletRequest request = Util.request.getRequest();
        Enumeration<String> headerNames = request.getHeaderNames();
        String mediaServerAddress = wvpConfigPropertier.getMediaServerIntranetAddress();
        boolean isHostIp = false;
        while (headerNames.hasMoreElements())
        {
            String hostIp = headerNames.nextElement();
            if ("outerip".equalsIgnoreCase(hostIp))
            {
                isHostIp = true;
                break;
            }
        }
        if (isHostIp)
        {
            String hostIp = Util.request.getRequest().getHeader("outerIp");
            if (wvpConfigPropertier.getMediaServerPublicAddress().contains(hostIp))
            {
                mediaServerAddress = wvpConfigPropertier.getMediaServerPublicAddress();
            }
        }
        // 媒体服务器地址 + 桥梁id + 流id + .flv
        String videoUrl = mediaServerAddress + StrUtil.SLASH + monitorManager.getDeptId() + StrUtil.SLASH + monitorManager.getId() + ".flv";
        return videoUrl;
    }

    @Override
    public MonitorManager saveMonitorManager(MonitorManager monitorManager)
    {
        // 新增拉流代理
        String address = wvpConfigPropertier.getAddress();
        String delApi = wvpConfigPropertier.getDelApi();
        HttpCookie httpCookie = WvpApiUtil.login(address, wvpConfigPropertier.getLoginApi(), wvpConfigPropertier.getUsername(), wvpConfigPropertier.getPassword());
        boolean isUpdate = false;
        if (Util.blank.isNotBlank(monitorManager.getId()))
        {
            MonitorManager oldMonitorManager = this.getOne(monitorManager.getId());
            // 地址改变，删除旧的，重新生成新的拉流代理
            if (!StrUtil.equals(oldMonitorManager.getLocation(), monitorManager.getLocation()))
            {
                if (Util.blank.isNotBlank(oldMonitorManager.getLocation()))
                {
                    WvpApiUtil.delStreamProxy(address, delApi, httpCookie, monitorManager.getDeptId(), monitorManager.getId());
                }
                if (Util.blank.isNotBlank(monitorManager.getLocation()))
                {
                    isUpdate = true;
                }
            }
        }
        else if (Util.blank.isNotBlank(monitorManager.getLocation()))
        {
            isUpdate = true;
        }
        monitorManager = this.saveOrUpdate(monitorManager);
        if (isUpdate)
        {
            String saveApi = wvpConfigPropertier.getSaveApi();
            String url = monitorManager.getLocation();
            // app-实验室id，stream-监控设备id
            String app = monitorManager.getDeptId();
            String stream = monitorManager.getId();
            boolean b = WvpApiUtil.saveStreamProxy(address, saveApi, httpCookie, wvpConfigPropertier.getMediaServerId(), app, stream, stream, url);
        }
        return monitorManager;
    }

    @Override
    public void removeMonitorManager(List<String> ids)
    {
        List<MonitorManager> monitorManagerList = this.monitorManagerRepository.findAllById(ids);
        // 删除拉流代理
        String address = wvpConfigPropertier.getAddress();
        String delApi = wvpConfigPropertier.getDelApi();
        HttpCookie httpCookie = WvpApiUtil.login(address, wvpConfigPropertier.getLoginApi(), wvpConfigPropertier.getUsername(), wvpConfigPropertier.getPassword());
        if (Util.blank.isNotBlank(httpCookie))
        {
            for (MonitorManager monitorManager : monitorManagerList)
            {
                if (Util.blank.isNotBlank(monitorManager.getLocation()))
                {
                    WvpApiUtil.delStreamProxy(address, delApi, httpCookie, monitorManager.getDeptId(), monitorManager.getId());
                }
            }
        }
        this.removeByIds(ids);
    }

    @Override
    public String rebuildWvpStreamProxy()
    {
        String address = wvpConfigPropertier.getAddress();
        // 1.登录Wvp视频平台
        HttpCookie httpCookie = WvpApiUtil.login(address, wvpConfigPropertier.getLoginApi(), wvpConfigPropertier.getUsername(), wvpConfigPropertier.getPassword());
        if (Util.blank.isBlank(httpCookie))
        {
            return "登录Wvp视频平台失败！";
        }
        // 查询所有监控设备
        List<MonitorManager> monitorManagerList = this.monitorManagerRepository.findAll();
        Set<String> deptIds = monitorManagerList.stream().map(MonitorManager::getDeptId).collect(Collectors.toSet());
        List<WvpApiUtil.StreamProxyItem> streamProxyItemList = WvpApiUtil.listStreamProxy(address, wvpConfigPropertier.getListApi(), httpCookie);
        // 2.删除旧的拉流代理
        if (Util.blank.isNotBlank(streamProxyItemList))
        {
            String delApi = wvpConfigPropertier.getDelApi();
            for (WvpApiUtil.StreamProxyItem streamProxyItem : streamProxyItemList)
            {
                // 只删除直播拉流代理
                if (deptIds.contains(streamProxyItem.getApp()))
                {
                    WvpApiUtil.delStreamProxy(address, delApi, httpCookie, streamProxyItem.getApp(), streamProxyItem.getStream());
                }
            }
        }
        // 3.重新创建直播拉流代理
        if (Util.blank.isNotBlank(monitorManagerList))
        {
            String saveApi = wvpConfigPropertier.getSaveApi();
            for (MonitorManager monitorManager : monitorManagerList)
            {
                if (Util.blank.isNotBlank(monitorManager.getLocation()))
                {
                    // rtsp://<username>:<password>@<ip>:<port>/Streaming/Channels/<id>
                    // id：通道号+0+码流类型，如：101，表示通道号为1，码流为1则为主码流，2为字码流，3为第三码流
                    // String url = StrUtil.format("rtsp://{}:{}@{}:{}/Streaming/Channels/{}02", monitorManager.getUserName(), monitorManager.getPassword(), monitorManager.getIP(),
                    //         monitorManager.getRtspPort(), monitorManager.getChannelNo());
                    String url = monitorManager.getLocation();
                    // app-实验室id，stream-监控设备id
                    String app = monitorManager.getDeptId();
                    String stream = monitorManager.getId();
                    boolean b = WvpApiUtil.saveStreamProxy(address, saveApi, httpCookie, wvpConfigPropertier.getMediaServerId(), app, stream, stream, url);
                }
            }
        }
        return null;
    }

    @Override
    public void removeWvpTracksProxy()
    {
        String address = wvpConfigPropertier.getAddress();
        // 1.登录Wvp视频平台
        HttpCookie httpCookie = WvpApiUtil.login(address, wvpConfigPropertier.getLoginApi(), wvpConfigPropertier.getUsername(), wvpConfigPropertier.getPassword());
        if (Util.blank.isBlank(httpCookie))
        {
            return;
        }
        List<WvpApiUtil.StreamProxyItem> streamProxyItemList = WvpApiUtil.listStreamProxy(address, wvpConfigPropertier.getListApi(), httpCookie);
        // 筛选回放录像代理
        List<WvpApiUtil.StreamProxyItem> streamProxyItems = streamProxyItemList.stream()
                .filter(s -> s.getApp().endsWith("-playback"))
                .collect(Collectors.toList());
        if (Util.blank.isNotBlank(streamProxyItems))
        {
            for (WvpApiUtil.StreamProxyItem streamProxyItem : streamProxyItems)
            {
                WvpApiUtil.delStreamProxy(address, wvpConfigPropertier.getDelApi(), httpCookie, streamProxyItem.getApp(), streamProxyItem.getStream());
            }
        }
    }
}
