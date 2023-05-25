package com.gdctjt.feign.backstage.dictionary;

import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import feign.hystrix.FallbackFactory;

/**
 * 权限feign 熔断回调
 * 
 * @author chenxiang
 * @date 2018年12月26日 下午2:18:45
 */
@Component
public class DictionaryFeignFallback implements FallbackFactory<IDictionaryFeign>
{

	private static final Logger LOGGER = LoggerFactory.getLogger(DictionaryFeignFallback.class);

	@Override
	public IDictionaryFeign create(Throwable arg0)
	{
		return new IDictionaryFeign()
		{

			@Override
			public Map<String, List<DictionaryVO>> getMapByValues(List<String> values)
			{
				DictionaryFeignFallback.LOGGER.info("根据编码值查询出所有的数据字典信息失败:", arg0);
				return null;
			}
		};
	}

}
