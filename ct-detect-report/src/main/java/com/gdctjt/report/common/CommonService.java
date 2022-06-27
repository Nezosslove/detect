package com.gdctjt.report.common;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.gdctjt.core.enums.RestCode;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.feign.upload.minio.IMinioFeign;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * @author houxiaohui
 * @date 2022/6/27 15:15
 */
@Component
@Slf4j
@RequiredArgsConstructor
public class CommonService
{
    private final IMinioFeign minioFeign;

    public List<byte[]> getImages(String sessionId)
    {

        List<byte[]> list = new ArrayList<>();
        if(StrUtil.isBlank(sessionId))
        {
            return list;
        }
        // 下载图片
        RestResult<List<byte[]>> restResult = minioFeign.downloadBySessionId(sessionId);
        if (RestCode.OK.getCode() == restResult.getCode() && CollectionUtil.isNotEmpty(restResult.getData()))
        {
            return restResult.getData();
        }
        return list;
    }
}
