package com.gdctjt.backstage.testdetect.view;

import com.gdctjt.backstage.testdetect.taskregister.TaskRegister;
import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @author houxiaohui
 * @date 2022/8/16 13:40
 */
@Repository
public interface RecordReviewViewRepository extends IBaseRepository<RecordReviewView, String>
{

    @Query(value = "SELECT * FROM record_review_view where if(?2 !=''&& ?2 is not null, equipment_no like binary concat('%',?2,'%'),1=1) and if(?4 !=''&& ?4 is not null, record like binary concat('%',?4,'%'),1=1) and if(?5 !=''&& ?5 is not null, review like binary concat('%',?5,'%'),1=1) and if(?3 !=''&& ?3 is not null, user_names like binary concat('%',?3,'%'),1=1) and task_register_id in ?1 and if(?6 !=''&& ?6 is not null, detect_date >= ?6,1=1) and if(?7 !=''&& ?7 is not null, detect_date <= ?7,1=1) order by detect_date",
            countQuery = "SELECT * FROM record_review_view where if(?2 !=''&& ?2 is not null, equipment_no like binary concat('%',?2,'%'),1=1) and if(?4 !=''&& ?4 is not null, record like binary concat('%',?4,'%'),1=1) and if(?5 !=''&& ?5 is not null, review like binary concat('%',?5,'%'),1=1) and if(?3 !=''&& ?3 is not null, user_names like binary concat('%',?3,'%'),1=1) and task_register_id in ?1 and if(?6 !=''&& ?6 is not null, detect_date >= ?6,1=1) and if(?7 !=''&& ?7 is not null, detect_date <= ?7,1=1)", nativeQuery = true)
    Page<Object[]> findByHql(@Param("taskRegisterIdStr") List<String> taskRegisterIdStr, @Param("equipmentNo") String equipmentNo, @Param("userNames")String userNames, @Param("record")String record, @Param("review")String review, @Param("detectDateStart")String detectDateStart, @Param("detectDateEnd")String detectDateEnd, Pageable pageable);

    @Query(value = "SELECT * FROM record_review_view where if(?1 !=''&& ?1 is not null, project_name like binary concat('%',?1,'%'),1=1) and if(?2 !=''&& ?2 is not null, dept_name like binary concat('%',?2,'%'),1=1) and if(?3 !=''&& ?3 is not null, task_register_name like binary concat('%',?3,'%'),1=1) and if(?4 !=''&& ?4 is not null, table_name like binary concat('%',?4,'%'),1=1) and if(?5 !=''&& ?5 is not null, record_code like binary concat('%',?5,'%'),1=1) and if(?6 !=''&& ?6 is not null, detect_date >= ?6,1=1) and if(?7 !=''&& ?7 is not null, detect_date <= ?7,1=1) and if(?8 !=''&& ?8 is not null, equipment_no like binary concat('%',?8,'%'),1=1) and if(?9 !=''&& ?9 is not null, user_names like binary concat('%',?9,'%'),1=1)",
            countQuery = "SELECT * FROM record_review_view where if(?1 !=''&& ?1 is not null, project_name like binary concat('%',?1,'%'),1=1) and if(?2 !=''&& ?2 is not null, dept_name like binary concat('%',?2,'%'),1=1) and if(?3 !=''&& ?3 is not null, task_register_name like binary concat('%',?3,'%'),1=1) and if(?4 !=''&& ?4 is not null, table_name like binary concat('%',?4,'%'),1=1) and if(?5 !=''&& ?5 is not null, record_code like binary concat('%',?5,'%'),1=1) and if(?6 !=''&& ?6 is not null, detect_date >= ?6,1=1) and if(?7 !=''&& ?7 is not null, detect_date <= ?7,1=1) and if(?8 !=''&& ?8 is not null, equipment_no like binary concat('%',?8,'%'),1=1) and if(?9 !=''&& ?9 is not null, user_names like binary concat('%',?9,'%'),1=1)", nativeQuery = true)
    Page<Object[]> listRecordReviewTable(@Param("projectName") String projectName, @Param("deptName") String deptName, @Param("taskRegisterName") String taskRegisterName, @Param("tableName") String tableName, @Param("recordCode") String recordCode, @Param("detectDateStart") String detectDateStart, @Param("detectDateEnd") String detectDateEnd, @Param("equipmentNo") String equipmentNo, @Param("userNames") String userNames, Pageable pageable);

    RecordReviewView findByObjId(String objId);
}
