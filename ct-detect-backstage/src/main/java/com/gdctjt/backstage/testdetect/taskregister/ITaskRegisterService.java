package com.gdctjt.backstage.testdetect.taskregister;

import com.gdctjt.backstage.core.service.IBackService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * app任务登记接口
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
public interface ITaskRegisterService extends IBackService<TaskRegister>
{

	/**
	 * 列表
	 * @author zhangke
	 * @date 2022/4/1 14:35
	 * @param search 模糊查询
	 * @param projectName 工程名称
	 * @param trustDept 委托单位
	 * @param searchDeptIds 所属机构
	 * @param trustDateStart 委托日期起
	 * @param trustDateEnd 委托日期止
	 * @param createBy 创建人
	 * @param rangDeptIdList 用户所在部门
	 * @param pageable 分页
	 * @return Page<TaskRegister>
	 */
	Page<TaskRegister> listJson(String search, String projectName, String trustDept, String searchDeptIds,
								String trustDateStart, String trustDateEnd, String createBy, List<String> rangDeptIdList, Pageable pageable);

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
	Page<TaskRegister> listJson(String projectName, String trustDept, String trustDate, Pageable pageable);

	/**
	 * 获取列表
	 * @author zhangke
	 * @param ids ids
	 * @date 2022/5/25 10:16
	 * @return List<TaskRegister>
	 */
	List<TaskRegister> findByIds(List<String> ids);

	/**
	 * 保存（保存任务登记数据同时保存任务登记所属机构）
	 * @author houxiaohui
	 * @date 2022/6/9 9:19
	 * @param taskRegister	任务登记
	 * @return void
	 */
	void save(TaskRegister taskRegister);

	/**
	 * 模糊搜索委托单位
	 * @author houxiaohui
	 * @date 2022/6/10 9:09
	 * @param trustDept	委托单位
	 * @return java.util.List<java.lang.String>
	 */
	List<String> searchTrustDept(String trustDept);


	void removeByTaskRegisterIds(String ids);
}
