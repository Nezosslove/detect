package com.gdctjt.backstage.testdetect.boardset;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import java.util.List;

/**
 * 附件信息minio.
 * @author yekuncai
 * @date 2019-08-19 15:41:57
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class WeatherDTO
{

	@ApiModelProperty(value = "日期")
	private String date;

	@ApiModelProperty(value = "高温")
	private String high;

	@ApiModelProperty(value = "低温")
	private String low;

	@ApiModelProperty(value = "年月日")
	private String ymd;

	@ApiModelProperty(value = "周")
	private String week;

	@ApiModelProperty(value = "日出")
	private String sunrise;

	@ApiModelProperty(value = "日落")
	private String sunset;

	@ApiModelProperty(value = "空气质量")
	private String aqi;
	@ApiModelProperty(value = "风向")
	private String fx;

	@ApiModelProperty(value = "风速")
	private String fl;

	@ApiModelProperty(value = "天气")
	private String type;

	@ApiModelProperty(value = "备注")
	private String notice;
}
