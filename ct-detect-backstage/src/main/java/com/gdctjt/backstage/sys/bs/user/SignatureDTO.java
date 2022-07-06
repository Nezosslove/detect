package com.gdctjt.backstage.sys.bs.user;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * @author houxiaohui
 * @date 2022/7/6 9:12
 */
@Data
@ApiModel(value = "电子签名DTO")
public class SignatureDTO
{
    @ApiModelProperty(value = "电子签名SessionId")
    @NotBlank
    private String signSessionId;

    @ApiModelProperty(value = "电子签名url")
    @NotBlank
    private String signUrl;
}
