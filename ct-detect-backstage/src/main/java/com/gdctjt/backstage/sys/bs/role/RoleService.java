package com.gdctjt.backstage.sys.bs.role;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.gdctjt.backstage.core.commandLinerunner.init.SecurityResourceInit;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.service.BaseService;
import cn.hutool.core.util.StrUtil;

/**
 * 角色service
 * 
 * @author chenguang
 * @date 2019-06-25 14:25:43
 */
@Service
public class RoleService extends BaseService<Role> implements IRoleService
{

	@Autowired
	private RoleRepository roleRepository;
	@Autowired
	private SecurityResourceInit securityResourceInit;

	@Override
	public Map<String, Object> getTree() throws Exception
	{
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("list", roleRepository.findByDelFlagOrderBySortOrderAsc(Constant.operate.YES));
		return map;
	}

	@Override
	public Boolean validateName(String name, String id)
	{
		Integer count = 0;
		if (StrUtil.isBlank(id))
		{ // 新增
			count = roleRepository.countByNameAndDelFlag(name, Constant.operate.YES);
		}
		else
		{ // 更新
			count = roleRepository.countByNameAndIdNotAndDelFlag(name, id, Constant.operate.YES);
		}
		return count == 0;
	}

	@Override
	public Boolean validateCode(String code, String id)
	{
		Integer count = 0;
		if (StrUtil.isBlank(id))
		{ // 新增
			count = roleRepository.countByCodeAndDelFlag(code, Constant.operate.YES);
		}
		else
		{ // 更新
			count = roleRepository.countByCodeAndIdNotAndDelFlag(code, id, Constant.operate.YES);
		}
		return count == 0;
	}

	@Override
	public void removeById(String id)
	{
		securityResourceInit.removeRolePermit(id);
		String delFlag = Constant.operate.YES;
		roleRepository.removeById(delFlag, id);
	}

	@Override
	public int countByDeptIdIn(Set<String> allDeptIds)
	{
		// return roleRepository.countByDelFlagAndDeptIdIn(Constant.YES,allDeptIds);
		return 1;
	}

	@Override
	public List<Role> listRole()
	{
		return roleRepository.findByDelFlagOrderBySortOrderAsc(Constant.operate.YES);
	}

	@Override
	public Page<Role> listJson(String search, Pageable buildPageRequest)
	{
		String delFlag = Constant.operate.YES;
		return roleRepository.findByDelFlag(delFlag, buildPageRequest);
	}

	@Override
	public List<Role> findByRoleIds(List<String> roleIdList)
	{
		return this.roleRepository.findByIdInAndDelFlag(roleIdList, Constant.operate.YES);
	}

	@Override
	public Map<String, String> getRoleIdAndNameMap()
	{
		List<Role> roleList = roleRepository.findByDelFlagOrderBySortOrderAsc(Constant.operate.YES);
		Map<String, String> map = roleList.stream().collect(Collectors.toMap(Role::getId, Role::getName));
		return map;
	}
}
