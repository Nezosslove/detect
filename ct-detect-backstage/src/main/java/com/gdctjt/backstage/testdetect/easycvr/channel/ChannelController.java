package com.gdctjt.backstage.testdetect.easycvr.channel;

import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.core.util.EasycvrApiUtil;
import com.gdctjt.backstage.properties.EasycvrPropertier;
import com.gdctjt.backstage.sys.bs.deptauthority.IDeptAuthorityService;
import com.gdctjt.backstage.testdetect.instrument.IInstrumentService;
import com.gdctjt.backstage.testdetect.instrument.Instrument;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.GridPageInfo;
import com.gdctjt.core.model.RestPageResult;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.net.HttpCookie;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * 实验室信息管理（场所信息管理） Controller
 * 2023.5.8 变更为场所信息管理
 * @author qianxinghui
 * @date 2024-01-23 11:41:45
 */
@SuppressWarnings("rawtypes")
@Validated
@RestController
@RequestMapping("/easycvr/channel")
@AllArgsConstructor
@Api(value = "easycvr通道管理模块",tags = "easycvr通道管理模块")
public class ChannelController extends BackController<Channel>
{
    private final IChannelService channelService;
    private final IDeptAuthorityService deptAuthorityService;
    private final EasycvrPropertier easycvrPropertier;
    private final ChannelRepository channelRepository;
    @Autowired
    private IInstrumentService instrumentService;

    @GetMapping(value = "/listJson")
    @ApiOperation(value = "列表")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "parentDeviceID", value = "设备id"),
            @ApiImplicitParam(name = "name", value = "通道名称"),
            @ApiImplicitParam(name = "online", value = "是否在线")
    })
    public RestPageResult listJson(String parentDeviceID,String name, String online, GridPageInfo gridPageInfo)
    {
        Map<String,Object> extMap = new HashMap<>();
        Map<String,Object> map = EasycvrApiUtil.login(easycvrPropertier.getAddress(), easycvrPropertier.getLoginApi(), easycvrPropertier.getUsername(), easycvrPropertier.getPassword());
        HttpCookie httpCookie = (HttpCookie)map.getOrDefault("httpCookie","");
        String token = map.getOrDefault("token","").toString();
        List<EasycvrApiUtil.Devices> devicesList =  EasycvrApiUtil.devicesconfig(easycvrPropertier.getAddress(), easycvrPropertier.getDevicesconfigApi(),"0","100", httpCookie,token);
        extMap.put("devicesList",devicesList);
        if(Util.blank.isBlank(gridPageInfo.getSort()))
        {
            gridPageInfo.setSort("parentDeviceid");
            gridPageInfo.setDirection(Constant.sortDirection.ASC);
        }
//        //获取用户可以查看的（下属）机构Id
//        List<String> rangDeptIdOriginList = deptAuthorityService.findByParentDeptIdIn(this.getDeptIds());
        Page<Channel> page = channelService.listJson(parentDeviceID,name, online, buildNativePageRequest(gridPageInfo));
        return toListExt(page,extMap);
    }

    @GetMapping(value = "/findList")
    @ApiOperation(value = "列表")
    public RestResult findList()
    {
        List<Channel> channelList = this.channelService.findByIsField(Constant.entity.YES);
        return toAddEdit(channelList);
    }


    @GetMapping(value = "/edit")
    @ApiOperation(value = "编辑")
    @ApiImplicitParams({@ApiImplicitParam(name = "id", value = "id", required = true)})
    public RestResult edit(@NotBlank @RequestParam(value = "id") String id)
    {
        Channel channel = this.channelService.getOne(id);
        Map<String, Object> map = new HashMap<>();
        List<String> deptIdList = getCurUserDeptAuthorityDeptId();
        List<Instrument> instructionList = instrumentService.findByDeptIdInOrderByCodeAsc(deptIdList);
        map.put("monitoringList", instructionList);
        //获取用户可以查看的（下属）机构Id
        List deptAuthorityTree = this.deptAuthorityService.getDeptAuthorityTree(this.getDeptIds(), null);
        map.put("deptAuthorityTree", deptAuthorityTree);
        return toAddEditExt(channel, map);
    }

    @GetMapping(value = "/show")
    @ApiOperation(value = "查看")
    @ApiImplicitParams({@ApiImplicitParam(name = "id", value = "id", required = true)})
    public RestResult show(@NotBlank @RequestParam(value = "id") String id)
    {
        Channel channel = this.channelService.getOne(id);
        Map<String, Object> map = new HashMap<>();
        //获取用户可以查看的（下属）机构Id
        List deptAuthorityTree = this.deptAuthorityService.getDeptAuthorityTree(this.getDeptIds(), null);
        map.put("deptAuthorityTree", deptAuthorityTree);
        return toAddEditExt(channel, map);
    }

	@PostMapping(value = "/save")
    @ApiOperation(value = "保存")
    public RestResult save(@Validated @RequestBody Channel channel)
    {
        this.channelService.saveOrUpdate(channel);
        //把更新的人和时间放入编辑时间
        channel.setExitBy(channel.getUpdateBy());
        channel.setExitDate(channel.getUpdateDate());
        this.channelService.saveOrUpdate(channel);
        return toOpSuccess();
    }

    @PostMapping(value = "/remove")
    @ApiOperation(value = "删除")
    @ApiImplicitParams({@ApiImplicitParam(name = "ids", value = "ids", required = true)})
    public RestResult remove(@RequestBody @NotNull List<String> ids)
    {
        for(String id:ids)
        {
            //硬删除
            this.channelRepository.removeById(id);
        }
        return toOpSuccess();
    }

    @PostMapping(value = "/common/channelsconfig")
    @ApiOperation(value = "获取通道")
    public RestResult channelsconfig()
    {
        Map<String,Channel> mapChannel = new HashMap<>();
        List<Channel> channelListOld = this.channelRepository.findAll();
        for(Channel channel:channelListOld)
        {
            mapChannel.put(channel.getId(),channel);
        }
        Map<String,String> mapDevices = new HashMap<>();
        Map<String,Object> map = EasycvrApiUtil.login(easycvrPropertier.getAddress(), easycvrPropertier.getLoginApi(), easycvrPropertier.getUsername(), easycvrPropertier.getPassword());
        HttpCookie httpCookie = (HttpCookie)map.getOrDefault("httpCookie","");
        String token = map.getOrDefault("token","").toString();
        List<EasycvrApiUtil.Channel> apiChannelList =  EasycvrApiUtil.channelsconfig(easycvrPropertier.getAddress(), easycvrPropertier.getChannelsconfigApi(),"0","1000", httpCookie,token);
        List<Channel> channelList = new ArrayList<>();
        List<EasycvrApiUtil.Devices> devicesList =  EasycvrApiUtil.devicesconfig(easycvrPropertier.getAddress(), easycvrPropertier.getDevicesconfigApi(),"0","100", httpCookie,token);
        for(EasycvrApiUtil.Devices devices:devicesList)
        {
            mapDevices.put(devices.getDeviceID(),devices.getDeviceName());
        }
        for(EasycvrApiUtil.Channel apiChannel:apiChannelList)
        {
            Channel channel = new Channel();
            BeanUtils.copyProperties(apiChannel, channel,"snapUrl");
            String deviceName = mapDevices.getOrDefault(apiChannel.getParentDeviceID(),"");
            Channel channelOld = mapChannel.getOrDefault(apiChannel.getChannelID(),new Channel());
            if(Util.blank.isNotBlank(channelOld))
            {
                channel.setCreateBy(channelOld.getCreateBy());
                channel.setCreateDate(channelOld.getCreateDate());
            }
            channel.setIsField(channelOld.getIsField());
            channel.setMonitorObject(channelOld.getMonitorObject());
            channel.setMonitorObjectId(channelOld.getMonitorObjectId());
            channel.setExitBy(channelOld.getExitBy());
            channel.setExitDate(channelOld.getExitDate());
            channel.setParentDeviceName(deviceName);
            channel.setId(channel.getChannelID());
            if(apiChannel.getOnline().equals("1"))
            {
                channel.setSnapUrl(easycvrPropertier.getAddress()+apiChannel.getSnapUrl());
            }
            if(Util.blank.isNotBlank(apiChannel.getGpsLatitude()))
            {
                channel.setGpsLatitude(apiChannel.getGpsLatitude());
            }
            if(Util.blank.isNotBlank(apiChannel.getGpsLongitude()))
            {
                channel.setGpsLongitude(apiChannel.getGpsLongitude());
            }

            channelList.add(channel);
        }
        channelRepository.saveAll(channelList);
        return toOpSuccess();
    }

    @PostMapping(value = "/common/channelstreamconfig")
    @ApiOperation(value = "直播")
    @ApiImplicitParams({@ApiImplicitParam(name = "deviceId", value = "设备管理id", required = true),
            @ApiImplicitParam(name = "protocol", value = "直播协议", required = true),
            @ApiImplicitParam(name = "type", value = "type", required = true),
            @ApiImplicitParam(name = "channelId", value = "通道管理id", required = true)})
    public RestResult channelstreamconfig(String deviceId,String channelId,String protocol,String type)
    {
        Map<String,Object> map = EasycvrApiUtil.login(easycvrPropertier.getAddress(), easycvrPropertier.getLoginApi(), easycvrPropertier.getUsername(), easycvrPropertier.getPassword());
        HttpCookie httpCookie = (HttpCookie)map.getOrDefault("httpCookie","");
        String token = map.getOrDefault("token","").toString();
        EasycvrApiUtil.Channelstream channelstream =  EasycvrApiUtil.channelstreamconfig(easycvrPropertier.getAddress(), easycvrPropertier.getChannelstreamApi(),deviceId,channelId,protocol,type, httpCookie,token);
        return toOp(channelstream);
    }

    @PostMapping(value = "/common/labellistconfig")
    @ApiOperation(value = "分组列表")
    public RestResult labellistconfig()
    {

        Map<String,Object> map = EasycvrApiUtil.login(easycvrPropertier.getAddress(), easycvrPropertier.getLoginApi(), easycvrPropertier.getUsername(), easycvrPropertier.getPassword());
        HttpCookie httpCookie = (HttpCookie)map.getOrDefault("httpCookie","");
        String token = map.getOrDefault("token","").toString();
        List<EasycvrApiUtil.GroupTree> groupTreeList =  EasycvrApiUtil.labellistconfig(easycvrPropertier.getAddress(), easycvrPropertier.getLabellistApi(),"0","200", httpCookie,token);
        return toOp(groupTreeList);
    }

    @PostMapping(value = "/common/labeldeviceowninfoconfig")
    @ApiOperation(value = "分组下设备包含的通道")
    @ApiImplicitParams({@ApiImplicitParam(name = "deviceId", value = "设备管理id", required = true),
            @ApiImplicitParam(name = "labelId", value = "分组id", required = true)})
    public RestResult labeldeviceowninfoconfig(@NotBlank String deviceId,String labelId)
    {
        Map<String,Object> map = EasycvrApiUtil.login(easycvrPropertier.getAddress(), easycvrPropertier.getLoginApi(), easycvrPropertier.getUsername(), easycvrPropertier.getPassword());
        HttpCookie httpCookie = (HttpCookie)map.getOrDefault("httpCookie","");
        String token = map.getOrDefault("token","").toString();
        List<EasycvrApiUtil.Channel> channelList =  EasycvrApiUtil.labeldeviceowninfoconfig(easycvrPropertier.getAddress(), easycvrPropertier.getLabeldeviceowninfoApi(),deviceId,labelId,"0","200", httpCookie,token);
        return toOp(channelList);
    }

    @PostMapping(value = "/common/labelowninfoApiconfig")
    @ApiOperation(value = "分组包含的下级分组和设备")
    @ApiImplicitParams({@ApiImplicitParam(name = "labelId", value = "分组id", required = true)})
    public RestResult labelowninfoApiconfig(@NotBlank String labelId)
    {
        Map<String,Object> map = EasycvrApiUtil.login(easycvrPropertier.getAddress(), easycvrPropertier.getLoginApi(), easycvrPropertier.getUsername(), easycvrPropertier.getPassword());
        HttpCookie httpCookie = (HttpCookie)map.getOrDefault("httpCookie","");
        String token = map.getOrDefault("token","").toString();
        // 7.分组包含的下级分组和设备
        boolean isSearchDevice = true;
        List<EasycvrApiUtil.GroupTree> groupTreeList =  EasycvrApiUtil.labelowninfoApiconfig(easycvrPropertier.getAddress(), easycvrPropertier.getLabelowninfoApi(),labelId,isSearchDevice, httpCookie,token);
        return toOp(groupTreeList);
    }

    @PostMapping(value = "/common/querydailyApiconfig")
    @ApiOperation(value = "回放")
    @ApiImplicitParams({@ApiImplicitParam(name = "channelId", value = "通道id", required = true),
            @ApiImplicitParam(name = "date", value = "日期", required = true),
            @ApiImplicitParam(name = "protocol", value = "直播协议", required = true)})
    public RestResult querydailyApiconfig(@NotBlank String channelId,String date,String protocol)
    {
        SimpleDateFormat sdf =new SimpleDateFormat("yyyy-MM-dd");
        SimpleDateFormat sdfSimple1 =new SimpleDateFormat("yyyyMMdd");
        String date1 = "";
        try {
            Date startDate = sdf.parse(date);
            date1 = sdfSimple1.format(startDate);
        }catch (Exception e)
        {
            e.printStackTrace();
        }

        Map<String,Object> map = EasycvrApiUtil.login(easycvrPropertier.getAddress(), easycvrPropertier.getLoginApi(), easycvrPropertier.getUsername(), easycvrPropertier.getPassword());
        HttpCookie httpCookie = (HttpCookie)map.getOrDefault("httpCookie","");
        String token = map.getOrDefault("token","").toString();
        // 7.分组包含的下级分组和设备
        List<EasycvrApiUtil.Recording> recordingList = EasycvrApiUtil.querydailyApiconfig(easycvrPropertier.getAddress(), easycvrPropertier.getQuerydailyApi(),channelId,date1,"0","20", httpCookie,token);
        for(EasycvrApiUtil.Recording recording:recordingList)
        {
            String etime = "";
            SimpleDateFormat sdfSimple = new SimpleDateFormat("yyyyMMddHHmmss");
            try {
                Date date2 = sdfSimple.parse(recording.getStartAt());
                Calendar calendar = Calendar.getInstance();
                calendar.setTime(date2);
                calendar.add(Calendar.SECOND,Integer.parseInt(recording.getDuration()));
                etime = sdfSimple.format(calendar.getTime());
                recording.setEndAt(etime);
            }catch (Exception e)
            {
                e.printStackTrace();
            }
//            String url  = EasycvrApiUtil.playbackApiconfig(easycvrPropertier.getAddress(), easycvrPropertier.getPlaybackApi(),recording.getName(),recording.getDuration(),recording.getStartAt(),etime,channelId,protocol, httpCookie,token,"");
//            recording.setUrl(url);
        }

        return toOp(recordingList);
    }

    @PostMapping(value = "/common/playbackApiconfig")
    @ApiOperation(value = "获取设备录像回看流地址")
    @ApiImplicitParams({@ApiImplicitParam(name = "file", value = "文件名", required = true),
            @ApiImplicitParam(name = "channel", value = "通道id", required = true),
            @ApiImplicitParam(name = "duration", value = "录像时长", required = true),
            @ApiImplicitParam(name = "stime", value = "开始时间", required = true),
            @ApiImplicitParam(name = "etime", value = "结束时间", required = true),
            @ApiImplicitParam(name = "url", value = "路径", required = true),
            @ApiImplicitParam(name = "protocol", value = "直播协议", required = true)})
    public RestResult playbackApiconfig(@NotBlank String file,String channel,String duration,String stime,String etime,String url,String protocol)
    {
        Map<String,Object> map = EasycvrApiUtil.login(easycvrPropertier.getAddress(), easycvrPropertier.getLoginApi(), easycvrPropertier.getUsername(), easycvrPropertier.getPassword());
        HttpCookie httpCookie = (HttpCookie)map.getOrDefault("httpCookie","");
        String token = map.getOrDefault("token","").toString();
        // 7.分组包含的下级分组和设备
        String backurl  = EasycvrApiUtil.playbackApiconfig(easycvrPropertier.getAddress(), easycvrPropertier.getPlaybackApi(),file,duration,stime,etime,channel,protocol, httpCookie,token,url);
        return toOp(backurl);
    }


    @PostMapping(value = "/common/playbackControlApiconfig")
    @ApiOperation(value = "录像回看控制")
    @ApiImplicitParams({@ApiImplicitParam(name = "file", value = "文件名", required = true),
            @ApiImplicitParam(name = "channel", value = "通道id", required = true),
            @ApiImplicitParam(name = "duration", value = "录像时长", required = true),
            @ApiImplicitParam(name = "stime", value = "开始时间", required = true),
            @ApiImplicitParam(name = "etime", value = "结束时间", required = true),
            @ApiImplicitParam(name = "url", value = "路径", required = true),
            @ApiImplicitParam(name = "protocol", value = "直播协议", required = true)})
    public RestResult playbackControlApiconfig(@NotBlank String channel,String backurl,String command,String scale,String url,String protocol)
    {
        Map<String,Object> map = EasycvrApiUtil.login(easycvrPropertier.getAddress(), easycvrPropertier.getLoginApi(), easycvrPropertier.getUsername(), easycvrPropertier.getPassword());
        HttpCookie httpCookie = (HttpCookie)map.getOrDefault("httpCookie","");
        String token = map.getOrDefault("token","").toString();
        // 7.分组包含的下级分组和设备
        String status = EasycvrApiUtil.playbackControlApiconfig(easycvrPropertier.getAddress(), easycvrPropertier.getPlaybackControlApi(),channel,backurl,command,scale, httpCookie,token);
        return toOp(status);
    }


    @PostMapping(value = "/common/gpsApiconfig")
    @ApiOperation(value = "获取通道Gps信息")
    @ApiImplicitParams({@ApiImplicitParam(name = "channel", value = "通道", required = true),
            @ApiImplicitParam(name = "device", value = "设备", required = true),
            @ApiImplicitParam(name = "starttime", value = "开始时间", required = true),
            @ApiImplicitParam(name = "endtime", value = "结束时间", required = true)})
    public RestResult gpsApiconfig(@NotBlank String channel,String device,String starttime,String endtime)
    {
        Map<String,Object> map = EasycvrApiUtil.login(easycvrPropertier.getAddress(), easycvrPropertier.getLoginApi(), easycvrPropertier.getUsername(), easycvrPropertier.getPassword());
        HttpCookie httpCookie = (HttpCookie)map.getOrDefault("httpCookie","");
        String token = map.getOrDefault("token","").toString();
        String stime = "";
        String etime = "";
        SimpleDateFormat sdfSimple = new SimpleDateFormat("yyyyMMddHHmmss");
        SimpleDateFormat sdf =new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        try {
            Date startDate = sdf.parse(starttime);
            Date endDate = sdf.parse(endtime);
            stime = sdfSimple.format(startDate);
            etime = sdfSimple.format(endDate);
        }catch (Exception e)
        {
            e.printStackTrace();
        }
        // 10.获取通道Gps信息
        List<EasycvrApiUtil.Channel> gps = EasycvrApiUtil.gpsApiconfig(easycvrPropertier.getAddress(), easycvrPropertier.getGpsApi(),channel,device,stime,etime,"0","100000", httpCookie,token);
        return toOp(gps);
    }

    @PostMapping(value = "/common/searchApiconfig")
    @ApiOperation(value = "获取搜索树信息")
    @ApiImplicitParams({@ApiImplicitParam(name = "key", value = "内容", required = true)})
    public RestResult searchApiconfig(String key)
    {
        Map<String,Object> map = EasycvrApiUtil.login(easycvrPropertier.getAddress(), easycvrPropertier.getLoginApi(), easycvrPropertier.getUsername(), easycvrPropertier.getPassword());
        HttpCookie httpCookie = (HttpCookie)map.getOrDefault("httpCookie","");
        String token = map.getOrDefault("token","").toString();
        // 10.获取搜索树信息
        List<EasycvrApiUtil.TreeNode> treeNodeList =  EasycvrApiUtil.searchApiconfig(easycvrPropertier.getAddress(), easycvrPropertier.getSearchApi(),key, httpCookie,token);
        return toOp(treeNodeList);
    }

    @PostMapping(value = "/common/stopchannelstreamApiconfig")
    @ApiOperation(value = "关闭")
    @ApiImplicitParams({@ApiImplicitParam(name = "deviceId", value = "设备管理id", required = true),
            @ApiImplicitParam(name = "url", value = "地址", required = true),
            @ApiImplicitParam(name = "channelId", value = "通道管理id", required = true)})
    public RestResult stopchannelstreamApiconfig(@NotBlank String deviceId,String channelId,String url)
    {
        Map<String,Object> map = EasycvrApiUtil.login(easycvrPropertier.getAddress(), easycvrPropertier.getLoginApi(), easycvrPropertier.getUsername(), easycvrPropertier.getPassword());
        HttpCookie httpCookie = (HttpCookie)map.getOrDefault("httpCookie","");
        String token = map.getOrDefault("token","").toString();
        String str =  EasycvrApiUtil.stopchannelstreamApiconfig(easycvrPropertier.getAddress(), easycvrPropertier.getStopchannelstreamApi(),deviceId,channelId, httpCookie,token,url);
        return toOp(str);
    }

    @PostMapping(value = "/common/ptzcontrolstreamApiconfig")
    @ApiOperation(value = "云台控制")
    @ApiImplicitParams({@ApiImplicitParam(name = "device", value = "设备管理", required = true),
            @ApiImplicitParam(name = "channel", value = "通道管理", required = true),
            @ApiImplicitParam(name = "command", value = "动作命令", required = true)})
    public RestResult ptzcontrolstreamApiconfig(@NotBlank String device,String channel,String command,String direction,String speed)
    {
        Map<String,Object> map = EasycvrApiUtil.login(easycvrPropertier.getAddress(), easycvrPropertier.getLoginApi(), easycvrPropertier.getUsername(), easycvrPropertier.getPassword());
        HttpCookie httpCookie = (HttpCookie)map.getOrDefault("httpCookie","");
        String token = map.getOrDefault("token","").toString();
        String str =  EasycvrApiUtil.ptzcontrolstreamApiconfig(easycvrPropertier.getAddress(), easycvrPropertier.getPtzcontrolstreamApi(),device,channel,command,direction,speed,httpCookie,token);
        return toOp(str);
    }

    @PostMapping(value = "/common/onvifgetpresetlistApiconfig")
    @ApiOperation(value = "获取预置位列表")
    @ApiImplicitParams({@ApiImplicitParam(name = "channel", value = "通道", required = true)})
    public RestResult onvifgetpresetlistApiconfig(String channel)
    {
        Map<String,Object> map = EasycvrApiUtil.login(easycvrPropertier.getAddress(), easycvrPropertier.getLoginApi(), easycvrPropertier.getUsername(), easycvrPropertier.getPassword());
        HttpCookie httpCookie = (HttpCookie)map.getOrDefault("httpCookie","");
        String token = map.getOrDefault("token","").toString();
        // 10.获取搜索树信息
        List<EasycvrApiUtil.Preset> presetList =  EasycvrApiUtil.onvifgetpresetlistApiconfig(easycvrPropertier.getAddress(), easycvrPropertier.getOnvifgetpresetlistApi(),channel, httpCookie,token);
        return toOp(presetList);
    }

    @PostMapping(value = "/common/onvifgotopresetApiconfig")
    @ApiOperation(value = "跳转到预置位")
    @ApiImplicitParams({@ApiImplicitParam(name = "channel", value = "通道管理id", required = true),
            @ApiImplicitParam(name = "presettoken", value = "预置位序列号", required = true)})
    public RestResult onvifgotopresetApiconfig(@NotBlank String channel,String presettoken)
    {
        Map<String,Object> map = EasycvrApiUtil.login(easycvrPropertier.getAddress(), easycvrPropertier.getLoginApi(), easycvrPropertier.getUsername(), easycvrPropertier.getPassword());
        HttpCookie httpCookie = (HttpCookie)map.getOrDefault("httpCookie","");
        String token = map.getOrDefault("token","").toString();
        String str =  EasycvrApiUtil.onvifgotopresetApiconfig(easycvrPropertier.getAddress(), easycvrPropertier.getOnvifgotopresetApi(),channel,presettoken,httpCookie,token);
        return toOp(str);
    }

    @PostMapping(value = "/common/talkApiconfig")
    @ApiOperation(value = "语音喊话")
    @ApiImplicitParams({@ApiImplicitParam(name = "deviceid", value = "设备id", required = true),
            @ApiImplicitParam(name = "channelid", value = "通道id", required = true)})
    public RestResult talkApiconfig(@NotBlank String deviceid,String channelid)
    {
        Map<String,Object> map = EasycvrApiUtil.login(easycvrPropertier.getAddress(), easycvrPropertier.getLoginApi(), easycvrPropertier.getUsername(), easycvrPropertier.getPassword());
        HttpCookie httpCookie = (HttpCookie)map.getOrDefault("httpCookie","");
        String token = map.getOrDefault("token","").toString();
        String str =  EasycvrApiUtil.talkApiconfig(easycvrPropertier.getAddress(), easycvrPropertier.getTalkApi(),deviceid,channelid,httpCookie,token);
        return toOp(str);
    }

    @PostMapping(value = "/common/getsnapurlApiconfig")
    @ApiOperation(value = "获取通道快照地址")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "channel", value = "通道id", required = true)})
    public RestResult getsnapurlApiconfig(@NotBlank String channel)
    {
        Map<String,Object> map = EasycvrApiUtil.login(easycvrPropertier.getAddress(), easycvrPropertier.getLoginApi(), easycvrPropertier.getUsername(), easycvrPropertier.getPassword());
        HttpCookie httpCookie = (HttpCookie)map.getOrDefault("httpCookie","");
        String token = map.getOrDefault("token","").toString();
        String str =  EasycvrApiUtil.getsnapurlApiconfig(easycvrPropertier.getAddress(), easycvrPropertier.getGetsnapurlApi(),channel,httpCookie,token);
        return toOp(str);
    }

    @PostMapping(value = "/common/downloaddevicerecordApiconfig")
    @ApiOperation(value = "下载设备录像文件")
    @ApiImplicitParams({@ApiImplicitParam(name = "id", value = "通道id", required = true),
            @ApiImplicitParam(name = "filename", value = "文件名", required = true),
            @ApiImplicitParam(name = "duration", value = "持续时间", required = true),
            @ApiImplicitParam(name = "startTime", value = "开始时间", required = true),
            @ApiImplicitParam(name = "endTime", value = "结束时间", required = true)})
    public RestResult downloaddevicerecordApiconfig(@NotBlank String id,String filename,String duration,String startTime,String endTime)
    {
        Map<String,Object> map = EasycvrApiUtil.login(easycvrPropertier.getAddress(), easycvrPropertier.getLoginApi(), easycvrPropertier.getUsername(), easycvrPropertier.getPassword());
        HttpCookie httpCookie = (HttpCookie)map.getOrDefault("httpCookie","");
        String token = map.getOrDefault("token","").toString();
        String str =  EasycvrApiUtil.downloaddevicerecordApiconfig(easycvrPropertier.getAddress(), easycvrPropertier.getDownloaddevicerecordApi(),id,filename,duration,startTime,endTime,httpCookie,token);
        return toOp(str);
    }

}
