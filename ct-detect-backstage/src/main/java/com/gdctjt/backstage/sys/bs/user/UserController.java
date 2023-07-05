package com.gdctjt.backstage.sys.bs.user;

import cn.hutool.core.collection.CollectionUtil;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.sys.bs.dept.Dept;
import com.gdctjt.backstage.sys.bs.dept.IDeptService;
import com.gdctjt.backstage.sys.bs.role.IRoleService;
import com.gdctjt.backstage.sys.bs.userdept.IUserDeptService;
import com.gdctjt.backstage.sys.bs.userdept.UserDept;
import com.gdctjt.backstage.sys.bs.userrole.IUserRoleService;
import com.gdctjt.core.annotation.Ignore;
import com.gdctjt.core.model.GridPageInfo;
import com.gdctjt.core.model.RestPageResult;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.model.ZtreeEntity;
import com.gdctjt.core.utils.TreeUtil;
import com.gdctjt.core.utils.Util;
import com.gdctjt.feign.upload.file.IFileFeign;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 用户 controller
 * 
 * @author chenguang
 * @date 2019-07-08 09:01:35
 */
@RestController
@RequestMapping("/sys/bs/user")
@Api(tags = { "用户模块" })
@Validated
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
	@Autowired
	private IRoleService roleService;
	@Autowired
	private IFileFeign fileFeign;

	@GetMapping(value = "/listJson")
	@ApiOperation(value = "获取用户列表数据.")
	public RestPageResult list(String search, UserRequest userRequest, GridPageInfo gridPageInfo)
	{
		Page<User> page = userService.listJson(search, userRequest, gridPageInfo.getSort(), gridPageInfo.getDirection(), buildPageRequest(gridPageInfo));
		Map<String, String> fieldNameAndDictValueMap = new HashMap<>();
		fieldNameAndDictValueMap.put("accountStatus", "accountStatus");
		return toList(page, fieldNameAndDictValueMap);
	}

	@PostMapping(value = "/getDeptTree")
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
		map.put("employeeNumber", user.getEmployeeNumber());
		map.put("deptId", deptId);
		map.put("deptName", deptName);
		map.put("loginName", user.getLoginname());
		map.put("username", user.getUsername());
		map.put("avatar", user.getAvatar());
		map.put("roles", getUserRole());
		return RestResult.ok(map);
	}

	@PostMapping("/resetPwd")
	@ApiOperation(value = "重置密码.")
	public RestResult<String> resetPwd(@RequestBody @Validated ResetPasswordDTO resetPasswordDTO)
	{
		String password = Util.blank.isNotBlank(resetPasswordDTO.getPassword()) ? Util.rsa.decrypt(resetPasswordDTO.getPassword()) : "ca123456";
		String newPassword = PasswordEncoderFactories.createDelegatingPasswordEncoder().encode(password);
		userService.resetPassword(resetPasswordDTO.getUserIds(), newPassword);
		return toOpSuccess();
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

	@PostMapping("getEmployeeNumber")
	@ApiOperation(value = "获取用户雇佣号.")
	public RestResult<String> getEmployeeNumber(String userId)
	{
		User user = userService.getOne(userId);
		return RestResult.ok(user.getEmployeeNumber());
	}

	@GetMapping("/show")
	@ApiOperation(value = "查看用户详细信息.")
	public RestResult<Map<String, Object>> show(@NotBlank String id)
	{
		User u = userService.getOne(id);
		User user = new User();
		BeanUtils.copyProperties(u, user);
		user.setPassword("");
		//设置角色数据
		Map<String, String> roleInfoMap = userService.getUserRoleInfo(id);
		user.setRoleIds(roleInfoMap.get("roleId"));
		user.setRoleNames(roleInfoMap.get("roleName"));
		//设置部门数据
		Map<String, String> deptInfoMap = userService.getUserDeptInfo(id);
		user.setDeptIds(deptInfoMap.get("deptId"));
		user.setDeptNames(deptInfoMap.get("deptName"));
		//账号状态数据字典
		Map<String, String> fieldNameAndDictValueMap = new HashMap<>();
		fieldNameAndDictValueMap.put("accountStatus", "accountStatus");
		Map<String, Object> extMap = new HashMap<>();
		//部门信息
		extMap.putAll(deptService.getTree(deptInfoMap.get("deptId")));
		//角色信息
		extMap.put("roleList", roleService.getAllRoleByNameAsc());
		return toShowExt(user, fieldNameAndDictValueMap, extMap);
	}

	@GetMapping("/edit")
	@ApiOperation(value = "编辑用户详细信息.")
	public RestResult<Map<String, Object>> edit(@NotBlank String id)
	{
		User u = userService.getOne(id);
		User user = new User();
		BeanUtils.copyProperties(u, user);
		user.setPassword("");
		//设置角色数据
		Map<String, String> roleInfoMap = userService.getUserRoleInfo(id);
		user.setRoleIds(roleInfoMap.get("roleId"));
		user.setRoleNames(roleInfoMap.get("roleName"));
		//设置部门数据
		Map<String, String> deptInfoMap = userService.getUserDeptInfo(id);
		user.setDeptIds(deptInfoMap.get("deptId"));
		user.setDeptNames(deptInfoMap.get("deptName"));
		//账号状态数据字典
		Map<String, String> fieldNameAndDictValueMap = new HashMap<>();
		fieldNameAndDictValueMap.put("accountStatus", "accountStatus");
		Map<String, Object> extMap = new HashMap<>();
		//部门信息
		extMap.putAll(deptService.getTree(deptInfoMap.get("deptId")));
		//角色信息
		extMap.put("roleList", roleService.getAllRoleByNameAsc());
		return toAddEditExt(user, fieldNameAndDictValueMap, extMap);
	}

	@GetMapping("/add")
	@ApiOperation(value = "新增用户详细信息.")
	public RestResult<Map<String, Object>> add()
	{
		Map<String, String> fieldNameAndDictValueMap = new HashMap<>();
		fieldNameAndDictValueMap.put("accountStatus", "accountStatus");
		Map<String, Object> extMap = new HashMap<>();
		//部门信息
		extMap.putAll(deptService.getTree(null));
		//角色信息
		extMap.put("roleList", roleService.getAllRoleByNameAsc());
		User user = new User();
//		user.setPassword("ca123456");
		return toAddEditExt(user, fieldNameAndDictValueMap, extMap);
	}

	@PostMapping(value = "/save")
	@ApiOperation(value = "保存或更新用户信息.")
	public RestResult<String> save(@Validated @RequestBody User user)
	{
		String deptIds = user.getDeptIds();
		String roleIds = user.getRoleIds();
		if(Util.blank.isNotBlank(user.getPassword()))
		{
			String password = PasswordEncoderFactories.createDelegatingPasswordEncoder().encode(Util.rsa.decrypt(user.getPassword()));
			user.setPassword(password);
		}
		//为空查询密码并设置，防止覆盖
		else
		{
			User userTmp = userService.getOne(user.getId());
			user.setPassword(userTmp.getPassword());
		}
		user = userService.saveOrUpdate(user);
		userDeptService.saveOrUpdateByUserIdAndDeptIds(user.getId(), deptIds);
		userRoleService.saveOrUpdateByUserIdAndRoleIds(user.getId(), roleIds);
		return toOpSuccess();
	}

	@GetMapping(value = "/validate/loginname")
	@ApiOperation(value = "验证用户名唯一性.")
	public RestResult<Boolean> validateLoginname(@NotBlank String loginname, String id)
	{
		return RestResult.ok(userService.validateLoginname(loginname, id));
	}

	@PostMapping(value = "validate/email")
	@ApiOperation(value = "验证邮箱唯一性.")
	public RestResult<Boolean> validateEmail(String email, String id)
	{
		return RestResult.ok(userService.validateEmail(email, id));
	}

	@GetMapping(value = "/validate/phone")
	@ApiOperation(value = "验证手机号码唯一性.")
	public RestResult<Boolean> validatePhone(@NotBlank String phone, String id)
	{
		return RestResult.ok(userService.validatePhone(phone, id));
	}

	@GetMapping(value = "/validate/employeeNumber")
	@ApiOperation(value = "验证员工号唯一性.")
	public RestResult<Boolean> validateEmployeeNumber(String userId, @NotBlank String employeeNumber)
	{
		return RestResult.ok(userService.validateEmployeeNumber(userId, employeeNumber));
	}

	@PostMapping("showFromPersonal")
	@ApiOperation(value = "用户个人查询用户信息.")
	public RestResult<User> showFromPersonal()
	{
		User user = userService.getOne(getUserId());
		user.setPassword("");
		return RestResult.ok(user);
	}

	@PostMapping(value = "/remove")
	@ApiOperation(value = "删除用户信息.")
	public RestResult remove(@NotNull @RequestBody List<String> userIds)
	{
		if (Util.blank.isNotBlank(userIds))
		{
			this.userService.removeByIdIn(userIds); // 删除用户数据
			this.userRoleService.removeByUserIds(userIds); // 删除用户角色数据
			this.userDeptService.removeByUserIds(userIds); // 删除用户部门数据
		}
		return toOpSuccess();
	}

	@PostMapping(value = "getUserRoleCodes")
	@ApiOperation(value = "获取用户角色编码")
	public RestResult<String> getUserRoleCodes(String userId)
	{
		List<String> userRoleCodes = this.userService.getUserRoleCodes(userId);
		return RestResult.ok(StringUtils.join(userRoleCodes, ","));
	}

	@Ignore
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

	@Ignore
	@PostMapping("/changePwd")
	@ApiOperation(value="修改密码.")
	public RestResult changePwd(@RequestBody @Validated ChangePasswordDTO changePasswordDTO)
	{
		String inputOrignPassword = Util.rsa.decrypt(changePasswordDTO.getOriginPassword());
		String userId = getUserId();
		User user = this.userService.getOne(userId);
		boolean flag = PasswordEncoderFactories.createDelegatingPasswordEncoder().matches(inputOrignPassword, user.getPassword());
		if(!flag)
		{
			return toOpFailure("输入原密码不正确");
		}
		String inputNewPassword = PasswordEncoderFactories.createDelegatingPasswordEncoder().encode(Util.rsa.decrypt(changePasswordDTO.getNewPassword()));
		Pattern p = Pattern.compile("^(?!.*\\s)(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[\\W_]).{8,20}$");
		Matcher m = p.matcher(inputNewPassword);
		if (m.find()) {
			userService.changePassword(userId, inputNewPassword);
			return toOpSuccess("修改密码成功");
		}
		return toOpFailure("密码不符合要求");
	}

	@Ignore
	@PostMapping("/updateSignature")
	@ApiOperation(value="更新电子签名")
	public RestResult updateSignature(@RequestBody @Validated SignatureDTO signatureDTO)
	{
		userService.updateSignatureSessionId(getUserId(), signatureDTO.getSignSessionId());
		return toOpSuccess();
	}

	@Ignore
	@GetMapping(value = "/getSignatureUrl")
	@ApiOperation("获取电子签名")
	RestResult getSignatureUrl()
	{
		User user = userService.getOne(getUserId());
		SignatureDTO signatureDTO = new SignatureDTO();
		BeanUtils.copyProperties(user, signatureDTO);
		return toAddEdit(signatureDTO);
	}
}
