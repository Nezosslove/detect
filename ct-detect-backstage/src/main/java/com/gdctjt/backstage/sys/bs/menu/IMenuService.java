package com.gdctjt.backstage.sys.bs.menu;

import java.util.List;
import java.util.Map;

import com.gdctjt.backstage.core.service.IBackService;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.model.ZtreeEntity;

/**
 * 菜单接口
 * @author chenguang
 * @date 2019-06-25 14:15:13
 */
public interface IMenuService extends IBackService<Menu>
{

	/**
	 * 获取菜单列表
	 * @author chenguang </p>
	 * @date 2019-07-22 11:25:06 </p>
	 * @return </p>
	 */
	Map<String, Object>listMenu();

	/**
	 * 动态获取路由
	 * @author chenguang </p>
	 * @date 2020年11月26日下午2:55:05</p>
	 * @param code 系统编码
	 * @return</p>
	 */
	RestResult<?> getRoute(String code, List<String> roleIds);

	/**
	 * 获取一层路由
	 * @author chenguang </p>
	 * @date 2020年11月26日下午2:55:05</p>
	 * @return</p>
	 */
	RestResult<?> getOneRoute(String code,List<String> roleIds);

	/**
	 * 查询所有有效菜单
	 * @author chenguang </p>
	 * @date 2019-10-03 18:25:46 </p>
	 * @return </p>
	 */
	List<Menu> listEffectiveMenu();

	/**
	 * 根据菜单Id查询所有子菜单Id
	 * @author chenguang </p>
	 * @date 2019-10-29 14:43:20 </p>
	 * @param id
	 * @return </p>
	 */
	List<String> findByParentIdContaining(String id);

	/**
	 * 根据菜单Id列表删除菜单
	 * @author chenguang </p>
	 * @date 2019-10-29 14:56:50 </p>
	 * @param listMenuId </p>
	 */
	void removeByMenuIds(List<String> listMenuId);

	/**
	 * 根据id查询菜单
	 * @author chenguang </p>
	 * @date 2020-06-01 08:26:43 </p>
	 * @param id
	 * @return </p>
	 */
	Menu findById(String id);

	/**
	 * 验证菜单编码唯一性
	 * @author chenguang
	 * @date 2020年9月21日下午9:08:38
	 * @param code
	 * @param id
	 * @return
	 */
	boolean validateCode(String code, String id, String type);

	/**
	 * 获取菜单数据(树形信息)
	 * @author chenguang </p>
	 * @date 2020年11月19日下午2:15:32</p>
	 * @return</p>
	 */
	List<ZtreeEntity> getTree() throws Exception;

	/**
	 * 删除菜单
	 * @author chenguang </p>
	 * @date 2020年12月3日下午1:58:06</p>
	 * @param id</p>
	 */
	void removeMenu(String id, IMenuService menuService);
	
	/**
	 * 保存并更新菜单
	 * @author durenniu
	 * @date 2021-12-03 10:33:51
	 * @param menu
	 */
	Menu saveOrUpdateMenu(Menu menu);

	/**
	 * 根据类型查询菜单
	 * @author chenguang
	 * @date 2021年6月30日上午11:50:58
	 * @param code
	 * @return
	 */
	List<Menu> findByType(String code);

	/**
	 * 清空部分按钮数据(当数据字典中的按钮数据被删除时调用)
	 * @author chenguang
	 * @date 2021年6月30日下午1:51:32
	 * @param collect
	 */
	void clearBtn(List<String> collect);

}
