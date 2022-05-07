package com.gdctjt.core.constants.module;

/**
 * 权限常量
 * @author chenguang </p>
 * @date 2021年2月5日下午5:13:10</p>
 */
public class AuthorityConstant {
	/**
	 * 权限类型: 系统
	 */
	public final String SYSTEM = "system";
	/**
	 * 权限类型: 模块
	 */
	public final String MODULE = "module";
	/**
	 * 权限类型: url
	 */
	public final String URL = "url";
	/**
	 * 权限类型：按钮
	 */
	public final String BTNS = "btns";
	/**
	 * 无效链接
	 */
	public final String INVALID_URL = "invalidurl";
	/**
	 * 公共资源
	 */
	public final String PUBLIC_RESOURCES = "publicResources";
	/**
	 * 不需要权限
	 */
	public final String PUBLIC_IGNORE_PERMISSION = "ignorePermission";
	/**
	 * 无需登录即可访问的资源(用于com.gdctjt.gateway.filter.AllowFilter)
	 */
	public final String PERMIT_ALL_URL = "permitAllResources";
	/**
	 * 操作按钮
	 */
	public final String TYPE_OPERATEBTN = "operateBtn";
	/**
	 * 无需登录即可访问的资源
	 */
	public final String PERMIT_ALL_RESOURCES = "permitAll";
	/**
	 * token前缀
	 */
	public final static String TOKEN_PREFIX = "CTtoken";
	/**
	 * 用户主要信息
	 */
	public final String PRINCIPAL = "principal";
	/**
	 * 用户id
	 */
	public final String USERID = "userId";
	/**
	 * 用户账号
	 */
	public final Object USERNAME = "username";
	/*
	 *用户原始姓名
	 */
	public final Object ORIGINAL_NAME = "originalName";
	/**
	 * 用户角色
	 */
	public final String REDIS_USER_ROLE = "userRole:";
	/**
	 * 权限角色
	 */
	public final String REDIS_PERMISSION_ROLE = "permissionRole:";
	/**
	 * 角色权限
	 */
	public final String REDIS_ROLE_PERMIT = "rolePermission:";
	/**
	 * 权限资源
	 */
	public final String REDIS_RESOURCE = "resource:";
	/**
     * 菜单
     */
    public final String REDIS_MENU = "menu:";
	/**
	 * 动态验证码
	 */
	public final String REDIS_DYNAMIC_TOKEN = "dynamicToken:";
	/**
	 * feign标记位
	 */
	public final String FEIGN_FLAG = "feign";
}
