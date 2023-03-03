package com.gdctjt.backstage.core.util;


import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSONObject;
import com.gdctjt.backstage.testdetect.boardset.WeatherDTO;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WeatherUtils {

    private static String weatherUrl = "https://www.baidu.com/baidu?tn=monline_3_dg&ie=utf-8&wd=%E5%B9%BF%E5%B7%9E%E5%A4%A9%E6%B0%94";

    public static void getWeather(String city) {
        try {
            RestTemplate restTemplate = new RestTemplate();
            String result = HttpUtil.createGet("http://t.weather.itboy.net/api/weather/city/101280101")
                    .execute().body();
            JSONObject resultObject = JSONObject.parseObject(result);
            String dataStr = resultObject.getString("data");
            JSONObject dataObject = JSONObject.parseObject(dataStr);
            String forecastStr = dataObject.getString("forecast");
            List<WeatherDTO> dto = JSONObject.parseArray(forecastStr,WeatherDTO.class);
            if(dto != null ){
//                return dto;
                System.out.println(dto);
            }else{
//                log.error("获取天气数据返回错误：{}", dto);
            }
        } catch (RestClientException e) {
//            log.error("获取天气数据返回错误，出现异常.", e);
        }

    }


    public static void main(String[] args) {
        getWeather("广州");
    }
}