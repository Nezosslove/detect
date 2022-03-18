package com.gdctjt.gateway.feign.authority;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;

import com.gdctjt.core.constants.module.AuthorityConstant;
import com.gdctjt.core.model.RestResult;

import io.swagger.annotations.Api;

/**
 * authority服务.
 * 
 * @author yekuncai
 * @date 2019-08-23 15:04:11
 */
@Api(tags = { "user" })
@FeignClient(value = "ct-detect-authority", fallbackFactory = UserFeignFallbackAuthority.class)
public interface IUserFeign
{
	@GetMapping(value = "/user/user")
	public RestResult<?> user(@RequestHeader(name = AuthorityConstant.TOKEN_PREFIX) String token);

}
