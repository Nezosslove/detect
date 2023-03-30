package com.gdctjt.feign.upload.minio;

import com.gdctjt.core.model.RestResult;
import com.gdctjt.feign.config.FeignMultipartSupportConfig;
import io.swagger.annotations.Api;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import springfox.documentation.annotations.ApiIgnore;

import java.util.List;
import java.util.Map;

/**
 * minio接口.
 * 
 * @author yekuncai
 * @date 2019-08-19 15:40:58
 */
@RequestMapping("/sys/at/minio")
@Api(tags = { "附件信息minio" })
@FeignClient(value = "ct-detect-upload", fallbackFactory = MinioFallback.class, configuration = FeignMultipartSupportConfig.class)
public interface IMinioFeign {
	@RequestMapping(value = "upload", method = RequestMethod.POST, produces = {
			MediaType.APPLICATION_JSON_UTF8_VALUE }, consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public RestResult uploadFile(@RequestPart(value = "files") MultipartFile[] files,
								 @RequestParam("sessionId") String sessionId);

	@PostMapping(value = "uploadByFiles")
	RestResult<List<MinioVO>> uploadByFiles(@RequestBody MinioDTO minioDTO);

	@RequestMapping(value = "download", method = RequestMethod.GET)
	public ResponseEntity<byte[]> download(@RequestParam("id") String id);

	@RequestMapping(value = "delete", method = RequestMethod.DELETE)
	public RestResult remove(@RequestParam("id") String id);

	@RequestMapping(value = "deleteBySessionId", method = RequestMethod.DELETE)
	public RestResult deleteBySessionId(@RequestParam("sessionId") String sessionId);

	@RequestMapping(value = "findBySessionId", method = RequestMethod.GET)
	public RestResult<List<MinioVO>> findBysessionId(@RequestParam("sessionId") String sessionId);

	@RequestMapping(value = "urlFindBySessionId", method = RequestMethod.GET)
	RestResult<List<MinioVO>> urlFindBySessionId(@RequestParam("sessionId") String sessionId);

	@RequestMapping(value = "getOne", method = RequestMethod.GET)
	public RestResult getOne(@RequestParam("id") String id);

	@RequestMapping(value = "uploadSystemIcon", method = RequestMethod.POST, produces = {
			MediaType.APPLICATION_JSON_UTF8_VALUE }, consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public RestResult uploadSystemIcon(@RequestPart(value = "files") MultipartFile[] files,
                                       @RequestParam("sessionId") String sessionId);

	@RequestMapping(value = "updatePermission", method = RequestMethod.POST)
	public RestResult updateMinioPermission(@RequestParam("userIds") String userIds,
                                            @RequestParam("sessionId") String sessionId);

	@RequestMapping(value = "bsFileSaveBack", method = RequestMethod.POST)
	public RestResult bsFileSaveBack(@RequestParam("sessionId") String sessionId, @RequestParam("docName") String docName,
                                     @RequestParam("docType") String docType, @RequestParam("param") String param,
                                     @RequestParam("module") String module, @RequestParam("bpmStatus") String bpmStatus);

	@PostMapping(value = "uploadSignature")
	RestResult uploadSignature(@RequestBody FileMessage fileMessage);

	@GetMapping(value = "getSignatureUrl")
	RestResult getSignatureUrl(@RequestParam("sessionId") String sessionId);

	@PostMapping(value = "getImageUrlList")
	RestResult<List<MinioVO>> getImageUrlList(@RequestBody MinioVO minioVO);

	@GetMapping(value = "getFileContent")
	RestResult getFileContent(@RequestParam("name") String name, @RequestParam("type") String type);

	@GetMapping(value = "getMinioBySessionId")
	RestResult<List<MinioVO>> getMinioBySessionId(@RequestParam("sessionIds") String sessionIds);

	@PostMapping(value = "getMinioByUserIdAndFileType")
	RestResult<List<MinioVO>> getMinioByUserIdAndFileType(@RequestBody MinioVO vo);

	/**
	 * 下载文件
	 * @author zhangke
	 * @date 2021/5/17 18:10
	 * @param sessionId 文件组id
	 * @return ResponseEntity<List<byte[]>>
	 */
	@RequestMapping(value = "downloadBySessionId", method = RequestMethod.GET)
	RestResult<List<byte[]>> downloadBySessionId(@RequestParam("sessionId") String sessionId);

	/**
	 * 下载文件
	 * @author zhangke
	 * @date 2021/5/17 18:10
	 * @param attachmentId 文件id
	 * @return ResponseEntity<List<byte[]>>
	 */
	@RequestMapping(value = "downloadByAttachmentId", method = RequestMethod.GET)
	RestResult<byte[]> downloadByAttachmentId(@RequestParam("attachmentId") String attachmentId);

	/**
	 * 批量下载文件
	 * @author zhangke
	 * @date 2021/5/17 18:10
	 * @param sessionIds 文件组ids
	 * @return ResponseEntity<List<byte[]>>
	 */
	@RequestMapping(value = "downloadBySessionIds", method = RequestMethod.GET)
	RestResult<Map<String, List<byte[]>>> downloadBySessionIds(@RequestParam("sessionIds") List<String> sessionIds);

	/**
	 * 复制文件信息
	 * @author zhangke
	 * @date 2021/7/2 16:56
	 * @param resSessionId 源文件组id
	 * @param disSessionId 复制的组id
	 * @return RestResult
	 */
	@PostMapping(value = "copyBySessionId")
	RestResult copyBySessionId(@RequestParam("resSessionId") String resSessionId, @RequestParam("disSessionId") String disSessionId);

	/**
	 * 保存minio信息
	 * @author zhangke
	 * @date 2021/7/4 21:34
	 * @param voList
	 * @return
	 */
	@ApiIgnore
	@PostMapping(value = "feign/saveAll")
	RestResult saveAll(@RequestBody List<MinioVO> voList);

	/**
	 * 通过ID获取数据
	 * @author linjianhui
	 * @date 2021年11月25日
	 * @param sessionIdList sessionIdList
	 * @return RestResult
	 */
	@RequestMapping(value = "/feign/getPreviewUrlMap", method = RequestMethod.GET)
	RestResult<Map<String, List<String>>> getPreviewUrlMap(@RequestParam("sessionIdList") List<String> sessionIdList);

}
