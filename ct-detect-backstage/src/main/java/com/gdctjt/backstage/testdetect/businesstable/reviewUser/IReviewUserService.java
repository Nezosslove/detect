package com.gdctjt.backstage.testdetect.businesstable.reviewUser;

import com.gdctjt.backstage.core.service.IBackService;

/**
 * 记录人员签名 service
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
public interface IReviewUserService extends IBackService<ReviewUser>
{

	/**
	 * 获取签名信息
	 * @author zhangke
	 * @date 2022/4/13 9:58
	 * @param busKey 业务id
	 * @return RecordUser
	 */
	ReviewUserVO getByBusKey(String busKey);

	/**
	 * 获取签名信息
	 * @author houxiaohui
	 * @date 2022/6/13 15:55
	 * @param recordReviewId	试验检测Id
	 * @return com.gdctjt.backstage.testdetect.businesstable.reviewUser.ReviewUser
	 */
	ReviewUser getByRecordReviewId(String recordReviewId);

	/**
	 * 获取空数据（用于前端不报错）
	 * @author houxiaohui
	 * @date 2022/6/17 13:40
	 * @return com.gdctjt.backstage.testdetect.businesstable.reviewUser.ReviewUserVO
	 */
	ReviewUserVO getDefaultData();
}
