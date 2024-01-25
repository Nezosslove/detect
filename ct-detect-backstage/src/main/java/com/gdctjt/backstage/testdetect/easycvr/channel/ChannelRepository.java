package com.gdctjt.backstage.testdetect.easycvr.channel;

import com.gdctjt.backstage.testdetect.laboratorymanager.LaboratoryManager;
import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 实验室信息管理 Repository
 * @author leiyunhong
 * @date 2023-02-20 11:45:39
 */
@Repository
public interface ChannelRepository extends IBaseRepository<Channel, String>
{
    /**
     * 列表查询
     * @author qianxinghui
     * @date 2023-01-23 13:51:27
     * @param name 名称
     * @param online 所在地
     * @param delFlag 删除标识
     * @param pageable 分页信息
     */
    @Query(value = "select * from bs_easycvr_channel where del_flag = :delFlag and " +
            "if(:parentDeviceID !=''&& :parentDeviceID is not null, parent_deviceid =:parentDeviceID ,1=1) and " +
            "if(:name !=''&& :name is not null, name like concat('%',:name,'%'),1=1) and " +
            "if(:online !=''&& :online is not null, online like concat('%',:online,'%'),1=1) order by parent_deviceid , channelid"
            , nativeQuery = true)
    Page<Channel> findByParentDeviceIDAndNameAndOnlineAndDelFlag(@Param("parentDeviceID") String parentDeviceID,@Param("name") String name, @Param("online") String online,
                                                                           @Param("delFlag") String delFlag, Pageable pageable);
}
