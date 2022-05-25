package com.gdctjt.backstage.testdetect.taskregister;

import com.gdctjt.backstage.core.service.IBackService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Date;
import java.util.List;

/**
 * app任务登记接口
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
public interface ITaskRegisterService  extends IBackService<TaskRegister>
{

	/**
	 * 列表
	 * @author zhangke
	 * @date 2022/4/1 14:35
	 * @param search 模糊查询
	 * @param projectName 工程名称
	 * @param trustDept 委托单位
	 * @param deptIds 组织机构
	 * @param trustDateStart 委托日期起
	 * @param trustDateEnd 委托日期止
	 * @param createBy 创建人
	 * @param pageable 分页
	 * @return Page<TaskRegister>
	 */
	Page<TaskRegister> listJson(String search, String projectName, String trustDept, String deptIds,
								Date trustDateStart, Date trustDateEnd, String createBy, Pageable pageable);

	/**
	 * 列表
	 * @author zhangke
	 * @date 2022/4/1 14:35
	 * @param projectName 工程名称
	 * @param trustDept 委托单位
	 * @param trustDate 委托日期
	 * @param pageable 分页
	 * @return Page<TaskRegister>
	 */
	Page<TaskRegister> listJson(String projectName, String trustDept, Date trustDate, Pageable pageable);

	/**
	 * 获取列表
	 * @author zhangke
	 * @param ids ids
	 * @date 2022/5/25 10:16
	 * @return List<TaskRegister>
	 */
	List<TaskRegister> findByIds(List<String> ids);
}
