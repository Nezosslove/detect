package com.gdctjt.backstage.core.rabbitmq.receiver;

import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.serializer.SimplePropertyPreFilter;
import com.gdctjt.backstage.core.constant.DetectConstant;
import com.gdctjt.backstage.core.minio.MinioConfig;
import com.gdctjt.backstage.core.util.MdbUtils;
import com.gdctjt.backstage.testdata.detectmdbdata.IDetectMdbDataService;
import com.gdctjt.backstage.testdetect.datareturnrecord.DataReturnRecord;
import com.gdctjt.backstage.testdetect.datareturnrecord.IDataReturnRecordService;
import com.gdctjt.backstage.testdetect.datareturnrecord.MinioMsgDTO;
import com.gdctjt.backstage.testdetect.instrument.IInstrumentService;
import com.gdctjt.backstage.testdetect.instrument.Instrument;
import com.gdctjt.backstage.testdetect.instrumentpassword.IInstrumentPasswordService;
import com.gdctjt.backstage.testdetect.instrumentpassword.InstrumentPassword;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import com.gdctjt.feign.upload.attachment.IAttachmentFeign;
import com.gdctjt.feign.upload.file.AttachmentVO;
import com.gdctjt.rabbitmq.base.constant.DetectRabbitMQConstant;
import com.google.gson.Gson;
import com.rabbitmq.client.Channel;
import io.minio.MinioClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.hsqldb.Database;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

/**
 * detect_mdb_queue消费者
 * @author yekuncai
 * @date 2023/3/31 10:36
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class DetectMDBReceiver
{
	private final RabbitTemplate rabbitTemplate;
	private final MinioClient minioClient;
	private final MinioClient mdbMinioClient;
	private final MinioConfig minioConfig;
	private final IInstrumentService instrumentService;
	private final IAttachmentFeign attachmentFeign;
	private final IDataReturnRecordService dataReturnRecordService;
	private final IInstrumentPasswordService instrumentPasswordService;
	private final IDetectMdbDataService detectMdbDataService;

	@SuppressWarnings("static-access")
	@RabbitListener(queues = DetectRabbitMQConstant.DETECT_MDB_QUEUE)
	public void process(Message message, Channel channel) throws IOException
	{
		boolean result = false;
		try
		{
			String json = new String(message.getBody());
			if(Util.blank.isNotBlank(json))
			{
				log.info("DetectMDBReceiver消费Json【"+ json +"】");
				messgeHandler(json);
			}
			result = true;
		}
		catch(Exception e)
		{
			result = false;
			e.printStackTrace();
		}
		finally
		{
			// 采用手动应答模式
			if(channel.isOpen())
			{
				if(result)
				{
					channel.basicAck(message.getMessageProperties().getDeliveryTag(), false);
				}
				else
				{
					// 消息消费时出问题了，需要将消息重回队列中（TODO 重回队列可能会导致队列阻塞）
					channel.basicNack(message.getMessageProperties().getDeliveryTag(), false, false);
				}
			}
		}
	}

	private void messgeHandler(String json)
	{
		Gson gson = new Gson();
		MinioMsgDTO minioMsgDTO;
		try
		{
			minioMsgDTO = gson.fromJson(json, MinioMsgDTO.class);
		}
		catch (Exception e)
		{
			e.printStackTrace();
			log.error("==============detect_mdb_queue监测事件消息转化对象发生异常，json：================" + json);
			return;
		}
		String key = minioMsgDTO.getKey();
		InputStream inputStream = null;
		Connection connection = null;
		String filePath = "";
		try
		{
			String sessionId = IdUtil.fastSimpleUUID();
			String path = Util.fileUtil.getFilePath() + "/mdb_queue" + StrUtil.SLASH + sessionId;
			FileUtil.mkdir(path);
			DataReturnRecord dataReturnRecord = new DataReturnRecord();
			// 根据文件夹名称获取编号
			String[] split = key.split("/");
			String mdbBucketName = split[0];
			String instrumentCode = split[1];
			dataReturnRecord.setInstrumentCode(instrumentCode);
			// 根据文件名称获取实验时间
			String fileName = FileUtil.getName(key);
			String[] split1 = fileName.split("_");
			Date testDate = DateUtil.parse(split1[0], DatePattern.PURE_DATETIME_PATTERN);
			fileName = fileName.replace(split1[0] + "_", "");
			filePath = path + StrUtil.SLASH + fileName;
			inputStream = mdbMinioClient.getObject(mdbBucketName, key.replace(mdbBucketName + "/", ""));
			File file = FileUtil.writeFromStream(inputStream, filePath);
			dataReturnRecord.setFileName(fileName);
			// 实验时间：创建时间
			dataReturnRecord.setTestDate(testDate);
			// 重复推送文件
			DataReturnRecord returnRecord = this.dataReturnRecordService.findByInstrumentCodeAndFileNameAndTestDate(instrumentCode, fileName, testDate);
			if (Util.blank.isNotBlank(returnRecord))
			{
				dataReturnRecord = returnRecord;
			}
			Instrument instrument = instrumentService.findByCode(instrumentCode);
			List<InstrumentPassword> instrumentPasswordList = null;
			if (Util.blank.isNotBlank(instrument))
			{
				dataReturnRecord.setDeptId(instrument.getDeptId());
				dataReturnRecord.setTestType(instrument.getTestType());
				instrumentPasswordList = instrumentPasswordService.findByInstrumentCode(instrument.getCode());
			}
			String suffix = FileUtil.getSuffix(fileName);
			// 如果是mdb文件尝试获取试验类型
			if (DetectConstant.TEST_DATABASE_TYPE_MDB.equals(suffix))
			{
				String testType = null;
				if (Util.blank.isNotBlank(instrumentPasswordList))
				{
					for (InstrumentPassword instrumentPassword : instrumentPasswordList)
					{
						connection = MdbUtils.getConnection(filePath, "", instrumentPassword.getPassword());
						if (Util.blank.isNotBlank(connection))
						{
							break;
						}
					}
				}
				else
				{
					connection = MdbUtils.getConnection(filePath, "", "");
				}
				// 连接成功存在ReportParam表
				if (Util.blank.isNotBlank(connection) && MdbUtils.existTable(connection, DataReturnRecord.TESTTYPE_TABLE))
				{
					// 获取实验类型
					ResultSet resultSet = MdbUtils.getResultSet(connection, DataReturnRecord.TESTTYPE_TABLE);
					if (Util.blank.isNotBlank(resultSet))
					{
						while (resultSet.next())
						{
							if (Util.blank.isNotBlank(resultSet.getString(DataReturnRecord.TESTTYPE_COLUMN)))
							{
								testType = resultSet.getString(DataReturnRecord.TESTTYPE_COLUMN);
							}
						}
					}
					MdbUtils.closeA1l(connection, null, resultSet, null);
				}
				if (Util.blank.isNotBlank(testType))
				{
					dataReturnRecord.setTestType(testType);
				}
			}
			uploadFile(suffix, Collections.singletonList(filePath), sessionId, new Date());
			// 删除旧的附件
			if (Util.blank.isNotBlank(dataReturnRecord.getSessionId()))
			{
				this.attachmentFeign.deleteBySessionId(dataReturnRecord.getSessionId());
			}
			dataReturnRecord.setSessionId(sessionId);
			dataReturnRecord = dataReturnRecordService.saveOrUpdate(dataReturnRecord);
			// 读取实验数据
			this.detectMdbDataService.readMdbData(instrument, dataReturnRecord, filePath, suffix, instrumentPasswordList);
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
		finally
		{
			try
			{
				if (Util.blank.isNotBlank(inputStream))
				{
					inputStream.close();
				}
				MdbUtils.closeA1l(connection, null, null, null);
				File dbFile = new File(filePath);
				if(dbFile.exists())
				{
					boolean delete = dbFile.delete();
				}
			}
			catch (Exception e)
			{
				e.printStackTrace();
			}
		}
	}

	/**
	 * 将文件上传到minio服务器
	 * @author leiyunhong
	 * @date 2021-07-05 16:40:30
	 * @param suffixFileName 文件后缀
	 * @param filePaths 文件名称列表
	 * @param sessionId 附件关联id
	 * @param uploadTime 上传时间
	 */
	@SuppressWarnings("deprecation")
	private RestResult uploadFile(String suffixFileName, List<String> filePaths, String sessionId, Date uploadTime)
	{
		List<AttachmentVO> attachmentVOList = new ArrayList<>();
		FileInputStream inputStream = null;
		for (String filePath : filePaths)
		{
			try
			{
				if (StrUtil.endWith(filePath, suffixFileName) && FileUtil.exist(filePath))
				{
					AttachmentVO attachmentVO = new AttachmentVO();
					// minio上传文件
					File file = new File(filePath);
					inputStream = new FileInputStream(file);
					String bucketName = minioConfig.getBucketName();
					String objectName = "file-" + IdUtil.fastSimpleUUID() + "." + suffixFileName;
					this.minioClient.putObject(bucketName, objectName, inputStream, inputStream.available(), "application/octet-stream");
					// 上传时间
					attachmentVO.setUploadTime(uploadTime);
					// 上传后的文件名
					attachmentVO.setFileName(objectName);
					// 文件大小
					attachmentVO.setFileSize(file.length());
					// 文件类型
					attachmentVO.setFileType(suffixFileName);
					// 原文件名
					String originalFileName = FileUtil.getName(filePath);
					attachmentVO.setOriginalFileName(originalFileName);
					// 文件存储节点
					attachmentVO.setBucketName(bucketName);
					// 相关联sessionId
					attachmentVO.setSessionId(sessionId);
					// 状态status
					attachmentVO.setStatus(Constant.file.FILE_FINISHED);
					// 确认标识
					attachmentVO.setConfirmFlag(Constant.operate.YES);
					attachmentVOList.add(attachmentVO);
				}
			}
			catch (Exception e)
			{
				e.printStackTrace();
			}
			finally
			{
				if (inputStream != null)
				{
					try
					{
						inputStream.close();
					}
					catch (IOException e)
					{
						e.printStackTrace();
					}
				}
			}
		}
		// 发送附件信息到upload服务，保存附件信息，排除minioDTO中多余字段
		SimplePropertyPreFilter filter = new SimplePropertyPreFilter(AttachmentVO.class);
		filter.getExcludes().add("url");
		filter.getExcludes().add("name");
		filter.getExcludes().add("bytes");
		String newAttachmentDtoListJson = JSONObject.toJSONString(attachmentVOList, filter);
		return attachmentFeign.saveOrUpdateAttachmentList(newAttachmentDtoListJson);
	}
}
