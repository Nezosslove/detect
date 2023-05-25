package com.gdctjt.feign.backstage.dictionary;

import java.util.List;
import java.util.Map;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import io.swagger.annotations.Api;

/**
 * permission Dictionary
 * 
 * @author chenxiang
 * @date 2018年12月26日 下午2:08:24
 */
@RequestMapping(value = "/sys/bs/dictionary")
@Api(tags =
{ "数据字典信息" })
@FeignClient(value = "ct-sgCar-backstage", fallbackFactory = DictionaryFeignFallback.class)
public interface IDictionaryFeign
{    
    /**
     * @MethodName: getMapByValues
     * @Description: TODO
     * @author durenniu
     * @param values
     * @return Map<String,List<DictionaryVO>>
     * @date 2022-07-06 11:17:39
     */
    @GetMapping(value="/feign/getMapByValues")
	Map<String, List<DictionaryVO>> getMapByValues(@RequestParam("values") List<String> values);
}
