package com.gdctjt.backstage.testdetect.document;

import com.gdctjt.backstage.core.service.IBackService;
import com.gdctjt.backstage.testdetect.recordreview.RecordReview;
import com.gdctjt.core.model.ZtreeEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * 试验检测接口
 * @author qianxinghui
 * @date 2022/4/1 14:09
 */
public interface IDocumentService extends IBackService<Document>
{

	/**
	 * 列表
	 * @author zhangke
	 * @date 2022/4/1 14:35
	 * @param search 模糊查询
	 * @param modular 模块
	 * @param fileName 文件名称
	 * @param pageable 分页
	 * @return Page<TaskRegister>
	 */
	Page<Document> listJson(String search, String modular, String fileName,Pageable pageable);

	/**
	 * 列表
	 * @author zhangke
	 * @date 2022/4/1 14:35
	 * @param modular 模块
	 * @return Page<TaskRegister>
	 */
	List<Document> findByModular(String modular);


}
