package com.gdctjt.backstage.testdetect.videorecordermanager.channelmanager;

import cn.hutool.core.date.DatePattern;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.core.util.BaseUtils;
import com.gdctjt.backstage.testdetect.instrument.IInstrumentService;
import com.gdctjt.backstage.testdetect.instrument.Instrument;
import com.gdctjt.backstage.testdetect.videorecordermanager.IVideoRecorderManagerService;
import com.gdctjt.backstage.testdetect.videorecordermanager.VideoRecorderManager;
import com.gdctjt.backstage.testdetect.videorecordermanager.monitoringobject.IMonitoringObjectService;
import com.gdctjt.backstage.testdetect.videorecordermanager.monitoringobject.MonitoringObject;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 录像机管理
 * @author xiaoqiang
 * @date 2023年5月12日
 */
@Validated
@RestController
@RequestMapping("/videorecordermanager/channelmanager")
@Api(value = "通道管理",tags = "通道管理")
public class ChannelManagerController extends BackController<ChannelManager>
{
	@Autowired
	private IChannelManagerService channelManagerService;
	@Autowired
	private IInstrumentService instrumentService;
	@Autowired
	private IMonitoringObjectService monitoringObjectService;
	@Autowired
	private IVideoRecorderManagerService videoRecorderManagerService;

    @PostMapping(value = "/list")
    @ApiOperation(value = "通道管理列表")
    @ApiImplicitParams({@ApiImplicitParam(name = "videoRecorderManagerId", value = "录像机管理id")})
    public RestResult list(@NotBlank String videoRecorderManagerId)
    {
    	List<ChannelManager> channelManagerList = channelManagerService.findByVideoRecorderManagerId(videoRecorderManagerId);
    	if (Util.blank.isNotBlank(channelManagerList))
		{
    		channelManagerList = channelManagerList.stream().sorted(Comparator.comparing(ChannelManager::getChannelCode)).collect(Collectors.toList());
    		List<String> videoRecorderManagerIdList = channelManagerList.stream().map(ChannelManager::getVideoRecorderManagerId).collect(Collectors.toList());
    		List<VideoRecorderManager> videoRecorderManagerList = videoRecorderManagerService.findByIdIn(videoRecorderManagerIdList);
    		Map<String, VideoRecorderManager> videoMap = videoRecorderManagerList.stream().collect(Collectors.toMap(VideoRecorderManager::getId, Function.identity()));
    		List<String> channelManagerIdList = channelManagerList.stream().map(ChannelManager::getId).collect(Collectors.toList());
    		List<MonitoringObject> monitoringObjectList = monitoringObjectService.findByChannelManagerIdIn(channelManagerIdList);
    		for (ChannelManager channelManager : channelManagerList)
    		{
    			String instrumentName = "";
    			if (Util.blank.isNotBlank(monitoringObjectList))
    			{
    				Map<String, List<MonitoringObject>> map = monitoringObjectList.stream().collect(Collectors.groupingBy(MonitoringObject::getChannelManagerId));
    				if (map.containsKey(channelManager.getId()))
    				{
    					instrumentName = map.get(channelManager.getId()).stream().map(MonitoringObject::getInstrumentName).collect(Collectors.joining("，"));
    				}
    			}
    			channelManager.setInstrumentName(instrumentName);
    			VideoRecorderManager videoRecorderManager = videoMap.get(channelManager.getVideoRecorderManagerId());
    			channelManager.setCodeStream(videoRecorderManager.getCodeStream());
    			channelManager.setDevicePort(videoRecorderManager.getDevicePort());
    			channelManager.setIp(videoRecorderManager.getIp());
    			channelManager.setPassword(videoRecorderManager.getPassword());
    			channelManager.setPort(videoRecorderManager.getPort());
    			channelManager.setRtspPort(videoRecorderManager.getRtspPort());
    			channelManager.setUserName(videoRecorderManager.getUserName());
    		}
		}
    	Map<String, Object> extMap = new HashMap<String, Object>(1);
    	extMap.put("videoRecorderManagerId", videoRecorderManagerId);
        return toListExt(channelManagerList, extMap);
    }

    @PostMapping(value = "/add")
    @ApiOperation(value = "新增")
    @ApiImplicitParams({@ApiImplicitParam(name = "videoRecorderManagerId", value = "录像机管理id")})
    public RestResult add(@NotBlank String videoRecorderManagerId)
    {
    	Map<String, Object> map = new HashMap<String, Object>(1);
    	List<String> deptIdList = getCurUserDeptAuthorityDeptId();
    	List<Instrument> instructionList = instrumentService.findByDeptIdInOrderByCodeAsc(deptIdList);
    	map.put("monitoringList", instructionList);
    	ChannelManager channelManager = new ChannelManager();
    	channelManager.setVideoRecorderManagerId(videoRecorderManagerId);
        return toAddEditExt(channelManager, map);
    }

    @PostMapping(value = "/edit")
    @ApiOperation(value = "新增")
    @ApiImplicitParams({@ApiImplicitParam(name = "id", value = "id", required = true)})
    public RestResult edit(@NotBlank @RequestParam String id)
    {
    	ChannelManager channelManager = this.channelManagerService.getOne(id);
    	List<MonitoringObject> list = monitoringObjectService.findByChannelManagerIdIn(Arrays.asList(channelManager.getId()));
    	if (Util.blank.isNotBlank(list))
		{
			List<String> instrumentIdList = list.stream().map(MonitoringObject::getInstrumentId).collect(Collectors.toList());
			channelManager.setInstrumentIdList(instrumentIdList);
		}
    	Map<String, Object> map = new HashMap<String, Object>(1);
    	List<String> deptIdList = getCurUserDeptAuthorityDeptId();
    	List<Instrument> instructionList = instrumentService.findByDeptIdInOrderByCodeAsc(deptIdList);
    	map.put("monitoringList", instructionList);
        return toAddEditExt(channelManager, map);
    }

    @PostMapping(value = "/show")
    @ApiOperation(value = "查看")
    @ApiImplicitParams({@ApiImplicitParam(name = "id", value = "id", required = true)})
    public RestResult show(@NotBlank @RequestParam String id)
    {
    	ChannelManager channelManager = this.channelManagerService.getOne(id);
    	List<MonitoringObject> list = monitoringObjectService.findByChannelManagerIdIn(Arrays.asList(channelManager.getId()));
    	if (Util.blank.isNotBlank(list))
		{
			List<String> instrumentIdList = list.stream().map(MonitoringObject::getInstrumentId).collect(Collectors.toList());
			channelManager.setInstrumentIdList(instrumentIdList);
		}
    	Map<String, Object> map = new HashMap<String, Object>(1);
    	List<String> deptIdList = getCurUserDeptAuthorityDeptId();
    	List<Instrument> instructionList = instrumentService.findByDeptIdInOrderByCodeAsc(deptIdList);
    	map.put("monitoringList", instructionList);
        return toShowExt(channelManager, map);
    }

    @PostMapping(value = "/save")
    @ApiOperation(value = "保存")
    public RestResult save(@Validated @RequestBody ChannelManager channelManager)
    {
    	channelManagerService.save(channelManager);
        return toOpSuccess();
    }

    @PostMapping(value = "/remove")
    @ApiOperation(value = "删除")
    @ApiImplicitParams({@ApiImplicitParam(name = "ids", value = "ids", required = true)})
    public RestResult remove(@RequestBody @NotNull List<String> ids)
    {
        this.channelManagerService.removeChannelManagerByIdList(ids);
        return toOpSuccess();
    }
    
	@PostMapping(value = "/common/live")
	@ApiOperation(value = "直播")
	@ApiImplicitParams({@ApiImplicitParam(name = "id", value = "通道管理id", required = true)})
	public RestResult live(@NotBlank String id)
	{
	String videoUrl = channelManagerService.live(id);
	   return toOp(videoUrl);
	}

	@PostMapping(value = "/common/playback")
	@ApiOperation(value = "回放")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "id", value = "通道管理id", required = true),
			@ApiImplicitParam(name = "startDate", value = "开始时间"),
			@ApiImplicitParam(name = "endDate", value = "结束时间")
	})
	public RestResult playback(@NotBlank String id, String startDate, String endDate)
	{
		LocalDateTime endTime;
		if (BaseUtils.blank.isNotBlank(endDate))
		{
			endTime = LocalDateTime.parse(endDate, DatePattern.NORM_DATETIME_FORMATTER);
		}
		else
		{
			endTime = LocalDateTime.now();
		}
		LocalDateTime startTime;
		if (BaseUtils.blank.isNotBlank(endDate))
		{
			startTime = LocalDateTime.parse(startDate, DatePattern.NORM_DATETIME_FORMATTER);
		}
		else
		{
			startTime = endTime.plusHours(-24);
		}
		String videoUrl = channelManagerService.playback(id, getUserId(), startTime, endTime);
		return toOp(videoUrl);
	}

	@PostMapping(value = "/common/backList")
	@ApiOperation(value = "回放文件列表")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "id", value = "通道管理id", required = true)
	})
	public RestResult backList(@NotBlank String id, @NotBlank String startDate, @NotBlank String stopDate)
	{
		return channelManagerService.backList(id, startDate, stopDate);
	}

	@PostMapping(value = "/common/ptzControl")
	@ApiOperation(value = "云台控制")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "id", value = "通道管理id", required = true),
			@ApiImplicitParam(name = "command", value = "控制指令", required = true),
			@ApiImplicitParam(name = "stop", value = "云台停止动作或开始动作：0-开始；1-停止", required = true)
	})
	public RestResult ptzControl(@NotBlank String id, @NotBlank String command, @NotBlank String stop)
	{
		return channelManagerService.ptzControl(id, command, stop);
	}

	@PostMapping(value = "/common/getPic")
	@ApiOperation(value = "抓拍图片")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "id", value = "通道管理id", required = true)
	})
	public Object getPic(@NotBlank String id)
	{
		return channelManagerService.getPic(id);
	}
}
