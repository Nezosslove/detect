package com.gdctjt.backstage.testdetect.floorarea;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FloorAreaSettingRepository extends IBaseRepository<FloorAreaSetting, String>
{
    @Query(value = "select * from bs_floor_area_setting t1 left join bs_laboratory_manager t2 on t1.laboratory_manager_id = t2.id " +
            "where t1.del_flag = 1 and t2.dept_id in :deptIds and " +
            "if(:name !='' && :name is not null, t1.laboratory_manager_name like concat('%',:name,'%'), 1=1) ", nativeQuery = true)
    Page<FloorAreaSetting> listJson(@Param("name")String name, @Param("deptIds")List<String> deptIds, Pageable pageable);
    
    
    /**
     * @MethodName: findByLaboratoryManagerIdInAndDelFlag
     * @Description: 查询
     * @author durenniu
     * @param laboratoryManagerIdList
     * @param delFlag
     * @return List<FloorAreaSetting>
     * @date 2023-05-17 05:14:51
     */
    List<FloorAreaSetting> findByLaboratoryManagerIdInAndDelFlagOrderByCreateDateDesc(List<String> laboratoryManagerIdList, String delFlag);
    
}
