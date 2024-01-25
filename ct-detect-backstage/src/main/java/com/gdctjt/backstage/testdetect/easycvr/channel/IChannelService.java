package com.gdctjt.backstage.testdetect.easycvr.channel;

import com.gdctjt.backstage.core.service.IBackService;
import com.gdctjt.backstage.testdetect.laboratorymanager.LaboratoryManager;
import com.gdctjt.core.model.DictionaryData;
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

}
