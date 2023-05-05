package com.gdctjt.backstage.testdetect.projectregister;

import com.gdctjt.backstage.core.service.IBackService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * app项目登记接口
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
public interface IProjectRegisterService extends IBackService<ProjectRegister>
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
	Page<ProjectRegister> listJson(String search, String projectName, String trustDept, String searchDeptIds,
								   String trustDateStart, String trustDateEnd, String createBy, List<String> rangDeptIdList, Pageable pageable);

	/**
	 * 获取用户允许查看的项目登记id字符串
	 * @author liuxuxin
	 * @date 2023-02-15 11:17:54
	 * @param deptIds 部门ids
	 */
	String getProjectRegisterIdStrByDeptIds(List<String> deptIds);

	/**
	 * 查询项目注册分页列表
	 * @author yeguanhong
	 * @date 2022-08-30 10:09:49
	 * @param search 模糊搜索关键字
	 * @param rangDeptIdList 用户所在部门
	 * @param pageable 分页信息
	 */
	Page<ProjectRegister> listProjectRegister(String search, List<String> rangDeptIdList, Pageable pageable);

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
	Page<ProjectRegister> listJson(String projectName, String trustDept, String trustDate, Pageable pageable);

	/**
	 * 获取列表
	 * @author zhangke
	 * @param ids ids
	 * @date 2022/5/25 10:16
	 * @return List<TaskRegister>
	 */
	List<ProjectRegister> findByIds(List<String> ids);

	/**
	 * 保存（保存任务登记数据同时保存任务登记所属机构）
	 * @author houxiaohui
	 * @date 2022/6/9 9:19
	 * @param projectRegister	任务登记
	 * @return void
	 */
	void save(ProjectRegister projectRegister);

	/**
	 * 模糊搜索委托单位
	 * @author houxiaohui
	 * @date 2022/6/10 9:09
	 * @param trustDept	委托单位
	 * @return java.util.List<java.lang.String>
	 */
	List<String> searchTrustDept(String trustDept);


	void removeByTaskRegisterIds(String ids);

	/**
	 * 查询用户能查看的所有项目信息
	 * @author leiyunhong
	 * @date 2022-08-29 14:41:36
	 * @param  rangDeptIdList 用户所属部门s
	 */
	List<ProjectRegister> findAllByRangDeptIdList(List<String> rangDeptIdList);

	/**
	 * 根据项目id获取名称
	 * @author liuxuxin
	 * @date 2023-02-15 15:57:54
	 * @param id 项目id
	 */
    String getNameById(String id);

	/**
	 * 查询今年开始的项目
	 * @author: yekuncai
	 * @date: 2023/2/17 10:50
	 * @param year
	 * @return:
	 */
	List<ProjectRegister> findByYear(String year);
}
