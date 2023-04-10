package com.gdctjt.feign.backstage.user;

import com.gdctjt.core.enums.RestCode;
import com.gdctjt.core.model.RestResult;
import feign.hystrix.FallbackFactory;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class UserFeignFallback implements FallbackFactory<IUserFeign> {

	@Override
	public IUserFeign create(Throwable arg0) {
		return new IUserFeign() {

			@Override
			public RestResult<String> updateAvatar(String userId, String avatar) {
				log.error("验证失败：", arg0);
				return RestResult.failure(RestCode.FEIGN_FAILURE);
			}

			@Override
			public RestResult<String> getEmployeeNumber(String userId) {
				log.error("验证失败：", arg0);
				return RestResult.failure(RestCode.FEIGN_FAILURE);
			}
		};


	}
}
