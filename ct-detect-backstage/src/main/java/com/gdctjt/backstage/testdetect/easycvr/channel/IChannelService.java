package com.gdctjt.backstage.testdetect.easycvr.channel;

import com.gdctjt.backstage.core.service.IBackService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * 实验室信息管理接口
 * @author leiyunhong
 * @date 2023-02-20 11:43:01
 */
public interface IChannelService extends IBackService<Channel>
{
    /**
     * 实验室信息管理列表
     * @param name 名称
     * @param online 在线
     * @param deptIds 用户有权查看的组织机构ids
     * @param pageable 分页信息
     * @author leiyunhong
     * @date 2023-02-20 13:41:42
     */
    Page<Channel> listJson(String parentDeviceID,String name, String online, Pageable pageable);

	/**
	 * @author: xiaoqiang
	 * @date: 2024年1月26日 上午10:07:10
	 * @return List<Channel>
	 */
	List<Channel> findAllOrderByParentDeviceIdAsc();

	/**
	 * @author: xiaoqiang
	 * @date: 2024年1月26日 下午1:53:53
	 * @param idList
	 * @return List<Channel>
	 */
	List<Channel> findByIdIn(List<String> idList);

	/**
	 * @author: xiaoqiang
	 * @date: 2024年1月26日 下午3:57:55
	 * @param isField
	 * @return List<Channel>
	 */
	List<Channel> findByIsField(String isField);
	
	/**
	 * @author: xiaoqiang
	 * @date: 2024年1月26日 下午3:57:55
	 * @param isField
	 * @return List<Channel>
	 */
	List<Channel> findByIsFieldOrderByNameAsc(String isField);

	/**
	 * @author: xiaoqiang
	 * @date: 2024年1月29日 上午9:53:25
	 * @param monitorObjectId
	 * @return List<Channel>
	 */
	List<Channel> findByMonitorObjectIdContainingOrderByNameAsc(String monitorObjectId);

	/**
	 * @author: xiaoqiang
	 * @date: 2024年2月23日 上午9:31:42
	 * @param channelIdList
	 * @return List<Channel>
	 */
	List<Channel> findByIdInOrderByNameAsc(List<String> channelIdList);

}
