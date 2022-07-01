package com.gdctjt.backstage.sys.bs.user;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author houxiaohui
 * @date 2022/6/30 16:26
 */
@Data
@ApiModel("用户简短信息")
public class UserSimpleVo
{
    @ApiModelProperty(value = "用户id")
    private String id;

    @ApiModelProperty(value = "用户名")
    private String name;
}
