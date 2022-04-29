package com.gdctjt.backstage.sys.bs.user;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * @author houxiaohui
 * @date 2022/4/7 17:20
 */
@Data
@ApiModel(value = "更改密码VO")
public class ChangePasswordDTO
{
    @ApiModelProperty(value = "原始密码")
    @NotBlank
    String originPassword;

    @ApiModelProperty(value = "新密码")
    @NotBlank
    String newPassword;
}
