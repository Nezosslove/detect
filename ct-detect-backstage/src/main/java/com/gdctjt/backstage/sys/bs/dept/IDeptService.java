package com.gdctjt.backstage.sys.bs.dept;

import java.util.List;
import java.util.Map;

import com.gdctjt.backstage.core.service.IBackService;

/**
 * 部门接口
 * @author chenguang
 * @date 2021年7月2日下午2:13:23
 */
public interface IDeptService extends IBackService<Dept> 
{

	/**
	 * 获取部门树
	 * @author chenguang </p>
	 * @date 2020年9月26日下午1:19:20</p>
	 * @return</p>
	 */
	Map<String, Object> getTree(String deptIds);

	/**
	 * 移除部门
	 * @author chenguang </p>
	 * @date 2019-08-16 10:51:50 </p>
	 * @param id </p>
	 */
	void removeById(String id);

	/**
	 * 查询所有部门
	 * @author chenguang </p>
	 * @date 2020-06-01 10:34:30 </p>
	 * @return </p>
	 */
	List<Dept> listDept();

	/**
	 * 验证部门名称唯一性
	 * @author chenguang </p>
	 * @date 2020年11月29日下午12:15:00</p>
	 * @param name
	 * @param id
	 * @return</p>
	 */
	Boolean validateName(String name, String id);

	/**
	 * 根据父节点id查询下面的所有子节点部门id
	 * @author chenguang
	 * @date 2021年7月12日上午10:46:27
	 * @param deptId
	 * @return
	 */
	List<String> findByParentId(String deptId);

	/**
	 * 用户树
	 * @author durenniu
	 * @date 2021-12-25 14:43:24
	 * @param userIds
	 * @return
	 */
	Map<String, Object> getUserTree(String userIds);

	/**
	 * 获取启用的用户树
	 * @author leiyunhong
	 * @date 2023-02-23 16:23:51
	 * @param userIds
	 */
	Map<String, Object> getEnableUserTree(String userIds);

	/**
	 * 获取部门信息
	 * @author houxiaohui
	 * @date 2022/3/23 11:44
	 * @param id	
	 * @return com.gdctjt.backstage.sys.bs.dept.Dept
	 */
	Dept getDept(String id);

	/**
	 * 获取模糊搜索数据
	 * @author houxiaohui
	 * @date 2022/3/24 9:25
	 * @param search 搜索词
	 * @param columnName 搜索字段
	 * @return java.util.List<com.gdctjt.backstage.sys.bs.dept.Dept>
	 */
	List<Dept> getSearchData(String search, String condition, String extraCondition, String extraConditionDateName, String orderBy, List<String> columnName);

	/**
	 * 获取全部部门Id-名称的Map
	 * @author houxiaohui
	 * @date 2022/3/24 9:43
	 * @return java.util.Map<java.lang.String,java.lang.String>
	 */
	Map<String, String> getDeptIdAndNameMap(List<String> deptIdList);

	Map<String, String> getNameAndDeptIdMap(List<String> deptNameList);

	/**
	 * 获取指定部门信息
	 * @author houxiaohui
	 * @date 2022/3/25 14:34
	 * @param deptIdList	部门Id列表
	 * @return java.util.List<com.gdctjt.backstage.sys.bs.dept.Dept>
	 */
	List<Dept> findByDeptIdIn(List<String> deptIdList);

	/**
	 * 根据Id获取信息
	 * @author houxiaohui
	 * @date 2022/3/30 15:46
	 * @param id
	 * @return com.gdctjt.backstage.sys.bs.dept.Dept
	 */
	Dept findById(String id);


	/**
	 * 获取所有子节点Id
	 * @author houxiaohui
	 * @date 2022/3/30 15:54
	 * @param idList
	 * @return java.util.List<java.lang.String>
	 */
	List<String> getAllSubId(List<String> idList);

	/**
	 * 根据部门名称查询
	 * @author liuxuxin
	 * @date 2023-02-20 11:05:54
	 * @param deptName 部门名称
	 */
	List<String> findIdListByNameLike(String deptName);

	/**
	 * 获取部门名称
	 * @author liuxuxin
	 * @date 2023-02-20 15:10:38
	 * @param id
	 */
    String getNameById(String id);
}
