package com.gdctjt.report.testdetect.businesstable.projectregister;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @author zhangke
 * @date 2022/4/1 14:26
 */
@Repository
public interface ProjectRegisterRepository extends IBaseRepository<ProjectRegister, String>
{

	/**
	 * 获取列表
	 * @author zhangke
	 * @param ids ids
	 * @date 2022/5/25 10:16
	 * @return List<TaskRegister>
	 */
	@Query(value = "select * from bs_project_register where id in :ids", nativeQuery = true)
	List<ProjectRegister> findByIds(@Param("ids") List<String> ids);
}
