package com.gdctjt.feign.backstage.user;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.gdctjt.core.model.RestResult;
import io.swagger.annotations.Api;

@RequestMapping("/sys/bs/user")
@Api(tags = { "user" })
@FeignClient(value = "ct-detect-backstage", fallbackFactory = UserFeignFallback.class)
public interface IUserFeign
{

	/**
	 * 保存用户头像信息
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2020年12月27日上午10:35:53
	 *       </p>
	 * @param userId
	 * @param avator
	 * @return
	 * </p>
	 */
	@PostMapping("updateAvatar")
	public RestResult<?> updateAvatar(@RequestParam("userId") String userId,
			@RequestParam("avatar") String avatar);

	@PostMapping("getEmployeeNumber")
	public RestResult<String> getEmployeeNumber(@RequestParam("userId") String userId);

}
