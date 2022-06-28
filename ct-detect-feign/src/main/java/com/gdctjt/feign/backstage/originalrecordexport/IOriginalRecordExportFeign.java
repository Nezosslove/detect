package com.gdctjt.feign.backstage.originalrecordexport;

import com.gdctjt.core.model.RestResult;
import io.swagger.annotations.Api;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@RequestMapping("/testdetect/originalrecordexport")
@Api(tags = {"原始记录导出feign"})
@FeignClient(value = "ct-detect-backstage", fallbackFactory = OriginalRecordExportFeignFallback.class)
public interface IOriginalRecordExportFeign {

	/**
	 * 通过ID获取数据
	 * @author linjianhui
	 * @date 2022年6月28日
	 * @param taskRegisterId taskRegisterId
	 * @return RestResult
	 */
	@PostMapping("/feign/getByTaskRegisterId")
	RestResult<OriginalRecordExportVO> getByTaskRegisterId(@RequestParam("taskRegisterId") String taskRegisterId);

	/**
	 * 获取修改痕迹
	 * @author linjianhui
	 * @date 2022年6月28日
	 * @param taskRegisterId taskRegisterId
	 * @return RestResult
	 */
	@PostMapping("/feign/getReviseRecord")
	RestResult<List<ReviseRecordVO>> getReviseRecord(@RequestParam("taskRegisterId") String taskRegisterId);

}
