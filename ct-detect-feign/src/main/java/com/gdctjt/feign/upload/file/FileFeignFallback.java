package com.gdctjt.feign.upload.file;

import com.gdctjt.core.enums.RestCode;
import com.gdctjt.core.model.RestResult;
import feign.hystrix.FallbackFactory;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Slf4j
@Component
public class FileFeignFallback implements FallbackFactory<IFileFeign>{

	@Override
	public IFileFeign create(Throwable arg0) {
		return new IFileFeign() {

			@Override
			public RestResult confirmAttachment(String attachmentIds) {
				log.error("验证失败：", arg0);
				return RestResult.failure(RestCode.FAILURE);
			}

			@Override
			public RestResult<List<AttachmentVO>> findBySessionId(String sessionId)
			{
				log.error("获取文件信息失败：", arg0);
				return RestResult.failure(RestCode.FAILURE);
			}

			@Override
			public RestResult<List<AttachmentVO>> findBySessionIds(String sessionIds)
			{
				log.error("获取文件信息失败：", arg0);
				return RestResult.failure(RestCode.FAILURE);
			}

			@Override
			public RestResult<Map<String, List<String>>> getPreviewUrlMap(List<String> sessionIdList)
			{
				log.error("获取文件信息失败：", arg0);
				return RestResult.failure(RestCode.FAILURE);
			}
			@Override
			public RestResult<Map<String, List<String>>> getBatchObjectUrl(List<String> idList)
			{
				log.error("批量获取文件外链失败：", arg0);
				return RestResult.failure(RestCode.FAILURE);
			}

			@Override
			public RestResult<String> getObjectUrl(String id)
			{
				log.error("获取文件外链失败：", arg0);
				return RestResult.failure(RestCode.FAILURE);
			}
		};
	}
}
