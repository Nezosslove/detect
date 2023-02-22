package com.gdctjt.backstage.testdetect.monitormanager;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 监控设备管理 Repository
 * @author leiyunhong
 * @date 2023-02-21 10:08:45
 */
@Repository
public interface MonitorManagerRepository extends IBaseRepository<MonitorManager, String>
{
    /**
     * 列表查询
     * @author leiyunhong
     * @date 2023-02-21 10:33:54
     * @param deptName 实验室名称
     * @param name 设备名称
     * @param code 设备编码
     * @param location 设备连接地址
     * @param deptIds 有权查看机构ids
     * @param delFlag 删除标识
     * @param pageable 分页信息
     */
    @Query(value = "select * from bs_monitor_manager where del_flag = :delFlag and dept_id in :deptIds and " +
            "if(:deptName !=''&& :deptName is not null, dept_name like concat('%',:deptName,'%'),1=1) and " +
            "if(:name !=''&& :name is not null, name like concat('%',:name,'%'),1=1) and " +
            "if(:code !=''&& :code is not null, code like concat('%',:code,'%'),1=1) and " +
            "if(:location !=''&& :location is not null, location like concat('%',:location,'%'),1=1) "
            , nativeQuery = true)
    Page<MonitorManager> findByDeptNameAndNameAndCodeAndLocationAndDeptIdInAndDelFlag(@Param("deptName") String deptName, @Param("name") String name,
                                                                                      @Param("code") String code, @Param("location") String location,
                                                                                      @Param("deptIds") List<String> deptIds, @Param("delFlag") String delFlag, Pageable pageable);
}
