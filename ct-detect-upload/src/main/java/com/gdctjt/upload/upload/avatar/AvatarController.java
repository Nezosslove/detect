package com.gdctjt.upload.upload.avatar;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Base64;
import java.util.Base64.Encoder;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gdctjt.core.controller.BaseController;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import com.gdctjt.feign.backstage.user.IUserFeign;
import com.gdctjt.upload.upload.file.IFileService;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import io.minio.MinioClient;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 用户头像 controller
 * 
 * @author chenguang
 *         </p>
 * @date 2020年12月25日下午4:12:52
 *       </p>
 */
@RestController
@RequestMapping("/avatar")
@Api(tags = { "用户头像上传模块" })
public class AvatarController extends BaseController<Avatar>
{

	@Autowired
	private IAvatarService avatorService;
	@Autowired
	private IFileService fileService;
	@Autowired
	private IUserFeign userFeign;
	@Autowired
	private MinioClient minioClient;

	@PostMapping("upload")
	@ApiOperation(value = "上传头像.")
	public RestResult<String> findBySessionId(String avatarOfBase64, String userId) throws Exception
	{
		if (StrUtil.isBlank(userId)) // 参数中的userId为空,说明是本人传的头像
		{
			userId = getUserId();
		}
		byte[] avatorByte = Base64.getDecoder().decode(avatarOfBase64);
		InputStream fis = new ByteArrayInputStream(avatorByte);
		String bucketName = "avatar";
		String objectName = "file-" + Util.uuid.get32UUID() + ".png";
		minioClient.putObject(bucketName, objectName, fis, null, null, null, "application/octet-stream");
		Avatar avator = avatorService.findByUserId(userId);
		if (ObjectUtil.isNotNull(avator))
		{ // 更新
			minioClient.removeObject(avator.getBucketName(), avator.getFileName()); // 删除文件服务器原来的图片
			avatorService.updateAvator(avator.getId(), objectName, bucketName); // 更新用户头像信息
		}
		else
		{ // 新增
			Avatar avator2 = new Avatar();
			avator2.setBucketName(bucketName);
			avator2.setFileName(objectName);
			avator2.setUserId(userId);
			avatorService.saveOrUpdate(avator2);
		}
		userFeign.updateAvatar(userId, objectName);
		return RestResult.ok(objectName);
	}

	@PostMapping("get")
	@ApiOperation(value = "获取用户个人头像.")
	public RestResult<String> get()
	{
		String userId = getUserId();
		Avatar avator = avatorService.findByUserId(userId);
		if (ObjectUtil.isNotNull(avator))
		{
			byte[] fileByte = this.fileService.getDownloadByte(avator.getBucketName(), avator.getFileName());
			Encoder encoder = Base64.getEncoder();// 转换成base64编码格式
			RestResult<String> restResult = RestResult.ok();
			restResult.setData(encoder.encodeToString(fileByte));
			return restResult;
		}
		else
		{
			return RestResult.ok();
		}
	}
}
