package com.gdctjt.backstage.testdetect.laboratorymanager;

import com.gdctjt.backstage.core.service.IBackService;
import com.gdctjt.core.model.DictionaryData;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Map;

/**
 * 实验室信息管理接口
 * @author leiyunhong
 * @date 2023-02-20 11:43:01
 */
public interface ILaboratoryManagerService extends IBackService<LaboratoryManager>
{
    /**
     * 实验室信息管理列表
     * @param deptName 实验室名称
     * @param location 场所类型
     * @param location 实验室名称
     * @param deptIds 用户有权查看的组织机构ids
     * @param pageable 分页信息
     * @author leiyunhong
     * @date 2023-02-20 13:41:42
     */
    Page<LaboratoryManager> listJson(String deptName, String type, String location, List<String> deptIds, Pageable pageable);

    /**
     * 实验室下拉框列表
     * @author leiyunhong
     * @date 2023-02-21 10:40:23
     * @param deptIds 有权查看的实验室机构ids
     */
    List<DictionaryData> dictList(List<String> deptIds);

    /**
     * 是否存在实验室
     * @author leiyunhong
     * @date 2023-03-07 16:22:06
     * @param id 实验室id
     * @param deptId 部门id
     */
    boolean validateDeptId(String id, String deptId);

    /**
     * 根据id获取
     * @author liuxuxin
     * @date 2023-05-09 10:13:06
     */
    LaboratoryManager findById(String id);

    /**
     * 根据部门id查找
     * @author liuxuxin
     * @date 2023-05-09 10:12:52
     */
    List<LaboratoryManager> findByDeptIdIn(List<String> deptIds);
    
    /**
     * 看板展示-场所信息
     * @author leiyunhong
     * @date 2023-06-07 11:30:05
     * @param type 场所类型
     * @param deptIdList 部门ids
     */
    List<LaboratoryManager> getLaboratoryManager(String type, List<String> deptIdList);
    
    
    /**
     * 查询实验室列表
     * @author leiyunhong
     * @date 2023-02-21 10:46:45
     * @param deptIds 有权限查看的机构ids
     * @param deptName 名称
     */
    List<LaboratoryManager> findByDeptIdInAndDeptNameContaining(List<String> deptIds, String deptName);

}
