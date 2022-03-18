package com.gdctjt.feign.backstage.user;

import org.springframework.stereotype.Component;

import com.gdctjt.core.enums.RestCode;
import com.gdctjt.core.model.RestResult;
import feign.hystrix.FallbackFactory;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class UserFeignFallback implements FallbackFactory<IUserFeign>
{

	@Override
	public IUserFeign create(Throwable arg0)
	{
		return new IUserFeign()
		{

			@Override
			public RestResult<String> updateAvatar(String userId, String avatar)
			{
				log.error("验证失败：", arg0);
				return RestResult.failure(RestCode.FEIGN_FAILURE);
			}
		};
	}

}
