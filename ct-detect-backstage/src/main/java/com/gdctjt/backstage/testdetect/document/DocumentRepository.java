package com.gdctjt.backstage.testdetect.document;

import com.gdctjt.backstage.testdetect.recordreview.RecordReview;
import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 文件管理
 * @author qianxinghui
 * @date 2022/4/1 14:26
 */
@Repository
public interface DocumentRepository extends IBaseRepository<Document, String>
{

	/**
	 * 根据任务Id获取数据
	 * @author qianxinghui
	 * @date 2022/6/29 09:29
	 * @param modular	模块
	 */
	List<Document> findByModularAndDelFlag(String modular,String delFlag);
}
