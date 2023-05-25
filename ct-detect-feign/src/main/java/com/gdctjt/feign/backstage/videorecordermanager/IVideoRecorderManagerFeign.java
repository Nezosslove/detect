package com.gdctjt.feign.backstage.videorecordermanager;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import com.gdctjt.core.model.RestResult;

/**
 * 
 * @author xiaoqiang
 * @date 2023年5月21日
 */
@RequestMapping(value = "/videorecordermanager")
@FeignClient(value = "ct-detect-backstage", fallbackFactory = VideoRecorderManagerFeignFallback.class)
public interface IVideoRecorderManagerFeign
{    
	/**
	 * 更新录像机和通道是否在线
	 * @author xiaoqiang
	 * @date 2023年5月21日
	 * @return RestResult
	 */
	@PostMapping(value="/feign/updateIsOnline")
	RestResult updateIsOnline();
}
