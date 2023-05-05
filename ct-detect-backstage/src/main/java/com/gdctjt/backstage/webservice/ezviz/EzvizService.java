package com.gdctjt.backstage.webservice.ezviz;

import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.TypeReference;
import com.gdctjt.backstage.properties.EzvizProperties;
import com.gdctjt.core.utils.Util;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * 海图Token Service
 * @author yeguanhong
 * @date 2022-04-27 15:14:52
 */
@Component
public class EzvizService {

    @Autowired
    private EzvizProperties ezvizProperties;

    public EzvizResult<EzvizAccessToken> getToken() {

        Map<String, Object> paramMap = new HashMap<>();
        paramMap.put("appKey", ezvizProperties.getAppKey());
        paramMap.put("appSecret", ezvizProperties.getAppSecret());
        System.out.println("*********************************请求萤石token的参数**********************************");
        System.out.println(paramMap);

        // 发送
        String result;
        String msg = null;
        EzvizResult<EzvizAccessToken> ezvizResult = null;
        try
        {
            result = HttpUtil.post(ezvizProperties.getTokenUrl(), paramMap);
            // 处理返回的数据
            ezvizResult = JSONObject.parseObject(result, new TypeReference<EzvizResult<EzvizAccessToken>>(){});
        }
        catch (Exception e)
        {
            e.printStackTrace();
            msg = "调用萤石token接口发生异常：" + e.toString();
        }

        if(Util.blank.isNotBlank(msg))
        {
            ezvizResult = new EzvizResult<>();
            ezvizResult.setMsg(msg);
        }

        System.out.println("*********************************萤石token调用结果数据**********************************");
        System.out.println(ezvizResult);

        return ezvizResult;
    }

    public EzvizResult<EzvizCameraLive> getCameraLiveUrl(String accessToken,String deviceSerial,String channelNo) {

        Map<String, Object> paramMap = new HashMap<>();
        paramMap.put("accessToken", accessToken);
        paramMap.put("deviceSerial", deviceSerial);
        paramMap.put("protocol", 1);
        paramMap.put("channelNo", channelNo);
        paramMap.put("expireTime", 62208000);
        System.out.println("*********************************请求摄像头播放url的参数**********************************");
        System.out.println(paramMap);

        // 发送
        String result;
        String msg = null;
        EzvizResult<EzvizCameraLive> ezvizResult = null;
        try
        {
            result = HttpUtil.post(ezvizProperties.getCameraLiveUrl(), paramMap);
            // 处理返回的数据
            ezvizResult = JSONObject.parseObject(result, new TypeReference<EzvizResult<EzvizCameraLive>>(){});
        }
        catch (Exception e)
        {
            e.printStackTrace();
            msg = "调用摄像头播放url接口发生异常：" + e.toString();
        }

        if(Util.blank.isNotBlank(msg))
        {
            ezvizResult = new EzvizResult<>();
            ezvizResult.setMsg(msg);
        }

        System.out.println("*********************************摄像头播放url接口调用结果数据**********************************");
        System.out.println(ezvizResult);

        return ezvizResult;
    }


}
