package com.gdctjt.backstage.testdetect.inspectionreport.inspectionreportdetail;

import cn.hutool.core.util.StrUtil;
import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.testdetect.document.DocumentRepository;
import com.gdctjt.backstage.testdetect.inspectionreport.IInspectionReportService;
import com.gdctjt.backstage.testdetect.inspectionreport.InspectionReport;
import com.gdctjt.core.utils.Util;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 文件管理接口
 * @author zhangke
 * @date 2022/4/1 14:09
 */
@Service
@RequiredArgsConstructor
public class InspectionReportDetailService extends BackService<InspectionReportDetail> implements IInspectionReportDetailService
{

}
