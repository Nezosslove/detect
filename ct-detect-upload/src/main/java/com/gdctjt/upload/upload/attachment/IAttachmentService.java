package com.gdctjt.upload.upload.attachment;

import java.io.InputStream;
import java.util.List;
import java.util.Map;

import com.gdctjt.upload.base.service.IUploadService;

/**
 * 附件接口
 * 
 * @author chenguang
 * @date 2019-10-23 12:03:25
 */
public interface IAttachmentService extends IUploadService<Attachment>
{

	/**
	 * 根据md5唯一标识查询一条附件数据
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2019-10-23 13:45:44
	 *       </p>
	 * @param identifier
	 * @return
	 *         </p>
	 */
	Attachment findByIdentifier(String identifier);

	/**
	 * 更新附件状态
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2019-10-23 14:07:21
	 *       </p>
	 * @param id
	 * @param fileVerify
	 *                   </p>
	 */
	void updateStatus(String id, String fileVerify);

	/**
	 * 更新文件信息
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2019-10-23 14:29:38
	 *       </p>
	 * @param id
	 * @param filename
	 * @param bucketName
	 *                   </p>
	 */
	void updateAttachment(String id, String filename, String bucketName);

	/**
	 * 获取文件流
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2020年1月30日上午10:48:25
	 *       </p>
	 * @param bucketName
	 * @param fileName
	 * @param startByte
	 * @param length
	 * @return
	 * </p>
	 */
	InputStream getDownloadInputStream(String bucketName, String fileName, long startByte, long length);

	/**
	 * 统计当前文件对应的附件数量
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2019-10-23 14:51:32
	 *       </p>
	 * @param identifier
	 * @return
	 *         </p>
	 */
	int countByDelFlagAndIdentifier(String identifier);

	/**
	 * 根据sessionId查询附件关联信息
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2019-10-23 15:00:43
	 *       </p>
	 * @param sessionId
	 * @return
	 *         </p>
	 */
	List<Attachment> findBySessionId(String sessionId);

	/**
	 * 确认文件
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2021-8-23 15:00:43
	 *       </p>
	 * @param sessionId
	 * @return
	 *         </p>
	 */
	void confirmAttachment(List<String> sessionId);

	/**
	 * 获取指定sessionId的附件数据（因试验检测留痕上传图片confirmFlag为空）
	 * @author houxiaohui
	 * @date 2022/6/27 16:16
	 * @param sessionId	sessionId
	 * @return java.util.List<com.gdctjt.upload.upload.attachment.Attachment>
	 */
	List<Attachment> getDetectAttachmentList(String sessionId);

	/**
	 * 获取指定sessionIdList的附件数据（因试验检测留痕上传图片confirmFlag为空）
	 * @author houxiaohui
	 * @date 2022/6/27 16:16
	 * @param sessionIdList	sessionIdList
	 * @return java.util.List<com.gdctjt.upload.upload.attachment.Attachment>
	 */
	List<Attachment> getDetectAttachmentList(List<String> sessionIdList);

	/**
	 * 批量保存
	 * @author leiyunhong
	 * @date 2022-07-11 14:35:06
	 * @param attachmentList
	 */
	List<Attachment> saveAll(List<Attachment> attachmentList);

	/**
	 * 批量获取文件外链
	 * @author xiaoqiang
	 * @date 2021年8月29日
	 * @param idList 文件id集合
	 * @return Map<String, List<String>>
	 */
	Map<String, List<String>> getBatchObjectUrl(List<String> idList);

	/**
	 * 根据sessionId批量查询附件关联信息
	 * @author chenguang </p>
	 * @date 2019-10-23 15:00:43 </p>
	 * @param sessionIdList
	 * @return </p>
	 */
	List<Attachment> findBySessionIdIn(List<String> sessionIdList);

	/**
	 * 获取文件外链
	 * @author zhangke
	 * @date 2021/8/14 16:48
	 * @param id 文件id
	 * @return 文件外链
	 */
	String getObjectUrl(String id);
}
