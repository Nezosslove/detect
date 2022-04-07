package com.gdctjt.backstage.testdetect.tablecategory;

import com.gdctjt.backstage.core.service.IBackService;
import com.gdctjt.core.model.ZtreeEntity;

import java.util.List;

/**
 * 表类型接口
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
public interface ITableCategoryService extends IBackService<TableCategory>
{
	/**
	 * 获取树结构
	 * @author zhangke
	 * @param  userId 用户id
	 * @date 2022/4/1 16:12
	 * @return List<ZtreeEntity>
	 */
	List<ZtreeEntity> getTree(String userId);
}
