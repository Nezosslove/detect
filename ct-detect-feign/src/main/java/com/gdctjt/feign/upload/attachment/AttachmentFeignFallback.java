package com.gdctjt.feign.upload.attachment;

import com.gdctjt.core.enums.RestCode;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.feign.backstage.user.IUserFeign;
import feign.hystrix.FallbackFactory;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class AttachmentFeignFallback implements FallbackFactory<IAttachmentFeign>
{

	@Override
	public IAttachmentFeign create(Throwable arg0)
	{
		return new IAttachmentFeign()
		{

			@Override
			public RestResult<String> findSessionIdByAttachmentId(String attachmentId)
			{
				log.error("验证失败：", arg0);
				return RestResult.failure(RestCode.FEIGN_FAILURE);
			}

			@Override
			public RestResult saveOrUpdateAttachmentList(String attachmentStringList)
			{
				log.info("saveOrUpdateAttachmentList保存", arg0);
				return RestResult.failure(RestCode.FAILURE);
			}

			@Override
			public RestResult deleteBySessionId(String sessionId)
			{
				log.info("删除 :", arg0);
				return RestResult.failure(RestCode.FAILURE);
			}
		};
	}

}
