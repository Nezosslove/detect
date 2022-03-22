package com.gdctjt.core.constants.module;

/**
 * 网关常量
 * @author chenguang
 * @date 2021年6月22日上午10:26:41
 */
public class GatewayConstant {
	/**
	 * 是否是开放类型的请求的标识(即标识当前请求是否为不需要token也可以访问的请求)
	 */
	public final String ALLOW_REQUEST = "isAllowRequest";

	/**
	 * 在日志访问拦截器中有用到
	 */
	public final String ALLOW_URI = "isAllowUri";
    /**
     * 认证令牌
     */
	public final String TOKEN = "CTtoken";
	/**
	 * 网关请求标识(标明当前请求来源于网关)
	 */
	public final String GATEWAY_FLAG = "gateway";

	/**
	 * 登录验证标识(判断当前请求是否已登陆且登陆后所携带的token是否合法)
	 */
	public final String AUTHENTICATED_FLAG = "isAuthenticated";

	/**
	 * 登录用户信息标识，用于标识通过token获取当前token对应的用户的基本信息
	 */
	public final String AUTH_RESULT = "authResult";

	/**
	 *网关鉴权标识，用于标识当前用户是否有权限请求当前的url
	 */
	public final String ACCESS_PERMITED = "accessPermited";
}
