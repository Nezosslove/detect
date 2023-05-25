package com.gdctjt.feign.upload.file;

import com.gdctjt.core.model.RestResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import springfox.documentation.annotations.ApiIgnore;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Map;

/**
 * @author zhangke
 */
@RequestMapping("/file")
@Api(tags = {"file"})
@FeignClient(value = "ct-detect-upload", fallbackFactory = FileFeignFallback.class)
public interface IFileFeign {

	/**
	 * 确认文件上传
	 * @author chenguang </p>
	 * @date 2021年8月21日上午10:35:53</p>
	 * @param attachmentIds
	 * @return</p>
	 */
	@GetMapping("confirmAttachment")
	RestResult confirmAttachment(@RequestParam("attachmentIds") String attachmentIds);


	@GetMapping(value = "findBySessionId")
	@ApiOperation(value = "通过sessionId查询关联文件", notes = "根据sessionId查询关联的附件信息")
	RestResult<List<AttachmentVO>> findBySessionId(@RequestParam("sessionId")String sessionId);

	@GetMapping(value = "findBySessionIds")
	@ApiOperation(value = "通过sessionIds查询关联文件", notes = "根据sessionIds查询关联的附件信息")
	RestResult<List<AttachmentVO>> findBySessionIds(@RequestParam("sessionIds")String sessionIds);
	
	@PostMapping(value = "/feign/getPreviewUrlMap")
	@ApiOperation(value = "根据sessionIdList获取urlMap")
	@ApiIgnore
	RestResult<Map<String, List<String>>> getPreviewUrlMap(@RequestBody List<String> sessionIdList);
}
