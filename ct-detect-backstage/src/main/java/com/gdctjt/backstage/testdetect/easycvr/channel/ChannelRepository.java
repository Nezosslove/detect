package com.gdctjt.backstage.testdetect.easycvr.channel;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 实验室信息管理 Repository
 * @author leiyunhong
 * @date 2023-02-20 11:45:39
 */
@Repository
public interface ChannelRepository extends IBaseRepository<Channel, String>
{
//    /**
//     * 列表查询
//     * @author qianxinghui
//     * @date 2023-01-23 13:51:27
//     * @param name 名称
//     * @param online 所在地
//     * @param delFlag 删除标识
//     * @param pageable 分页信息
//     */
//    @Query(value = "select * from bs_easycvr_channel where del_flag = :delFlag and " +
//			"if(:parentDeviceID is not null, parent_deviceid in (:parentDeviceID), 1=1) and " +
//            "if(:name !=''&& :name is not null, name like concat('%',:name,'%'),1=1) and " +
//            "if(:online !=''&& :online is not null, online like concat('%',:online,'%'),1=1) order by parent_deviceid , channelid"
//            , nativeQuery = true)
//    Page<Channel> findByParentDeviceIDInAndNameAndOnlineAndDelFlag(@Param("parentDeviceID") List<String> parentDeviceID,@Param("name") String name, @Param("online") String online,
//                                                                           @Param("delFlag") String delFlag, Pageable pageable);

	/**
	 * @author: xiaoqiang
	 * @date: 2024年1月26日 上午10:07:37
	 * @return List<Channel>
	 */
    @Query(value = "SELECT * FROM bs_easycvr_channel WHERE del_flag = '1' ORDER BY parent_deviceid ASC", nativeQuery = true)
	List<Channel> findAllOrderByParentDeviceIdAsc();

	/**
	 * @author: xiaoqiang
	 * @date: 2024年1月26日 下午1:54:39
	 * @param idList
	 * @return List<Channel>
	 */
	List<Channel> findByIdIn(List<String> idList);

	/**
	 * @author: xiaoqiang
	 * @date: 2024年1月26日 下午3:58:34
	 * @param isField
	 * @return List<Channel>
	 */
	List<Channel> findByIsFieldOrderByCreateDateDesc(String isField);

	/**
	 * @author: xiaoqiang
	 * @date: 2024年1月29日 上午9:54:10
	 * @param monitorObjectId
	 * @return List<Channel>
	 */
	List<Channel> findByMonitorObjectIdContainingOrderByNameAsc(String monitorObjectId);


	@Modifying
	@Transactional(readOnly = false)
	@Query("delete from Channel where id=:id")
	public void removeById(@Param("id") String id);

	/**
	 * @author: xiaoqiang
	 * @date: 2024年2月23日 上午9:32:31
	 * @param idList
	 * @return List<Channel>
	 */
	List<Channel> findByIdInOrderByNameAsc(List<String> idList);

	/**
	 * @author: xiaoqiang
	 * @date: 2024年2月26日 上午8:51:31
	 * @param isField
	 * @return List<Channel>
	 */
	List<Channel> findByIsFieldOrderByNameAsc(String isField);
}
