package com.gdctjt.feign.upload.minio;

import com.gdctjt.core.enums.RestCode;
import com.gdctjt.core.model.RestResult;
import feign.hystrix.FallbackFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

/**
 * minio熔断.
 * @author yekuncai
 * @date 2019-08-19 15:41:33
 */
@Component
public class MinioFallback implements FallbackFactory<IMinioFeign>
{

	private static final Logger LOGGER = LoggerFactory.getLogger(MinioFallback.class);

	@Override
	public IMinioFeign create(Throwable arg0)
	{
		return new IMinioFeign()
		{

			@Override
			public RestResult uploadFile(MultipartFile[] files, String sessionId)
			{
				MinioFallback.LOGGER.info("上传 :", arg0);
				return RestResult.failure(RestCode.FEIGN_FAILURE);
			}

			@Override
			public RestResult uploadByFiles(MinioDTO minioDTO)
			{
				MinioFallback.LOGGER.info("上传失败 :", arg0);
				return RestResult.failure(RestCode.FEIGN_FAILURE);
			}

			@Override
			public ResponseEntity<byte[]> download(String id)
			{
				MinioFallback.LOGGER.info("下载 :", arg0);
				return null;
			}

			@Override
			public RestResult remove(String id)
			{
				MinioFallback.LOGGER.info("删除 :", arg0);
				return RestResult.failure(RestCode.FEIGN_FAILURE);
			}

			@Override
			public RestResult findBysessionId(String sessionId)
			{
				MinioFallback.LOGGER.info("查询 :", arg0);
				return RestResult.failure(RestCode.FEIGN_FAILURE);
			}

			@Override
			public RestResult<List<MinioVO>> urlFindBySessionId(String sessionId)
			{
				MinioFallback.LOGGER.info("根据sessionId获取url :", arg0);
				return RestResult.failure(RestCode.FEIGN_FAILURE);
			}

			@Override
			public RestResult uploadSystemIcon(MultipartFile[] files, String sessionId)
			{
				MinioFallback.LOGGER.info("上传系统图标 :", arg0);
				return RestResult.failure(RestCode.FEIGN_FAILURE);
			}

			@Override
			public RestResult deleteBySessionId(String sessionId) {
				MinioFallback.LOGGER.info("删除 :", arg0);
				return RestResult.failure(RestCode.FEIGN_FAILURE);
			}

			@Override
			public RestResult updateMinioPermission(String userIds, String sessionId) {
				MinioFallback.LOGGER.info("更新文件权限 :", arg0);
				return RestResult.failure(RestCode.FEIGN_FAILURE);
			}

			@Override
			public RestResult bsFileSaveBack(String sessionId, String docName, String docType, String param,
					String module, String bpmStatus) {
				MinioFallback.LOGGER.info("毕生回存 :", arg0);
				return RestResult.failure(RestCode.FEIGN_FAILURE);
			}

			@Override
			public RestResult uploadSignature(FileMessage fileMessage) {
				MinioFallback.LOGGER.info("上传文件失败 :", arg0);
				return RestResult.failure(RestCode.FEIGN_FAILURE);
			}

			@Override
			public RestResult getSignatureUrl(String sessionId) {
				MinioFallback.LOGGER.info("获取文件失败 :", arg0);
				return RestResult.failure(RestCode.FEIGN_FAILURE);
			}

			@Override
			public RestResult<List<MinioVO>> getImageUrlList(MinioVO minioVO) {
				MinioFallback.LOGGER.info("获取图片文件失败 :", arg0);
				return RestResult.failure(RestCode.FEIGN_FAILURE);
			}

			@Override
			public RestResult getFileContent(String name, String type) {
				MinioFallback.LOGGER.info("获取图片文件失败 :", arg0);
				return RestResult.failure(RestCode.FEIGN_FAILURE);
			}

			@Override
			public RestResult<List<MinioVO>> getMinioBySessionId(String sessionIds) {
				MinioFallback.LOGGER.info("工会物资获取图片文件失败 :", arg0);
				return RestResult.failure(RestCode.FEIGN_FAILURE);
			}

			@Override
			public RestResult<List<MinioVO>> getMinioByUserIdAndFileType(MinioVO vo) {
				MinioFallback.LOGGER.info("工会物资获取个人签名文件失败 :", arg0);
				return RestResult.failure(RestCode.FEIGN_FAILURE);
			}

			@Override
			public RestResult<List<byte[]>> downloadBySessionId(String sessionId)
			{
				MinioFallback.LOGGER.info("下载文件失败 :", arg0);
				return RestResult.failure(RestCode.FEIGN_FAILURE);
			}

			@Override
			public RestResult<byte[]> downloadByAttachmentId(String attachmentId)
			{
				MinioFallback.LOGGER.info("下载文件失败 :", arg0);
				return RestResult.failure(RestCode.FEIGN_FAILURE);
			}

			@Override
			public RestResult<Map<String, List<byte[]>>> downloadBySessionIds(List<String> sessionIds)
			{
				MinioFallback.LOGGER.info("下载文件失败 :", arg0);
				return RestResult.failure(RestCode.FEIGN_FAILURE);
			}

			@Override
			public RestResult copyBySessionId(String resSessionId, String disSessionId)
			{
				MinioFallback.LOGGER.info("复制文件失败 :", arg0);
				return RestResult.failure(RestCode.FEIGN_FAILURE);
			}

			@Override
			public RestResult saveAll(List<MinioVO> voList)
			{
				MinioFallback.LOGGER.info("保存文件信息失败 :", arg0);
				return RestResult.failure(RestCode.FEIGN_FAILURE);
			}

			@Override
			public RestResult getOne(String id) {
				MinioFallback.LOGGER.info("获取文件信息 :", arg0);
				return RestResult.failure(RestCode.FEIGN_FAILURE);
			}

			@Override
			public RestResult<Map<String, List<String>>> getPreviewUrlMap(List<String> sessionIdList)
			{
				MinioFallback.LOGGER.info("通过sessionIdList获取url失败：", arg0);
				return RestResult.failure(RestCode.FEIGN_FAILURE);
			}

		};
	}
}
