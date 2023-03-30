package com.gdctjt.report.common;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.gdctjt.core.enums.RestCode;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import com.gdctjt.feign.upload.minio.IMinioFeign;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
        if(Util.blank.isBlank(sessionId))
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

    public List<byte[]> getImage(String attachmentId)
    {

        List<byte[]> list = new ArrayList<>();
        if(Util.blank.isBlank(attachmentId))
        {
            return list;
        }
        // 下载图片
        RestResult<byte[]> restResult = minioFeign.downloadByAttachmentId(attachmentId);
        if (RestCode.OK.getCode() == restResult.getCode() && Util.blank.isNotBlank(restResult.getData()))
        {
            list.add(restResult.getData());
            return list;
        }
        return list;
    }


    public Map<String, List<byte[]>> getImagesMap(List<String> sessionIdList)
    {
        Map<String, List<byte[]>> map = new HashMap<>();
        if(Util.blank.isBlank(sessionIdList))
        {
            return map;
        }
        RestResult<Map<String, List<byte[]>>> restResult = minioFeign.downloadBySessionIds(sessionIdList);
        if (RestCode.OK.getCode() == restResult.getCode() && CollectionUtil.isNotEmpty(restResult.getData()))
        {
            return restResult.getData();
        }
        return map;
    }
}
