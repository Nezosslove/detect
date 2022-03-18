package com.gdctjt.authority.sys.bs.user;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.oauth2.provider.OAuth2Authentication;
import org.springframework.security.oauth2.provider.token.ConsumerTokenServices;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.RestResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 用户 controller
 * @author chenguang
 * @date 2019-07-08 09:01:35
 */
@RestController
@RequestMapping("/user")
@Api(tags={"用户认证模块"})
public class UserController{
	@Autowired
	private ConsumerTokenServices consumerTokenServices;

	@GetMapping(value = "user")
	@ApiOperation(value = "UserInfoUri,用于认证")
	public Object user(OAuth2Authentication user)
	{
		return RestResult.ok(user);
	}

	@SuppressWarnings("static-access")
	@PostMapping(value = "logout")
	@ApiOperation(value = "登出.")
	public RestResult<String> logout(HttpServletRequest request)
	{
		String token = (String)request.getHeader(Constant.authority.TOKEN_PREFIX).substring(Constant.authority.TOKEN_PREFIX.length()).trim();
		if(consumerTokenServices.revokeToken(token))
		{
			return RestResult.ok();
		}
		else
		{
			return RestResult.failure();
		}
	}



}
