package com.gdctjt.backstage.sys.bs.deptauthority;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @author houxiaohui
 * @date 2022/4/2 15:15
 */
@Data
@ApiModel(value = "机构权限VO")
public class DeptAuthorityDTO
{
    @ApiModelProperty(value = "父机构Id")
    @NotBlank
    String parentDeptId;

    @ApiModelProperty(value = "子机构IdList")
    @NotNull
    List<String> deptIds;
}
