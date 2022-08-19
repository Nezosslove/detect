package com.gdctjt.report.testdetect.businesstable.detectuser;

import com.gdctjt.core.service.IService;

import java.util.List;
import java.util.Map;

/**
 * 记录人员签名 service
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
public interface IDetectUserService extends IService<DetectUser>
{
	/**
	 * 获取指定业务表的检测人全部签名
	 * @author houxiaohui
	 * @date 2022/8/19 15:49
	 * @param busKey	业务表Id
	 * @return java.util.Map<java.lang.String,java.util.List<byte[]>>
	 */
	Map<Integer, List<byte[]>> getSignData(String busKey);
}
