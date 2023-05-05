package com.gdctjt.report.dataset.originalrecordexport;

import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import com.gdctjt.feign.backstage.originalrecordexport.IOriginalRecordExportFeign;
import com.gdctjt.feign.backstage.originalrecordexport.ReviseRecordVO;
import com.gdctjt.report.common.CommonService;
import com.gdctjt.report.core.entity.BaseDataSet;
import com.raqsoft.report.dataset.DataSet;
import com.raqsoft.report.dataset.IDataSetFactory;
import com.raqsoft.report.usermodel.Context;
import com.raqsoft.report.usermodel.DataSetConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * 修改痕迹
 * @author linjianhui
 * @date 2022-06-28 09:29:10
 */
public class ReviseRecordDataSet extends BaseDataSet implements IDataSetFactory
{

    String[] arrTitle = {"序号","第几页","修改时间","字段名称","单元格位置","修改前内容","修改后内容","修改人","签名"};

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

        //获取参数
        String id = getParamValue(context, "id");
        String saveAsName = getParamValue(context, "saveAsName");

        ApplicationContext applicationContext = WebApplicationContextUtils
                .getRequiredWebApplicationContext(context.getApplication());
        //获取Feign
        IOriginalRecordExportFeign originalRecordExportFeign = applicationContext.getBean(IOriginalRecordExportFeign.class);
        RestResult<List<ReviseRecordVO>> restResult = originalRecordExportFeign.getReviseRecord(id);
        List<ReviseRecordVO> reviseRecordVOList = restResult.getData();
        CommonService commonService = applicationContext.getBean(CommonService.class);

        if (Util.blank.isNotBlank(reviseRecordVOList))
        {
            DateTimeFormatter df = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            for(ReviseRecordVO reviseRecordVO : reviseRecordVOList)
            {
                List<Object> stringList = new ArrayList<>();
                // 序号
                stringList.add(Util.blank.isNotBlank(reviseRecordVO.getSort()) ? reviseRecordVO.getSort() : "");
                // 记录编号
                stringList.add(Util.blank.isNotBlank(reviseRecordVO.getPageNo()) ? reviseRecordVO.getPageNo() : "");
                // 修改时间
                stringList.add(Util.blank.isNotBlank(reviseRecordVO.getReviseDate()) ? df.format(reviseRecordVO.getReviseDate()) : "");
                // 字段名称
                stringList.add(Util.blank.isNotBlank(reviseRecordVO.getFieldChineseName()) ? reviseRecordVO.getFieldChineseName() : "");
                // 单元格位置
                stringList.add(Util.blank.isNotBlank(reviseRecordVO.getFieldValue()) ? reviseRecordVO.getFieldValue() : "");
                // 修改前内容
                stringList.add(Util.blank.isNotBlank(reviseRecordVO.getReviseBefore()) ? reviseRecordVO.getReviseBefore() : "");
                // 修改后内容
                stringList.add(Util.blank.isNotBlank(reviseRecordVO.getReviseAfter()) ? reviseRecordVO.getReviseAfter().toString() : "");
                // 修改人
                stringList.add(Util.blank.isNotBlank(reviseRecordVO.getReviseUserName()) ? reviseRecordVO.getReviseUserName().toString() : "");
                // 签名
                stringList.add(Util.blank.isNotBlank(reviseRecordVO.getSignSessionId()) ? commonService.getImages(reviseRecordVO.getSignSessionId()) : "");
                listData.add(stringList);
            }
        }
        setListData(contentDS, listData);
        return contentDS;
    }

    @Override
    public int getIncreasedValueNum() {
        return 0;
    }

}
