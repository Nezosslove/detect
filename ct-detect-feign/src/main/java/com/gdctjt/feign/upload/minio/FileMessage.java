package com.gdctjt.feign.upload.minio;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 上传单个文件.
 * @author fgz
 * @date 2020-09-14 19:29:10
 */
@Data
@ApiModel
public class FileMessage {

    @ApiModelProperty(value = "附件id")
    private String sessionId;

    @ApiModelProperty(value = "base64")
    private String  userImageByte;

    @ApiModelProperty(value = "用户id")
    private String userId;

    @ApiModelProperty(value = "文件类型")
    private String type;


}
