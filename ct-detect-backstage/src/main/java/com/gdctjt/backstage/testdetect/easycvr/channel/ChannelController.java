package com.gdctjt.backstage.testdetect.easycvr.channel;

import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.core.util.EasycvrApiUtil;
import com.gdctjt.backstage.core.util.WvpApiUtil;
import com.gdctjt.backstage.properties.EasycvrPropertier;
import com.gdctjt.backstage.properties.WvpConfigPropertier;
import com.gdctjt.backstage.sys.bs.deptauthority.IDeptAuthorityService;
import com.gdctjt.backstage.testdetect.instrument.IInstrumentService;
import com.gdctjt.backstage.testdetect.instrument.Instrument;
import com.gdctjt.backstage.testdetect.laboratorymanager.ILaboratoryManagerService;
import com.gdctjt.backstage.testdetect.laboratorymanager.LaboratoryManager;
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
            gridPageInfo.setSort("createDate");
            gridPageInfo.setDirection(Constant.sortDirection.DESC);
        }
//        //获取用户可以查看的（下属）机构Id
//        List<String> rangDeptIdOriginList = deptAuthorityService.findByParentDeptIdIn(this.getDeptIds());
        Page<Channel> page = channelService.listJson(parentDeviceID,name, online, buildNativePageRequest(gridPageInfo));
        return toListExt(page,extMap);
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
        return toOpSuccess();
    }

    @PostMapping(value = "/remove")
    @ApiOperation(value = "删除")
    @ApiImplicitParams({@ApiImplicitParam(name = "ids", value = "ids", required = true)})
    public RestResult remove(@RequestBody @NotNull List<String> ids)
    {
        this.channelService.removeByIds(ids);
        return toOpSuccess();
    }

    @PostMapping(value = "/common/channelsconfig")
    @ApiOperation(value = "获取通道")
    public RestResult channelsconfig()
    {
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
            channel.setParentDeviceName(deviceName);
            channel.setId(channel.getChannelID());
            if(apiChannel.getOnline().equals("1"))
            {
                channel.setSnapUrl(easycvrPropertier.getAddress()+apiChannel.getSnapUrl());
            }

            channelList.add(channel);
        }
        channelRepository.saveAll(channelList);
        return toOp(channelList);
    }

    @PostMapping(value = "/common/channelstreamconfig")
    @ApiOperation(value = "直播")
    @ApiImplicitParams({@ApiImplicitParam(name = "deviceId", value = "设备管理id", required = true),
            @ApiImplicitParam(name = "channelId", value = "通道管理id", required = true)})
    public RestResult channelstreamconfig(@NotBlank String deviceId,String channelId)
    {
        Map<String,Object> map = EasycvrApiUtil.login(easycvrPropertier.getAddress(), easycvrPropertier.getLoginApi(), easycvrPropertier.getUsername(), easycvrPropertier.getPassword());
        HttpCookie httpCookie = (HttpCookie)map.getOrDefault("httpCookie","");
        String token = map.getOrDefault("token","").toString();
        EasycvrApiUtil.Channelstream channelstream =  EasycvrApiUtil.channelstreamconfig(easycvrPropertier.getAddress(), easycvrPropertier.getChannelstreamApi(),deviceId,channelId, httpCookie,token);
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
    @ApiImplicitParams({@ApiImplicitParam(name = "channelId", value = "通道id", required = true),@ApiImplicitParam(name = "date", value = "日期", required = true)})
    public RestResult querydailyApiconfig(@NotBlank String channelId,String date)
    {
        Map<String,Object> map = EasycvrApiUtil.login(easycvrPropertier.getAddress(), easycvrPropertier.getLoginApi(), easycvrPropertier.getUsername(), easycvrPropertier.getPassword());
        HttpCookie httpCookie = (HttpCookie)map.getOrDefault("httpCookie","");
        String token = map.getOrDefault("token","").toString();
        // 7.分组包含的下级分组和设备
        List<EasycvrApiUtil.Recording> recordingList = EasycvrApiUtil.querydailyApiconfig(easycvrPropertier.getAddress(), easycvrPropertier.getQuerydailyApi(),channelId,date,"0","20", httpCookie,token);
        for(EasycvrApiUtil.Recording recording:recordingList)
        {
            String etime = "";
            SimpleDateFormat sdfSimple = new SimpleDateFormat("yyyyMMddHHmmss");
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            try {
                Date date1 = sdfSimple.parse(recording.getStartAt());
                String startTime = sdf.format(date1);
                recording.setStartAt(startTime);
                Calendar calendar = Calendar.getInstance();
                calendar.setTime(date1);
                calendar.add(Calendar.SECOND,Integer.parseInt(recording.getDuration()));
                etime = sdfSimple.format(calendar.getTime());
            }catch (Exception e)
            {
                e.printStackTrace();
            }

            String url  = EasycvrApiUtil.playbackApiconfig(easycvrPropertier.getAddress(), easycvrPropertier.getPlaybackApi(),recording.getName(),recording.getDuration(),recording.getStartAt(),etime,channelId, httpCookie,token);
            recording.setUrl(url);
        }

        return toOp(recordingList);
    }



}
