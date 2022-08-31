package com.gdctjt.report.dataset.originalrecordexport;

import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import com.gdctjt.feign.backstage.originalrecordexport.IOriginalRecordExportFeign;
import com.gdctjt.feign.backstage.originalrecordexport.OriginalRecordExportVO;
import com.gdctjt.report.core.entity.BaseDataSet;
import com.raqsoft.report.dataset.DataSet;
import com.raqsoft.report.dataset.IDataSetFactory;
import com.raqsoft.report.usermodel.Context;
import com.raqsoft.report.usermodel.DataSetConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * 封面
 * http://192.1.40.173:39030/reportJsp/showReport.jsp?rpx=凤凰山隧道事件检测统计台账.rpx
 * http://192.1.40.173:39060/report/reportJsp/showReport.jsp?rpx=凤凰山隧道事件检测统计台账.rpx（过网关）
 * @author linjianhui
 * @date 2022-06-17 16:14:44
 */
public class CoverDataSet extends BaseDataSet implements IDataSetFactory
{
    String[] arrTitle = {"工程名称","委托单位","检测内容","报告名称及编号","检测时间","记录页数","电子记录"};

    @Override
    public DataSet createDataSet(Context ctx, DataSetConfig dsc, boolean retrieve) {
        return createDataSetM(ctx, dsc, retrieve, false);
    }

    @Override
    public DataSet createDataSetM(Context context, DataSetConfig dsc, boolean retrieve, boolean monitor)
    {
        // 构造一个数据集
        DataSet contentDS = new DataSet("contentDS");
        setTitle(contentDS, arrTitle);
        List<List<Object>> listData = new ArrayList<>();
        List<Object> stringList = new ArrayList<>();

        //获取参数
        String id = getParamValue(context, "id");
        String saveAsName = getParamValue(context, "saveAsName");

        ApplicationContext applicationContext = WebApplicationContextUtils
                .getRequiredWebApplicationContext(context.getApplication());
        //获取Feign
        IOriginalRecordExportFeign originalRecordExportFeign = applicationContext.getBean(IOriginalRecordExportFeign.class);
        RestResult<OriginalRecordExportVO> restResult = originalRecordExportFeign.getByTaskRegisterId(id);
        OriginalRecordExportVO originalRecordExportVO = (OriginalRecordExportVO)restResult.getData();
        if (Util.blank.isNotBlank(originalRecordExportVO))
        {
            // 工程名称
            stringList.add(Util.blank.isNotBlank(originalRecordExportVO.getProjectName()) ? originalRecordExportVO.getProjectName()+"☑" : "");
            // 委托单位
            stringList.add(Util.blank.isNotBlank(originalRecordExportVO.getTrustDept()) ? originalRecordExportVO.getTrustDept() : "");
            // 检测内容
            stringList.add(Util.blank.isNotBlank(originalRecordExportVO.getDetectContent()) ? originalRecordExportVO.getDetectContent() : "");
            // 报告名称及编号
            stringList.add(Util.blank.isNotBlank(originalRecordExportVO.getReportName()) ? originalRecordExportVO.getReportName() : "");
            // 检测时间
            stringList.add(Util.blank.isNotBlank(originalRecordExportVO.getDetectName()) ? originalRecordExportVO.getDetectName() : "");
            // 记录页数
            stringList.add(Util.blank.isNotBlank(originalRecordExportVO.getPages()) ? originalRecordExportVO.getProjectName() : "");
            // 电子记录
            stringList.add(Util.blank.isNotBlank(originalRecordExportVO.getElectronicRecord()) ? originalRecordExportVO.getElectronicRecord().toString() : "");
            listData.add(stringList);
        }
        setListData(contentDS, listData);
        return contentDS;
    }

    @Override
    public int getIncreasedValueNum() {
        return 0;
    }

}
