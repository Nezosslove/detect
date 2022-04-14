package com.gdctjt.backstage.core.controller;

import com.gdctjt.backstage.testdetect.businesstable.JGLP02005a.soillimitmoisture.SoilLimitMoisture;
import com.gdctjt.core.model.RestResult;
import io.swagger.annotations.Api;
import lombok.AllArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.constraints.NotBlank;
import java.util.Map;

/**
 * JGLP02005a土的界限含水率试验检测表（液塑限联合测定仪法）Controller
 * @author zhangke
 * @date 2022/4/1 14:06
 */
@Validated
@RestController
@RequestMapping("/common")
@AllArgsConstructor
@Api(value = "土的界限含水率试验检测表",tags = "土的界限含水率试验检测表")
public class CommonController extends BackController<SoilLimitMoisture>
{


	/**
	 * 查看留痕信息
	 * @author zhangke
	 * @date 2022/4/1 14:17
	 */
	@GetMapping("/revise")
	public RestResult revise(@NotBlank String clazzName, @NotBlank String id, @NotBlank String fieldName)
	{
		Map<String, Object> extMap = getReviseMap(clazzName, id, fieldName);
		return toOpExt(extMap);
	}

}
