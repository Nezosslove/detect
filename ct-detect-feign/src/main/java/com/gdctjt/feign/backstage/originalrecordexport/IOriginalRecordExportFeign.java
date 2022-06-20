package com.gdctjt.feign.backstage.originalrecordexport;

import com.gdctjt.core.model.RestResult;
import io.swagger.annotations.Api;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RequestMapping("/testdetect/originalrecordexport")
@Api(tags = {"原始记录导出feign"})
@FeignClient(value = "ct-detect-backstage", fallbackFactory = OriginalRecordExportFeignFallback.class)
public interface IOriginalRecordExportFeign {

	/**
	 * 通过ID获取数据
	 * @author linjianhui
	 * @date 2021年11月25日
	 * @param id id
	 * @return RestResult
	 */
	@PostMapping("/feign/getOne")
	RestResult<OriginalRecordExportVO> getOne(@RequestParam("id") String id);
	

}
