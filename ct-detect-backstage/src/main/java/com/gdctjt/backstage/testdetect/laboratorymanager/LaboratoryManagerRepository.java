package com.gdctjt.backstage.testdetect.laboratorymanager;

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
public interface LaboratoryManagerRepository extends IBaseRepository<LaboratoryManager, String>
{
    /**
     * 列表查询
     * @author leiyunhong
     * @date 2023-02-20 13:51:27
     * @param deptName 实验室名称
     * @param location 所在地
     * @param deptIds 权限机构ids
     * @param delFlag 删除标识
     * @param pageable 分页信息
     */
    @Query(value = "select * from bs_laboratory_manager where del_flag = :delFlag and dept_id in :deptIds and " +
            "if(:deptName !=''&& :deptName is not null, dept_name like concat('%',:deptName,'%'),1=1) and " +
            "if(:type !=''&& :type is not null, type like concat('%',:type,'%'),1=1) and " +
            "if(:location !=''&& :location is not null, location like concat('%',:location,'%'),1=1) "
            , nativeQuery = true)
    Page<LaboratoryManager> findByDeptNameAndLocationAndDeptIdInAndDelFlag(@Param("deptName") String deptName, @Param("type") String type, @Param("location") String location,
                                                                           @Param("deptIds") List<String> deptIds, @Param("delFlag") String delFlag, Pageable pageable);

    /**
     * 查询实验室列表
     * @author leiyunhong
     * @date 2023-02-21 10:46:45
     * @param deptIds 有权限查看的机构ids
     * @param delFlag 删除标识
     */
    List<LaboratoryManager> findByDeptIdInAndDelFlagOrderByCreateDateDesc(List<String> deptIds, String delFlag);
    /**
     * 查询实验室列表
     * @author leiyunhong
     * @date 2023-02-21 10:46:45
     * @param deptIds 有权限查看的机构ids
     * @param delFlag 删除标识
     */
    @Query(value = "select * from bs_laboratory_manager where dept_id in :deptIds and del_flag = :delFlag and " + 
            "if(:deptName !=''&& :deptName is not null, dept_name like concat('%',:deptName,'%'),1=1) "
            , nativeQuery = true)
    List<LaboratoryManager> findByDeptIdInAndDeptNameContainingAndDelFlag(@Param("deptIds")List<String> deptIds, @Param("deptName")String deptName, @Param("delFlag")String delFlag);

    /**
     * 查询机构实验室数量
     * @author leiyunhong
     * @date 2023-03-07 16:27:06
     * @param deptId
     * @param yes
     */
    Integer countByDeptIdAndDelFlag(String deptId, String yes);

    Integer countByDeptIdAndIdNotAndDelFlag(String deptId, String id, String yes);

    /**
     * 数据看板-场所查询
     * @author leiyunhong
     * @date 2023-06-07 11:33:52
     * @param type 场所类型
     * @param deptIds 部门ids
     * @param delFlag 删除标识
     */
    @Query(value = "select * from bs_laboratory_manager where del_flag = :delFlag and dept_id in :deptIds and " +
            "type = :type and map_point is not null and map_point !='' "
            , nativeQuery = true)
    List<LaboratoryManager> findByTypeAndDeptIdInAndMapPointIsNotNullAndDelFlag(@Param("type") String type, @Param("deptIds") List<String> deptIds, @Param("delFlag") String delFlag);
}
