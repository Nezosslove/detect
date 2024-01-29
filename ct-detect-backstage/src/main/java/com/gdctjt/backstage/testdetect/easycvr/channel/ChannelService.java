package com.gdctjt.backstage.testdetect.easycvr.channel;

import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.core.constants.Constant;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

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
        return channelRepository.findByParentDeviceIDAndNameAndOnlineAndDelFlag(parentDeviceID,name, online, Constant.operate.YES, pageable);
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
}
