package com.gdctjt.backstage.core.entity;

import java.io.Serializable;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@ApiModel("经纬度")
@AllArgsConstructor
public class GPSPoint implements Serializable
{
	
	/**  
	 * @Fields serialVersionUID : TODO
	 * @author durenniu
	 * @date 2023-04-21 02:20:20 
	 */  
	 
	
	private static final long serialVersionUID = 1L;
	
	@ApiModelProperty(value = "通道号")
	private String channelCode;

	@ApiModelProperty(value = "纬度")
	private String latitude;
	
	@ApiModelProperty(value = "经度")
	private String longitude;
}
