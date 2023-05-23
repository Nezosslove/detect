package com.gdctjt.feign.upload.attachment;

import com.gdctjt.core.model.RestResult;
import io.swagger.annotations.Api;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

@RequestMapping("/attachment")
@Api(tags = { "attachment" })
@FeignClient(value = "ct-detect-upload", fallbackFactory = AttachmentFeignFallback.class)
public interface IAttachmentFeign
{

	/**
	 * 保存用户头像信息
	 *
	 * @author chenguang
	 *         </p>
	 * @date 2020年12月27日上午10:35:53
	 *       </p>
	 * @return
	 * </p>
	 */
	@PostMapping("findSessionIdByAttachmentId")
	public RestResult<String> findSessionIdByAttachmentId(@RequestParam("attachmentId") String attachmentId);

	@RequestMapping(value = "saveOrUpdateAttachmentList", method = RequestMethod.POST)
	RestResult saveOrUpdateAttachmentList(@RequestParam(value="attachmentStringList") String attachmentStringList);

	@RequestMapping(value = "deleteBySessionId", method = RequestMethod.DELETE)
	RestResult deleteBySessionId(@RequestParam("sessionId") String sessionId);
}
