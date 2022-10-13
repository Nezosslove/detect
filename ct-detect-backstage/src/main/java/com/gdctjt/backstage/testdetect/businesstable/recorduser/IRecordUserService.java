package com.gdctjt.backstage.testdetect.businesstable.recorduser;

import com.gdctjt.backstage.core.service.IBackService;

import java.util.List;

/**
 * 记录人员签名 service
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
public interface IRecordUserService extends IBackService<RecordUser>
{

	/**
	 * 获取签名信息
	 * @author zhangke
	 * @date 2022/4/13 9:58
	 * @param busKey 业务id
	 * @return RecordUserVO
	 */
	RecordUserVO getByBusKey(String busKey);

	/**
	 * 获取签名信息
	 * @author houxiaohui
	 * @date 2022/6/13 16:00
	 * @param recordReviewId	试验检测Id
	 * @return com.gdctjt.backstage.testdetect.businesstable.recorduser.RecordUser
	 */
	List<RecordUser> getByRecordReviewId(String recordReviewId);

	/**
	 * 获取签名信息
	 * @author houxiaohui
	 * @date 2022/6/13 16:00
	 * @param idList	试验检测Id
	 * @return com.gdctjt.backstage.testdetect.businesstable.recorduser.RecordUser
	 */
	List<RecordUser> getByRecordReviewIdIn(List<String> idList);

	/**
	 * 获取空数据（用于前端不报错）
	 * @author houxiaohui
	 * @date 2022/6/17 13:41
	 * @return com.gdctjt.backstage.testdetect.businesstable.recorduser.RecordUserVO
	 */
	RecordUserVO getDefaultData();

	/**
	 * 批量保存
	 * @author leiyunhong
	 * @date 2022-08-30 10:29:35
	 * @param recordUserList
	 */
	List<RecordUser> saveAll(List<RecordUser> recordUserList);
}
