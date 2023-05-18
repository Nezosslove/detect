package com.gdctjt.backstage.sys.mobile.appdesk;


import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.gdctjt.backstage.core.enums.AppSystemTypeEnum;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.ZtreeEntity;
import com.gdctjt.core.service.BaseService;
import com.gdctjt.core.utils.Util;

import cn.hutool.core.util.StrUtil;

/**
 * app工作台
 * @author durenniu
 * @date 2019年7月31日
 */
@Service
public class AppDeskService extends BaseService<AppDesk> implements IAppDeskService{

	@Autowired
	private AppDeskRepository repository;

	@Override
	public List<ZtreeEntity> findAppDeskZtree(String appSystemType) {
		List<ZtreeEntity> listZtreeEntity = new ArrayList<>();
		listZtreeEntity.add(StrUtil.equals(appSystemType, AppSystemTypeEnum.MINA.getValue()) ? ZtreeEntity.getRoot("小程序工作台管理") : ZtreeEntity.getRoot("App工作台管理"));
		List<AppDesk> appDesks;
		if(Util.blank.isBlank(appSystemType))
		{
			appDesks = repository.findByDelFlag(Constant.operate.YES);
		}
		else
		{
			appDesks = this.repository.findByAppSystemType(appSystemType);
		}
		for (AppDesk appDesk : appDesks) {
			ZtreeEntity ztree = appDesk.toZtree();
			listZtreeEntity.add(ztree);
		}
		return listZtreeEntity;
	}

	@Override
	public void save(AppDesk appDesk) {
		this.repository.save(appDesk);
	}

	@Override
	public List<AppDesk> search(String userId, List<String> roleUserList, String appSystemType, Pageable pageable) {
		String condition = "";
		String userScope = "'%" + userId + "%'";
		String roleScope = "";
		String deptScope = "";
		for(String entity : roleUserList)
		{
			roleScope += " or roleIds like '%" + entity + "%'";
		}
		condition = "((user_ids like " + userScope + roleScope + deptScope + " or scope_type = '0' ) and del_flag = '1') and ";
		if(Util.blank.isNotBlank(appSystemType))
		{
			condition += "app_system_type = '" + appSystemType + "' and ";
		}
		Page<AppDesk> page= this.fuzzySearch("" , pageable , condition , null , null);
		List<AppDesk> list = page.getContent();
		return list;
	}

	@Override
	public List<AppDesk> findByParentIdOrId(String pid) {
		return this.repository.findByParentIdOrId(pid,pid);
	}

	@Override
	public List<AppDesk> findByParentIdsLike(String parentId)
	{
		return this.repository.findByParentIdsLike(parentId);
	}

	@Override
	public List<AppDesk> findByRoleIdLike(String roleId)
	{
		return this.repository.findByRoleIdLike(roleId);
	}

	@Override
	public List<AppDesk> findByScopeType(String scopeType)
	{
		return this.repository.findByScopeType(scopeType);
	}

	@Override
	public List<AppDesk> findByRoleIdLikeAndAppSystemType(String roleId, String appSystemType)
	{
		return this.repository.findByRoleIdLikeAndAppSystemType(roleId, appSystemType);
	}

	@Override
	public AppDesk findByName(String name) {
		return this.repository.findByNameAndDelFlag(name, Constant.operate.YES);
	}

	@Override
	public AppDesk findByCode(String code) {
		return this.repository.findByCodeAndDelFlag(code, Constant.operate.YES);
	}

	@Override
	public List<AppDesk> searchNoParentId(String userId, List<String> roleUserList, Pageable pageable) {
		String condition;
		String userScope = "'%" + userId + "%'";
		StringBuilder roleScope = new StringBuilder();
		String deptScope = "";
		for(String entity : roleUserList)
		{
			roleScope.append(" or role_ids like '%").append(entity).append("%'");
		}
		condition = "((user_ids like " + userScope + roleScope + deptScope + " or scope_type = '0' ) and del_flag = '1' and parent_id !='root' ) and ";
		Page<AppDesk> page= this.fuzzySearch("" , pageable , condition , null , null);
		return page.getContent();
	}

	@Override
	public Boolean validateName(String id, String name)
	{
		return this.validateUnique(id, "name", name);
	}

	@Override
	public Boolean validateCode(String id, String code)
	{
		return this.validateUnique(id, "code", code);
	}

	@Override
	public AppDesk findById(String id)
	{
		return repository.findByIdAndDelFlag(id, Constant.operate.YES);
	}

}
