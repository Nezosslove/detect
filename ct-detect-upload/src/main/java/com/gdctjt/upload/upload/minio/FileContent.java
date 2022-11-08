package com.gdctjt.upload.upload.minio;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * 小程序上传图片信息.
 * @author fgz
 * @date 2021-02-20 09:22:57
 */
@Data
@ApiModel
public class FileContent
{
	@ApiModelProperty(value = "base64图片内容，")
	private List<String> imageByte;

    @ApiModelProperty(value = "附件id")
    private String sessionId;

    @ApiModelProperty(value = "文件路径")
    private String  fileUrl;
}
