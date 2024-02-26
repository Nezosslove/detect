package com.gdctjt.backstage.testdetect.fieldplan;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.core.util.BaseUtils;
import com.gdctjt.backstage.sys.bs.dept.Dept;
import com.gdctjt.backstage.sys.bs.dept.IDeptService;
import com.gdctjt.backstage.testdetect.easycvr.channel.Channel;
import com.gdctjt.backstage.testdetect.easycvr.channel.IChannelService;
import com.gdctjt.backstage.testdetect.fieldplan.deptfield.FieldPlanDept;
import com.gdctjt.backstage.testdetect.fieldplan.deptfield.IFieldPlanDeptService;
import com.gdctjt.backstage.testdetect.fieldplan.fieldplanchannel.IFieldPlanChannelService;
import com.gdctjt.backstage.testdetect.videorecordermanager.VideoRecorderManager;
import com.gdctjt.backstage.testdetect.videorecordermanager.channelmanager.ChannelManager;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.GridPageInfo;
import com.gdctjt.core.model.RestPageResult;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.model.ZtreeEntity;
import com.gdctjt.core.utils.Util;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;

/**
 * 外业计划
 * @author xiaoqiang
 * @date 2023年5月12日
 */
@SuppressWarnings("rawtypes")
@Validated
@RestController
@RequestMapping("/testdetect/fieldplan")
@Api(value = "外业计划",tags = "外业计划")
public class FieldPlanController extends BackController<FieldPlan>
{
	@Autowired
	private IFieldPlanService fieldPlanService;
	@Autowired
	private IFieldPlanChannelService fieldPlanChannelService;
	@Autowired
	private IFieldPlanDeptService fieldDeptService;
	@Autowired
	private IChannelService channelService;
	@Autowired
	private IDeptService deptService;

    @PostMapping(value = "/listPage")
    @ApiOperation(value = "外业计划")
    @ApiImplicitParams({@ApiImplicitParam(name = "deptName", value = "部门名称"),
            @ApiImplicitParam(name = "name", value = "外检项目名称"),
            @ApiImplicitParam(name = "channelName", value = "外检项目名称"),
            @ApiImplicitParam(name = "createBy", value = "创建人")})
    public RestPageResult listPage(String name, String deptName, String channelName, String createBy, GridPageInfo gridPageInfo)
    {
        if(Util.blank.isBlank(gridPageInfo.getSort()))
        {
            gridPageInfo.setSort("createDate");
            gridPageInfo.setDirection(Constant.sortDirection.DESC);
        }
        //获取用户可以查看的（下属）机构Id
        List<String> rangDeptIdOriginList = getCurUserDeptAuthorityDeptId();
        Page<FieldPlan> page = fieldPlanService.listPage(rangDeptIdOriginList, name, deptName, channelName, createBy, buildPageRequest(gridPageInfo));
        Map<String, Object> map = new HashMap<String, Object>(1);
    	map.put("deptTree", getDeptAuthorityTree());
        return toListExt(page, map);
    }

    @PostMapping(value = "/add")
    @ApiOperation(value = "新增")
    public RestResult add()
    {
    	Map<String, Object> map = new HashMap<String, Object>(2);
    	map.put("deptTree", getDeptAuthorityTree());
//    	List<VideoRecorderManager> videoRecorderManagerList = videoRecorderManagerService.findIsOutMonitorListAndChannelManagerList(getCurUserDeptAuthorityDeptId());
//    	map.put("videoRecorderManagerList", toZtreeEntityList(videoRecorderManagerList));
    	List<Channel> channelList = channelService.findByIsField(Constant.entity.YES);
    	map.put("videoRecorderManagerList", channelList);
    	return toAddEditExt(new FieldPlan(), map);
    }

    @PostMapping(value = "/edit")
    @ApiOperation(value = "新增")
    @ApiImplicitParams({@ApiImplicitParam(name = "id", value = "id", required = true)})
    public RestResult edit(@NotBlank @RequestParam String id)
    {
    	FieldPlan fieldPlan = this.fieldPlanService.getOne(id);
    	List<String> channelIdList = fieldPlanChannelService.findChannelIdListByFieldPlanId(id);
    	fieldPlan.setChannelIdList(channelIdList);
    	List<FieldPlanDept> fieldPlanDeptList = fieldDeptService.findByFieldPlanId(id);
    	if (BaseUtils.blank.isNotBlank(fieldPlanDeptList))
		{
    		List<String> deptIdList = fieldPlanDeptList.stream().map(FieldPlanDept::getDeptId).collect(Collectors.toList());
    		String deptIds = CollectionUtil.join(deptIdList, ",");
    		fieldPlan.setDeptId(deptIds);
    		List<String> deptNameList = null;
    		List<Dept> deptList = deptService.findByDeptIdIn(deptIdList);
    		if (BaseUtils.blank.isNotBlank(deptList))
			{
    			deptNameList = new ArrayList<>(deptList.size());
    			Map<String, String> map = deptList.stream().collect(Collectors.toMap(Dept::getId, Dept::getName));
    			for (String deptId : deptIdList)
    			{
    				deptNameList.add(map.get(deptId));
    			}
			}
    		fieldPlan.setDeptName(CollectionUtil.join(deptNameList, ","));
		}
        Map<String, Object> map = new HashMap<String, Object>(2);
    	map.put("deptTree", getDeptAuthorityTree());
//    	List<VideoRecorderManager> videoRecorderManagerList = videoRecorderManagerService.findIsOutMonitorListAndChannelManagerList(getCurUserDeptAuthorityDeptId());
//    	map.put("videoRecorderManagerList", toZtreeEntityList(videoRecorderManagerList));
    	List<Channel> channelList = channelService.findByIsField(Constant.entity.YES);
    	map.put("videoRecorderManagerList", channelList);
        return toAddEditExt(fieldPlan, map);
    }

    @PostMapping(value = "/show")
    @ApiOperation(value = "查看")
    @ApiImplicitParams({@ApiImplicitParam(name = "id", value = "id", required = true)})
    public RestResult show(@NotBlank @RequestParam String id)
    {
    	FieldPlan fieldPlan = this.fieldPlanService.getOne(id);
    	List<String> channelIdList = fieldPlanChannelService.findChannelIdListByFieldPlanId(id);
    	fieldPlan.setChannelIdList(channelIdList);
    	List<FieldPlanDept> fieldPlanDeptList = fieldDeptService.findByFieldPlanId(id);
    	if (BaseUtils.blank.isNotBlank(fieldPlanDeptList))
		{
    		List<String> deptIdList = fieldPlanDeptList.stream().map(FieldPlanDept::getDeptId).collect(Collectors.toList());
    		String deptIds = CollectionUtil.join(deptIdList, ",");
    		fieldPlan.setDeptId(deptIds);
    		List<String> deptNameList = null;
    		List<Dept> deptList = deptService.findByDeptIdIn(deptIdList);
    		if (BaseUtils.blank.isNotBlank(deptList))
			{
    			deptNameList = new ArrayList<>(deptList.size());
    			Map<String, String> map = deptList.stream().collect(Collectors.toMap(Dept::getId, Dept::getName));
    			for (String deptId : deptIdList)
    			{
    				deptNameList.add(map.get(deptId));
    			}
			}
    		fieldPlan.setDeptName(CollectionUtil.join(deptNameList, ","));
		}
        Map<String, Object> map = new HashMap<String, Object>(2);
    	map.put("deptTree", getDeptAuthorityTree());
//    	List<VideoRecorderManager> videoRecorderManagerList = videoRecorderManagerService.findIsOutMonitorListAndChannelManagerList(getCurUserDeptAuthorityDeptId());
//    	map.put("videoRecorderManagerList", toZtreeEntityList(videoRecorderManagerList));
    	List<Channel> channelList = channelService.findByIsField(Constant.entity.YES);
    	map.put("videoRecorderManagerList", channelList);
        return toShowExt(fieldPlan, map);
    }
    
    @PostMapping(value = "/common/getChannelTree")
    @ApiOperation(value = "直播回放列表")
    @ApiImplicitParams({@ApiImplicitParam(name = "id", value = "id", required = true)})
    public RestResult channelList(@NotBlank @RequestParam String id)
    {
    	Map<String, Object> map = new HashMap<String, Object>(2);
    	FieldPlan fieldPlan = this.fieldPlanService.getOne(id);
    	List<String> channelIdList = fieldPlanChannelService.findChannelIdListByFieldPlanId(id);
    	fieldPlan.setChannelIdList(channelIdList);
    	List<Channel> channelList = channelService.findByIdInOrderByNameAsc(channelIdList);
        List<Channel> resultList = null;
        if (BaseUtils.blank.isNotBlank(channelList))
        {
        	resultList = new ArrayList<>(channelList.size());
        	List<Channel> onlineList = channelList.stream().filter(o->Constant.entity.YES.equals(o.getOnline())).collect(Collectors.toList());
        	if (BaseUtils.blank.isNotBlank(onlineList))
        	{        			
        		channelList.removeAll(onlineList);
        	}
        	resultList.addAll(onlineList);
        	resultList.addAll(channelList);
        }
        map.put("videoRecorderManagerList", resultList);
//    	List<ChannelManager> channelManagerList = channelManagerService.findByIdIn(channelIdList);
//    	if(CollectionUtil.isNotEmpty(channelList)) 
//    	{
//    		List<String> ids = channelManagerList.stream().map(ChannelManager::getVideoRecorderManagerId).collect(Collectors.toList());
//        	List<VideoRecorderManager> videoRecorderManagerList = videoRecorderManagerService.findByIdIn(ids);
//        	videoRecorderManagerList = getChannelTree(videoRecorderManagerList, channelManagerList);
//        	map.put("videoRecorderManagerList", videoRecorderManagerList);
//    	}
//    	else 
//    	{
//    		map.put("videoRecorderManagerList", new ArrayList<>());
//    	}
        return toShowExt(fieldPlan, map);
    }

    @PostMapping(value = "/save")
    @ApiOperation(value = "保存")
    public RestResult save(@Validated @RequestBody FieldPlan fieldPlan)
    {
    	List<String> channelIdList = fieldPlan.getChannelIdList();
    	if(CollectionUtil.isEmpty(channelIdList) && StrUtil.isNotEmpty(fieldPlan.getChannelId())) 
    	{
    		channelIdList = Arrays.asList(fieldPlan.getChannelId().split(","));
    	}
    	String deptId = fieldPlan.getDeptId();
    	fieldPlan = this.fieldPlanService.saveOrUpdate(fieldPlan);
    	fieldPlanChannelService.save(fieldPlan.getId(), channelIdList);
    	fieldDeptService.save(fieldPlan.getId(), Arrays.asList(deptId.split(",")));
        return toOp(fieldPlan);
    }

    
	@PostMapping(value = "/remove")
    @ApiOperation(value = "删除")
    @ApiImplicitParams({@ApiImplicitParam(name = "ids", value = "ids", required = true)})
    public RestResult remove(@RequestBody @NotNull List<String> ids)
    {
        boolean result = this.fieldPlanService.removeByIds(ids);
        if(result) 
        {
        	fieldPlanChannelService.removeByFieldPlanId(ids);
        }
        return result ? toOpSuccess() : toOpFailure();
    }
	
	private List<VideoRecorderManager> getChannelTree(List<VideoRecorderManager> videoRecorderManagerList, List<ChannelManager> channelManagerList)
	{
		if(CollectionUtil.isNotEmpty(videoRecorderManagerList)) 
		{
			videoRecorderManagerList = videoRecorderManagerList.stream().sorted(Comparator.comparing(VideoRecorderManager::getName)).collect(Collectors.toList());
			if(CollectionUtil.isNotEmpty(channelManagerList)) 
			{
				List<ChannelManager> subList = null;
				for (VideoRecorderManager videoRecorderManager : videoRecorderManagerList)
				{
					// 离线的录像机，显示灰色，并且不显示其下级通道列表
					if (Constant.entity.NO.equals(videoRecorderManager.getIsOnline()))
					{
						continue;
					}
					subList = channelManagerList.stream().filter(o -> videoRecorderManager.getId().equals(o.getVideoRecorderManagerId())).collect(Collectors.toList());
					if(CollectionUtil.isNotEmpty(subList)) 
					{
						subList = subList.stream().sorted(Comparator.comparing(ChannelManager::getChannelName)).collect(Collectors.toList());
					}
					videoRecorderManager.setChannelManagerList(subList);
				}
			}
		}
		return videoRecorderManagerList;
	}
	
	
	private List<ZtreeEntity> toZtreeEntityList(List<VideoRecorderManager> videoRecorderManagerList)
	{
		List<ZtreeEntity> list = new ArrayList<ZtreeEntity>();
		if(CollectionUtil.isNotEmpty(videoRecorderManagerList)) 
		{
			ZtreeEntity entity = null;
			List<ZtreeEntity> listSub = null;
			List<ChannelManager> channelManagerList = null;
			for (VideoRecorderManager videoRecorderManager : videoRecorderManagerList)
			{
				entity = videoRecorderManager.toZtree();
				channelManagerList = videoRecorderManager.getChannelManagerList();
				if(CollectionUtil.isNotEmpty(channelManagerList)) 
				{
					listSub = new ArrayList<ZtreeEntity>();
					for (ChannelManager channelManager : channelManagerList)
					{
						listSub.add(channelManager.toZtree());
					}
					entity.setChildren(listSub);
				}
				list.add(entity);
			}
		}
		return list;
	}
}
