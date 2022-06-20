package com.gdctjt.feign.backstage.originalrecordexport;

import com.gdctjt.core.enums.RestCode;
import com.gdctjt.core.model.RestResult;
import feign.hystrix.FallbackFactory;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class OriginalRecordExportFeignFallback implements FallbackFactory<IOriginalRecordExportFeign>{

	@Override
	public IOriginalRecordExportFeign create(Throwable arg0) {
		return new IOriginalRecordExportFeign() {

			@Override
			public RestResult<OriginalRecordExportVO> getOne(String id)
			{
				log.error("原始记录导出获取数据失败：", arg0);
				return RestResult.failure(RestCode.FEIGN_FAILURE);
			}
		};
	}


}
