package com.gdctjt.backstage.core.controller;

import com.gdctjt.backstage.reviseconfig.reviserecord.ReviseRecord;
import com.gdctjt.core.annotation.Ignore;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.service.BaseService;
import com.gdctjt.core.utils.Util;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springframework.context.ApplicationContext;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.constraints.NotBlank;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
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
	private final ApplicationContext applicationContext;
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

	@GetMapping("/recommend")
	@ApiOperation(value = "自动推荐")
	@ApiImplicitParams({@ApiImplicitParam(name = "type", value = "类型", paramType ="query"),
			@ApiImplicitParam(name = "fieldName", value = "字段名称", paramType ="query"),
			@ApiImplicitParam(name = "search", value = "搜索值", paramType ="query")})
	public RestResult recommend(@NotBlank String type, @NotBlank String fieldName, String search)
	{
		//改为首字母小写
		String beanName = Util.str.lowerFirst(type + "Service");
		//获取Bean(工厂方法)
		BaseService baseService = (BaseService) applicationContext.getBean(beanName);
		//调用推荐方法
		return toList(baseService.recommend(fieldName, search));
	}

	@GetMapping(value = "getDate")
	@ApiOperation(value = "配合获取系统时间")
	@Ignore
	public RestResult<String> getDate()
	{
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		String date = sdf.format(new Date());
		return RestResult.ok(date);
	}
}