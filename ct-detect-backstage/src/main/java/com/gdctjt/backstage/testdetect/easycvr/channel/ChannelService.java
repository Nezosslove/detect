package com.gdctjt.backstage.testdetect.easycvr.channel;

import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.core.utils.Util;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 实验室信息管理 Service
 * @author leiyunhong
 * @date 2023-02-20 11:44:32
 */
@Service
@RequiredArgsConstructor
public class ChannelService extends BackService<Channel> implements IChannelService
{
    private final ChannelRepository channelRepository;
    @Override
    public Page<Channel> listJson(String parentDeviceID,String name, String online, Pageable pageable)
    {
    	String search = "";
		String condition = generateCondition(parentDeviceID, name, online);
		Page<Channel> page = fuzzySearch(search, pageable, condition, null, null);
        return page;
    }

	//生成查询条件
	private String generateCondition(String parentDeviceID, String name, String online)
	{
		StringBuilder condition = new StringBuilder();
		//查询条件：名称
		if (Util.blank.isNotBlank(name))
		{
			condition.append("name like '%").append(name.trim()).append("%' and ");
		}
		//查询条件：在线
		if (Util.blank.isNotBlank(online))
		{
			condition.append("online = '").append(online.trim()).append("' and ");
		}
		//查询条件：所属机构（会与用户能看到的部门的任务登记取交集）
		if (Util.blank.isNotBlank(parentDeviceID))
		{
			List<String> searchDeptIdList = Arrays.asList(parentDeviceID.split(Util.str.COMMA));
			String searchTaskRegisterIdStr = listConvertToString(searchDeptIdList);
			//高级搜索所属机构对应的任务登记Id
			condition.append("parentDeviceID IN ").append(searchTaskRegisterIdStr).append(" and ");
		}
//		condition.append(" ORDER BY parent_deviceid ASC");
		return condition.toString();
	}

	//集合平铺
	private String listConvertToString(List<String> list)
	{
		//每个字符串前后补”’“
		List<String> tmp = list.stream().map(s-> "'" + s + "'").collect(Collectors.toList());
		//把集合平铺前后补圆括号(如若为空返回空集合)
		String res = Util.blank.isNotBlank(tmp) ? tmp.stream().collect(Collectors.joining(",", "(", ")")) : "('')";
		return res;
	}

	@Override
	public List<Channel> findAllOrderByParentDeviceIdAsc()
	{
		return channelRepository.findAllOrderByParentDeviceIdAsc();
	}
	@Override
	public List<Channel> findByIdIn(List<String> idList)
	{
		return channelRepository.findByIdIn(idList);
	}
	@Override
	public List<Channel> findByIsField(String isField)
	{
		return channelRepository.findByIsFieldOrderByCreateDateDesc(isField);
	}
	@Override
	public List<Channel> findByMonitorObjectIdContainingOrderByNameAsc(String monitorObjectId)
	{
		return channelRepository.findByMonitorObjectIdContainingOrderByNameAsc(monitorObjectId);
	}

	@Override
	public List<Channel> findByIdInOrderByNameAsc(List<String> idList)
	{
		return channelRepository.findByIdInOrderByNameAsc(idList);
	}

	@Override
	public List<Channel> findByIsFieldOrderByNameAsc(String isField)
	{
		return channelRepository.findByIsFieldOrderByNameAsc(isField);
	}
}
