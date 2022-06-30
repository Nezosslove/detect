package com.gdctjt.backstage.testdetect.document;

import cn.hutool.core.util.StrUtil;
import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartclassify.RecordChartClassify;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartclassify.RecordChartClassifyRepository;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig.IRecordChartConfigService;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig.RecordChartConfig;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig.tablecode.TableCode;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig.tablecode.TableCodeRepository;
import com.gdctjt.backstage.testdetect.recordreview.IRecordReviewService;
import com.gdctjt.backstage.testdetect.recordreview.RecordReview;
import com.gdctjt.backstage.testdetect.recordreview.RecordReviewRepository;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.ZtreeEntity;
import com.gdctjt.core.utils.Util;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 试验检测接口
 * @author zhangke
 * @date 2022/4/1 14:09
 */
@Service
@RequiredArgsConstructor
public class DocumentService extends BackService<Document> implements IDocumentService
{

	private final DocumentRepository documentRepository;

	@Override
	public Page<Document> listJson(String search, String modular, String fileName, Pageable pageable)
	{
		StringBuilder condition = new StringBuilder();
		//查询条件：模块
		if (Util.blank.isNotBlank(modular))
		{
			condition.append("modular = '").append(modular.trim()).append("' and ");
		}
		//查询条件：文件名称
		if (Util.blank.isNotBlank(fileName))
		{
			condition.append("fileName like '%").append(fileName.trim()).append("%' and ");
		}

		return fuzzySearch(search, pageable, condition.toString(), null, null);
	}

	@Override
	public List<Document> findByModular(String modular)
	{
		return this.documentRepository.findByModularAndDelFlag(modular,Constant.entity.YES);
	}

}
