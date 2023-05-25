package com.gdctjt.backstage.testdetect.floorarea;

import com.gdctjt.backstage.core.service.IBackService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IFloorAreaSettingService extends IBackService<FloorAreaSetting>
{
    /**
     * 列表
     * @param name 名称
     * @param deptIds 用户有权查看的组织机构ids
     * @param pageable 分页信息
     * @author leiyunhong
     * @date 2023-02-20 13:41:42
     */
    Page<FloorAreaSetting> listJson(String name, List<String> deptIds, Pageable pageable);
    
    /**
     * @MethodName: findByLaboratoryManagerId
     * @Description: TODO
     * @author durenniu
     * @param laboratoryManagerIdList
     * @return List<FloorAreaSetting>
     * @date 2023-05-17 05:15:24
     */
    List<FloorAreaSetting> findByLaboratoryManagerId(List<String> laboratoryManagerIdList);
}
