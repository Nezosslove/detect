package com.gdctjt.upload.base.util;

import com.gdctjt.core.utils.Util;
import com.gdctjt.upload.base.minio.MinioConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * minio工具类
 * @Author: yekuncai
 * @CreateTime: 2023-06-20  16:58
 * @Description:
 */
@Component
public class MinioUtil
{
    @Autowired
    private MinioConfig minioConfig;

    /** 
      * 将内网的minio url替换为外网的url
      * @author: yekuncai
      * @date: 2023/6/20 17:01
      * @param url 
      * @return: 
      */
    public String replaceIntranetEndpoint(String url)
    {
        if(Util.blank.isNotBlank(url))
        {
            url = url.replace(this.minioConfig.getEndpoint(), this.minioConfig.getIntranetEndpoint());
        }
        return url;
    }
}
