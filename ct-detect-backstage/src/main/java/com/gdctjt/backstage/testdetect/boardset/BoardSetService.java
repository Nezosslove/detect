package com.gdctjt.backstage.testdetect.boardset;

import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSONObject;
import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.testdetect.bridge.bridgeinfo.BridgeInfo;
import com.gdctjt.backstage.testdetect.bridge.bridgeinfo.BridgeInfoRepository;
import com.gdctjt.backstage.testdetect.bridge.bridgeinfo.BridgeInfoVO;
import com.gdctjt.backstage.testdetect.bridge.bridgeinfo.IBridgeInfoService;
import com.gdctjt.backstage.testdetect.instrument.InstrumentRepository;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.utils.Util;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.List;

/**
 * 桥梁基本信息iservice
 * @author yekuncai
 * @date 2022/8/16 12:03
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class BoardSetService extends BackService<BoardSet> implements IBoardSetService
{

    private final BoardSetRepository boardSetRepository;

    @Override
    public BoardSet findByDelFlag()
    {
        List<BoardSet> boardSetList = this.boardSetRepository.findByDelFlag(Constant.operate.YES);
        if(Util.blank.isNotBlank(boardSetList))
        {
            return boardSetList.get(0);
        }
        return new BoardSet();
    }

    @Override
    public WeatherDTO getById(String id) {
        try {
            String result = HttpUtil.createGet("http://t.weather.itboy.net/api/weather/city/"+id)
                    .execute().body();
            JSONObject resultObject = JSONObject.parseObject(result);
            String dataStr = resultObject.getString("data");
            JSONObject dataObject = JSONObject.parseObject(dataStr);
            String forecastStr = dataObject.getString("forecast");
            List<WeatherDTO> dto = JSONObject.parseArray(forecastStr,WeatherDTO.class);
            if(dto != null ){
                return dto.get(0);
            }else{
                log.error("获取天气数据返回错误：{}", dto);
            }
        } catch (RestClientException e) {
            log.error("获取天气数据返回错误，出现异常.", e);
        }
        return null;
    }


}
