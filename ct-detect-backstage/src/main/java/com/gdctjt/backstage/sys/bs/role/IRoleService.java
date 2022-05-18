package com.gdctjt.backstage.sys.bs.role;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.gdctjt.backstage.core.service.IBackService;

/**
 * 角色接口
 * 
 * @author chenguang
 * @date 2019-06-25 14:23:11
 */
public interface IRoleService extends IBackService<Role>
{

	/**
	 * 获取角色树
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2020年9月26日下午1:19:20
	 *       </p>
	 * @return
	 * </p>
	 */
	Map<String, Object> getTree() throws Exception;

	/**
	 * 移除角色
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2019-08-16 10:51:50
	 *       </p>
	 * @param roleIds
	 *           </p>
	 */
	void removeById(List<String> roleIds);

	/**
	 * 根据部门Id统计角色
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2019-10-29 10:46:06
	 *       </p>
	 * @param allDeptIds
	 * @return
	 *         </p>
	 */
	int countByDeptIdIn(Set<String> allDeptIds);

	/**
	 * 查询所有角色
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2020-06-01 10:34:30
	 *       </p>
	 * @return
	 *         </p>
	 */
	List<Role> listRole();

	/**
	 * 按名称顺序获取角色列表
	 * @author houxiaohui
	 * @date 2022/5/18 14:35
	 * @return java.util.List<com.gdctjt.backstage.sys.bs.role.Role>
	 */
	List<Role> getAllRoleByNameAsc();

	/**
	 * 获取角色列表数据
	 * 
	 * @author chenguang
	 * @date 2021年7月4日上午11:58:54
	 * @param search
	 * @param pageable
	 * @return
	 */
	Page<Role> listJson(String search, String name, String createBy, String sort, String direction, Pageable pageable);

	/**
	 * 验证角色名称唯一性
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2020年9月30日下午6:47:29
	 *       </p>
	 * @param name
	 * @param id
	 * @return
	 * </p>
	 */
	Boolean validateName(String name, String id);

	/**
	 * 验证角色编码唯一性
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2020年11月29日下午12:15:00
	 *       </p>
	 * @param code
	 * @param id
	 * @return
	 * </p>
	 */
	Boolean validateCode(String code, String id);

	/**
	 * 查询
	 * 
	 * @author durenniu
	 * @date 2021-12-25 14:50:00
	 * @param roleIdList
	 * @return
	 */
	List<Role> findByRoleIds(List<String> roleIdList);

	/**
	 * 获取全部角色Id-名称的Map
	 * @author houxiaohui
	 * @date 2022/3/23 16:24
	 * @param roleIdList 角色Id列表
	 * @return java.util.Map<java.lang.String,java.lang.String>
	 */
	Map<String, String> getRoleIdAndNameMap(List<String> roleIdList);

	/**
	 * 获取模糊搜索数据
	 * @author houxiaohui
	 * @date 2022/3/24 9:25
	 * @param search 搜索词
	 * @param columnName 搜索字段
	 * @return java.util.List<com.gdctjt.backstage.sys.bs.role.Role>
	 */
	List<Role> getSearchData(String search, String condition, String extraCondition, String extraConditionDateName, String orderBy, List<String> columnName);

	/**
	 * 保存获取更新角色信息
	 * @author zhangke
	 * @date 2021/1/18 17:09
	 * @param role 角色参数
	 * @return Role
	 */
	Role save(Role role);
}
