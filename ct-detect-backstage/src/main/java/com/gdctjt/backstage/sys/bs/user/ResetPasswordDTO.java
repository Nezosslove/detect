package com.gdctjt.backstage.sys.bs.user;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @author houxiaohui
 * @date 2022/4/1 17:16
 */
@Data
@ApiModel(value = "重置密码VO")
public class ResetPasswordDTO
{
    @ApiModelProperty(value = "用户Id列表")
    @NotNull
    List<String> userIds;

    @ApiModelProperty(value = "密码")
    @NotBlank
    String password;
}
