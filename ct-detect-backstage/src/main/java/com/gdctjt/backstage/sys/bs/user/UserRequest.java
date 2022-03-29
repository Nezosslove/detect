package com.gdctjt.backstage.sys.bs.user;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author houxiaohui
 * @date 2022/3/24 16:07
 */
@Data
@ApiModel
public class UserRequest
{
    @ApiModelProperty(value = "用户名")
    private String username;

    @ApiModelProperty(value = "员工号")
    private String employeeNumber;

    @ApiModelProperty(value = "账号")
    private String loginname;

    @ApiModelProperty(value = "手机号")
    private String phone;

    @ApiModelProperty(value = "账号状态")
    private String status;

    @ApiModelProperty(value = "机构名称")
    private String deptName;

    @ApiModelProperty(value = "角色名称")
    private String roleName;
}
