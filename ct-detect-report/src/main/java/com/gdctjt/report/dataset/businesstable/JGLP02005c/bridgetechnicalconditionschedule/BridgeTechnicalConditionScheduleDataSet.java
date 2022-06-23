package com.gdctjt.report.dataset.businesstable.JGLP02005c.bridgetechnicalconditionschedule;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.gdctjt.core.enums.RestCode;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.feign.upload.minio.IMinioFeign;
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
 * 辅助信息录入-第一个信封形式与响应性评审汇总表-中间数据
 * @author leiyunhong
 * @date 2021-05-25 16:33:36
 */
public class BridgeTechnicalConditionScheduleDataSet extends BaseDataSet implements IDataSetFactory
{

    IMinioFeign minioFeign = null;
    String[] arrTitle = {"标题", "检测单位", "记录编号",
            "桥梁名称", "路线名称", "照片/图编号", "部件名称", "检测环境", "构件名称", "检测日期",
            "示意图1", "示意图1", "示意图1", "示意图1",
            "构件编号1", "构件编号1", "构件编号1", "构件编号1",
            "病害类型1", "病害类型1", "病害类型1", "病害类型1",
            "图片编号1", "图片编号1", "图片编号1", "图片编号1",
            "病害记录页码1", "病害记录页码1", "病害记录页码1", "病害记录页码1"};

    @Override
    public DataSet createDataSet(Context ctx, DataSetConfig dsc, boolean retrieve)
    {
        return createDataSetM(ctx, dsc, retrieve, false);
    }

    @Override
    public DataSet createDataSetM(Context ctx, DataSetConfig dsc, boolean retrieve, boolean monitor)
    {
        // 构造一个数据集
        DataSet titleSignDS = new DataSet("titleSignDS");
        setTitle(titleSignDS, arrTitle);
        List<List<Object>> dataList = new ArrayList<>();
        List<Object> rowData = new ArrayList<>();
        ApplicationContext applicationContext = WebApplicationContextUtils.getRequiredWebApplicationContext(ctx.getApplication());
        minioFeign = applicationContext.getBean(IMinioFeign.class);
        String id = getParamValue(ctx, "dataId");


        rowData.add("");
        rowData.add("");
        rowData.add("");

        dataList.add(rowData);
        setListData(titleSignDS, dataList);
        return titleSignDS;
    }


    private List<byte[]> getImages(String sessionId)
    {

        List<byte[]> list = new ArrayList<>();
        if(StrUtil.isBlank(sessionId))
        {
            return list;
        }
        // 下载图片
        RestResult<List<byte[]>> restResult = minioFeign.downloadBySessionId(sessionId);
        if (RestCode.OK.getCode() == restResult.getCode() && CollectionUtil.isNotEmpty(restResult.getData()))
        {
            return restResult.getData();
        }
        return list;
    }
}
