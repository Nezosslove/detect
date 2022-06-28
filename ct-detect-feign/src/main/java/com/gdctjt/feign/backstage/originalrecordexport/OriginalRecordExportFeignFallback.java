package com.gdctjt.feign.backstage.originalrecordexport;

import com.gdctjt.core.enums.RestCode;
import com.gdctjt.core.model.RestResult;
import feign.hystrix.FallbackFactory;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component
public class OriginalRecordExportFeignFallback implements FallbackFactory<IOriginalRecordExportFeign>{

	@Override
	public IOriginalRecordExportFeign create(Throwable arg0) {
		return new IOriginalRecordExportFeign() {

			@Override
			public RestResult<OriginalRecordExportVO> getByTaskRegisterId(String id)
			{
				log.error("原始记录导出获取数据失败：", arg0);
				return RestResult.failure(RestCode.FEIGN_FAILURE);
			}

			@Override
			public RestResult<List<ReviseRecordVO>> getReviseRecord(String taskRegisterId)
			{
				log.error("获取修改痕迹：", arg0);
				return RestResult.failure(RestCode.FEIGN_FAILURE);
			}
		};
	}


}
