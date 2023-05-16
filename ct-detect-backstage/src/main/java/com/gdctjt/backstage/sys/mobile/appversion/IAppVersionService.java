package com.gdctjt.backstage.sys.mobile.appversion;

import com.gdctjt.core.service.IService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Date;

/**
 * Android 版本控制 接口
 * 
 * @author xiaoqiang
 * @date 2020年6月8日
 */
public interface IAppVersionService extends IService<AppVersion>
{

	/**
	 * 获取列表
	 * 
	 * @author xiaoqiang
	 * @date 2020年6月18日
	 * @return Page<AndroidVersionManage>
	 */
	Page<AppVersion> listJson(String search, String platform, String versionNum, Date startCreateDate,
			Date endCreateDate, String createBy, Pageable pageable);
	
	/**
	 * @MethodName: findLatest
	 * @Description: TODO
	 * @author durenniu
	 * @return AppVersion
	 * @date 2023-05-15 11:50:25
	 */
	AppVersion findLatest(String platform);
}
