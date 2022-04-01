package com.gdctjt.backstage.reviseconfig.tablemetadata;



import com.gdctjt.backstage.core.service.IBackService;

import java.util.List;

/**
 * .
 * @author liyuci
 * @date 2022-03-17 14:46:17
 */
public interface ITableMetadataService extends IBackService<TableMetadata>
{
	/**
	 * 获取所有的类型信息.
	 * @author liyuci
	 * @date 2022-03-24 14:20:57
	 * @param appName
	 * @return
	 */
	public List<String> listType(String appName);
}
