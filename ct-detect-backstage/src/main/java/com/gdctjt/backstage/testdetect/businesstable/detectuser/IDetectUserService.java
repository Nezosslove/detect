package com.gdctjt.backstage.testdetect.businesstable.detectuser;

import com.gdctjt.backstage.core.service.IBackService;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.RecordUser;
import com.gdctjt.backstage.testdetect.businesstable.reviewUser.ReviewUser;
import com.gdctjt.backstage.testdetect.businesstable.reviewUser.ReviewUserVO;

import java.util.List;

/**
 * 记录人员签名 service
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
public interface IDetectUserService extends IBackService<DetectUser>
{

	/**
	 * 获取签名信息
	 * @author zhangke
	 * @date 2022/4/13 9:58
	 * @param busKey 业务id
	 * @return RecordUser
	 */
	DetectUserVO getByBusKey(String busKey);


	/**
	 * 获取签名信息
	 * @author houxiaohui
	 * @date 2022/6/13 16:00
	 * @param idList	试验检测Id
	 * @return com.gdctjt.backstage.testdetect.businesstable.recorduser.RecordUser
	 */
	List<DetectUser> getByRecordReviewIdIn(List<String> idList);
	/**
	 * 获取签名信息
	 * @author houxiaohui
	 * @date 2022/6/13 15:55
	 * @param recordReviewId	试验检测Id
	 * @return com.gdctjt.backstage.testdetect.businesstable.reviewUser.ReviewUser
	 */
	List<DetectUser> getByRecordReviewId(String recordReviewId);

	/**
	 * 获取空数据（用于前端不报错）
	 * @author houxiaohui
	 * @date 2022/6/17 13:40
	 * @return com.gdctjt.backstage.testdetect.businesstable.reviewUser.ReviewUserVO
	 */
	DetectUserVO getDefaultData();

	/**
	 * 批量保存
	 * @author leiyunhong
	 * @date 2022-08-30 10:31:37
	 * @param detectUserList
	 */
	List<DetectUser> saveAll(List<DetectUser> detectUserList);
}
