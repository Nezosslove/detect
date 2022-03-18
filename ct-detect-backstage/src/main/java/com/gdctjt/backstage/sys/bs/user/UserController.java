package com.gdctjt.backstage.sys.bs.user;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.sys.bs.dept.Dept;
import com.gdctjt.backstage.sys.bs.dept.IDeptService;
import com.gdctjt.backstage.sys.bs.userdept.IUserDeptService;
import com.gdctjt.backstage.sys.bs.userdept.UserDept;
import com.gdctjt.backstage.sys.bs.userrole.IUserRoleService;
import com.gdctjt.core.model.GridPageInfo;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.model.ZtreeEntity;
import com.gdctjt.core.utils.TreeUtil;
import com.gdctjt.core.utils.Util;

import cn.hutool.core.collection.CollectionUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 用户 controller
 * 
 * @author chenguang
 * @date 2019-07-08 09:01:35
 */
@RestController
@RequestMapping("/sys/bs/user")
@Api(tags = { "用户模块" })
public class UserController extends BackController<User>
{
	@Autowired
	private IUserService userService;
	@Autowired
	private IUserRoleService userRoleService;
	@Autowired
	private IUserDeptService userDeptService;
	@Autowired
	private IDeptService deptService;

	@SuppressWarnings("deprecation")
	@PostMapping(value = "list")
	@ApiOperation(value = "获取用户列表数据.")
	public RestResult<Map<String, Object>> list(String deptId, GridPageInfo gridPageInfo)
	{
		Map<String, Object> map = new HashMap<String, Object>();
		map.putAll(redisDictionaryUtil.getDictionaryMap(Arrays.asList("accountStatus")));
		Page<User> page = userService.listJson(deptId, buildPageRequest(gridPageInfo));
		return toListPage(page, map, true);
	}

	@PostMapping(value = "getDeptTree")
	@ApiOperation(value = "获取部门树.")
	public RestResult<Map<String, Object>> getTree(String deptIds) throws Exception
	{
		Map<String, Object> map = this.deptService.getTree(deptIds);
		return RestResult.ok(map);
	}

	@PostMapping("userMsg")
	@ApiOperation(value = "获取用户个人信息.")
	public RestResult<Map<String, Object>> userMsg()
	{
		Map<String, Object> map = new HashMap<String, Object>();
		User user = userService.getOne(getUserId());
		List<UserDept> userDepts = userDeptService.findByUserId(user.getId());
		String deptId = "";
		String deptName = "";
		if (CollectionUtil.isNotEmpty(userDepts))
		{
			deptId = userDepts.get(0).getDeptId();
			Dept dept = deptService.getOne(deptId);
			deptName = Objects.isNull(dept) ? "" : dept.getName();
		}
		map.put("userId", getUserId());
		map.put("deptId", deptId);
		map.put("deptName", deptName);
		map.put("loginName", user.getLoginname());
		map.put("username", user.getUsername());
		map.put("avatar", user.getAvatar());
		map.put("roles", getUserRole());
		return RestResult.ok(map);
	}

	@PostMapping("resetPwd")
	@ApiOperation(value = "重置密码.")
	public RestResult<String> resetPwd(String userId)
	{
		String password = PasswordEncoderFactories.createDelegatingPasswordEncoder().encode("123456");
		userService.resetPassword(userId, password);
		return RestResult.ok();
	}

	@SuppressWarnings("deprecation")
	@PostMapping("personal")
	@ApiOperation(value = "获取用户个人信息.")
	public RestResult<Map<String, Object>> personal()
	{
		String userId = getUserId();
		Map<String, Object> map = new HashMap<String, Object>();
		map.putAll(redisDictionaryUtil.getDictionaryMap(Arrays.asList("accountStatus", "sex")));
		User user = userService.getOne(userId);
		return toFormPage(user, map);
	}

	@PostMapping("updateAvatar")
	@ApiOperation(value = "存储用户头像信息.")
	public RestResult<String> updateAvator(String userId, String avatar)
	{
		userService.updateAvator(userId, avatar);
		return RestResult.ok();
	}

	@SuppressWarnings("deprecation")
	@PostMapping("show")
	@ApiOperation(value = "查看用户详细信息.")
	public RestResult<Map<String, Object>> show(String id)
	{
		Map<String, Object> map = new HashMap<String, Object>();
		map.putAll(redisDictionaryUtil.getDictionaryMap(Arrays.asList("accountStatus", "sex")));
		User user = userService.getOne(id);
		user.setPassword("");
		return toFormPage(user, map);
	}

	@SuppressWarnings("deprecation")
	@PostMapping("edit")
	@ApiOperation(value = "编辑用户详细信息.")
	public RestResult<Map<String, Object>> edit(String id)
	{
		Map<String, Object> map = new HashMap<String, Object>();
		map.putAll(redisDictionaryUtil.getDictionaryMap(Arrays.asList("accountStatus", "sex")));
		User user = userService.getOne(id);
		user.setPassword("");
		return toFormPage(user, map);
	}

	@SuppressWarnings("deprecation")
	@PostMapping("add")
	@ApiOperation(value = "新增用户详细信息.")
	public RestResult<Map<String, Object>> add(String id)
	{
		Map<String, Object> map = new HashMap<String, Object>();
		map.putAll(redisDictionaryUtil.getDictionaryMap(Arrays.asList("accountStatus", "sex")));
		return toFormPage(new User(), map);
	}

	@SuppressWarnings("static-access")
	@PostMapping(value = "save")
	@ApiOperation(value = "保存或更新用户信息.")
	public RestResult<String> save(@RequestBody Map<String, Object> map)
	{
		String deptId = (String) map.get("deptId");
		boolean addFlag = true;
		User user = JSON.parseObject(new JSONObject().toJSONString(map.get("user")), User.class);
		if (Util.blank.isNotBlank(user.getId()))
		{
			addFlag = false;
		}
		user = userService.save(user);
		if (addFlag)
		{
			UserDept userDept = new UserDept();
			userDept.setUserId(user.getId());
			userDept.setDeptId(deptId);
			userDeptService.saveOrUpdate(userDept);
		}
		return RestResult.ok();
	}

	@PostMapping(value = "validate/loginname")
	@ApiOperation(value = "验证用户名唯一性.")
	public RestResult<Boolean> validateLoginname(String loginname, String id)
	{
		return RestResult.ok(userService.validateLoginname(loginname, id));
	}

	@PostMapping(value = "validate/email")
	@ApiOperation(value = "验证邮箱唯一性.")
	public RestResult<Boolean> validateEmail(String email, String id)
	{
		return RestResult.ok(userService.validateEmail(email, id));
	}

	@PostMapping(value = "validate/phone")
	@ApiOperation(value = "验证手机号码唯一性.")
	public RestResult<Boolean> validatePhone(String phone, String id)
	{
		return RestResult.ok(userService.validatePhone(phone, id));
	}

	@PostMapping("showFromPersonal")
	@ApiOperation(value = "用户个人查询用户信息.")
	public RestResult<User> showFromPersonal()
	{
		User user = userService.getOne(getUserId());
		user.setPassword("");
		return RestResult.ok(user);
	}

	@PostMapping(value = "remove")
	@ApiOperation(value = "删除用户信息.")
	public RestResult<String> remove(@RequestBody List<String> userIds)
	{
		if (Util.blank.isNotBlank(userIds))
		{
			this.userService.removeByIdIn(userIds); // 删除用户数据
			this.userRoleService.removeByUserIds(userIds); // 删除用户角色数据
			this.userDeptService.removeByUserIds(userIds); // 删除用户部门数据
		}
		return RestResult.ok("删除成功");
	}

	@PostMapping(value = "getUserRoleCodes")
	@ApiOperation(value = "获取用户角色编码")
	public RestResult<String> getUserRoleCodes(String userId)
	{
		List<String> userRoleCodes = this.userService.getUserRoleCodes(userId);
		return RestResult.ok(StringUtils.join(userRoleCodes, ","));
	}

	@PostMapping(value = "getUserTree")
	@ApiOperation(value = "获取用户树")
	public RestResult<Map<String, Object>> getUserTree(String userIds)
	{
		Map<String, Object> map = this.deptService.getUserTree(userIds);
		return RestResult.ok(map);
	}

	@PostMapping(value = "getRoleUserTree")
	@ApiOperation(value = "获取角色用户树")
	public RestResult<Map<String, Object>> getRoleUserTree(String roleIds, String userIds, Boolean nocheck)
	{
		Map<String, Object> map = new HashMap<>();
		List<ZtreeEntity> roleUserTree = this.userService.getRoleUserTree(roleIds, userIds, nocheck);
		map.put("list", TreeUtil.toTree(roleUserTree));
		return RestResult.ok(map);
	}

}
