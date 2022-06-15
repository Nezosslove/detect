package com.gdctjt.backstage.core.controller;

import com.gdctjt.backstage.reviseconfig.reviserecord.ReviseRecord;
import com.gdctjt.core.model.RestResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * @author zhangke
 * @date 2022/4/1 14:06
 */
@Validated
@RestController
@RequestMapping("/common")
@AllArgsConstructor
@Api(value = "公共模块",tags = "公共模块")
public class CommonController extends BackController<ReviseRecord>
{

	/**
	 * 获取修订记录信息
	 * @author zhangke
	 * @date 2022/4/1 14:17
	 */
	@GetMapping("/getRevise")
	@ApiOperation(value = "获取修订信息，包括修订位置信息和修订记录信息")
	@ApiImplicitParams({@ApiImplicitParam(name = "clazzName", value = "类名", required = true),
			@ApiImplicitParam(name = "id", value = "记录id", required = true),
			@ApiImplicitParam(name = "fieldName", value = "字段名", required = true)})
	public RestResult getRevise(String clazzName, String id, String fieldName)
	{
		Map<String, Object> extMap = super.getReviseMap(clazzName, id, fieldName);
		return toOpExt(extMap);
	}
}