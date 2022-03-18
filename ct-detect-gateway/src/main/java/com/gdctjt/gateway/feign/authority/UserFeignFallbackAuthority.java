package com.gdctjt.gateway.feign.authority;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

import com.gdctjt.core.enums.RestCode;
import com.gdctjt.core.model.RestResult;

/**
 * authority服务熔断处理.
 * 
 * @author yekuncai
 * @date 2019-08-23 15:09:15
 */
@Component
public class UserFeignFallbackAuthority implements FallbackFactory<IUserFeign>
{

	private static final Logger LOGGER = LoggerFactory.getLogger(UserFeignFallbackAuthority.class);

	@Override
	public IUserFeign create(Throwable arg0)
	{
		return new IUserFeign()
		{

			@Override
			public RestResult<String> user(String token)
			{
				UserFeignFallbackAuthority.LOGGER.info("验证失败：", arg0);
				return RestResult.failure(RestCode.FEIGN_FAILURE);
			}

		};
	}
}
