package com.gdctjt.report.dataset.businesstable.JGLP02005c.bridgetechnicalconditionschedule;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.convert.Convert;
import com.gdctjt.core.utils.Util;
import com.gdctjt.feign.upload.minio.IMinioFeign;
import com.gdctjt.report.common.CommonService;
import com.gdctjt.report.core.entity.BaseDataSet;
import com.gdctjt.report.testdetect.businesstable.JGLP02005c.bridgetechnicalconditionschedule.BridgeTechnicalConditionSchedule;
import com.gdctjt.report.testdetect.businesstable.JGLP02005c.bridgetechnicalconditionschedule.IBridgeTechnicalConditionScheduleService;
import com.gdctjt.report.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.BridgeTechnicalCondition;
import com.gdctjt.report.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.IBridgeTechnicalConditionService;
import com.gdctjt.report.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.bridgetechnicalconditionrow.BridgeTechnicalConditionRow;
import com.gdctjt.report.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.bridgetechnicalconditionrow.IBridgeTechnicalConditionRowService;
import com.gdctjt.report.testdetect.businesstable.detectuser.IDetectUserService;
import com.gdctjt.report.testdetect.businesstable.recordreview.IRecordReviewService;
import com.gdctjt.report.testdetect.businesstable.recordreview.RecordReview;
import com.gdctjt.report.testdetect.businesstable.recorduser.IRecordUserService;
import com.gdctjt.report.testdetect.businesstable.reviewUser.IReviewUserService;
import com.raqsoft.report.dataset.DataSet;
import com.raqsoft.report.dataset.IDataSetFactory;
import com.raqsoft.report.usermodel.Context;
import com.raqsoft.report.usermodel.DataSetConfig;
import lombok.SneakyThrows;
import org.springframework.context.ApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

import java.text.DecimalFormat;
import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 桥梁技术状况试验检测记录表(附图)
 * @author qianxinghui
 * @date 2022-06-25 16:33:36
 */

public class BridgeTechnicalConditionScheduleDataSet extends BaseDataSet implements IDataSetFactory
{
    String[] arrTitle = {"第几页","总页数","表编号","标题", "检测单位", "记录编号",
            "桥梁名称", "路线名称", "检测日期", "检测环境",
            "示意图1", "示意图2", "示意图3", "示意图4",
            "图片编号1", "图片编号2", "图片编号3", "图片编号4",
            "构件名称1", "构件名称2", "构件名称3", "构件名称4",
            "构件编号1", "构件编号2", "构件编号3", "构件编号4",
            "病害类型1", "病害类型2", "病害类型3", "病害类型4",
            "病害记录页码1", "病害记录页码2", "病害记录页码3", "病害记录页码4",
            "检测人1","检测人2","检测人3", "记录", "复核", "日期"};

    @Override
    public DataSet createDataSet(Context ctx, DataSetConfig dsc, boolean retrieve)
    {
        return createDataSetM(ctx, dsc, retrieve, false);
    }

    @SneakyThrows
    @Override
    public DataSet createDataSetM(Context ctx, DataSetConfig dsc, boolean retrieve, boolean monitor)
    {

        // 构造一个数据集
        DataSet ds = new DataSet("ds");
        setTitle(ds, arrTitle);
        List<List<Object>> dataList = new ArrayList<>();
        List<Object> rowData = new ArrayList<>();
        ApplicationContext applicationContext = WebApplicationContextUtils.getRequiredWebApplicationContext(ctx.getApplication());
        IBridgeTechnicalConditionService bridgeTechnicalConditionService = applicationContext.getBean(IBridgeTechnicalConditionService.class);
        IBridgeTechnicalConditionRowService bridgeTechnicalConditionRowService = applicationContext.getBean(IBridgeTechnicalConditionRowService.class);
        CommonService commonService = applicationContext.getBean(CommonService.class);

        String id = getParamValue(ctx, "id");
        String id1 = getParamValue(ctx, "id1");
        String id2 = getParamValue(ctx, "id2");
        String id3 = getParamValue(ctx, "id3");
        String id4 = getParamValue(ctx, "id4");
        Integer pageNo = Convert.toInt(getParamValue(ctx, "pageNo"));
        Integer totalPage = Convert.toInt(getParamValue(ctx, "totalPage"));
        BridgeTechnicalCondition bridgeTechnicalCondition = bridgeTechnicalConditionService.findTopById(id);

        Map<String,BridgeTechnicalConditionRow> bridgeTechnicalConditionRowMap1 = bridgeTechnicalConditionRowService.findByAttachmentId(id1);
        BridgeTechnicalConditionRow bridgeTechnicalConditionRow1 = new BridgeTechnicalConditionRow();
        Map<String,BridgeTechnicalConditionRow> bridgeTechnicalConditionRowMap2 = bridgeTechnicalConditionRowService.findByAttachmentId(id2);
        BridgeTechnicalConditionRow bridgeTechnicalConditionRow2 = new BridgeTechnicalConditionRow();
        Map<String,BridgeTechnicalConditionRow> bridgeTechnicalConditionRowMap3 = bridgeTechnicalConditionRowService.findByAttachmentId(id3);
        BridgeTechnicalConditionRow bridgeTechnicalConditionRow3 = new BridgeTechnicalConditionRow();
        Map<String,BridgeTechnicalConditionRow> bridgeTechnicalConditionRowMap4 = bridgeTechnicalConditionRowService.findByAttachmentId(id4);
        BridgeTechnicalConditionRow bridgeTechnicalConditionRow4 = new BridgeTechnicalConditionRow();
        IRecordUserService recordUserService = applicationContext.getBean(IRecordUserService.class);
        IReviewUserService reviewUserService = applicationContext.getBean(IReviewUserService.class);
        IDetectUserService detectUserService = applicationContext.getBean(IDetectUserService.class);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");




        // 页数
        rowData.add(Util.blank.isNotBlank(pageNo) ? String.valueOf(pageNo) : "");
        rowData.add(Util.blank.isNotBlank(totalPage) ? String.valueOf(totalPage) : "");
        // 表编号(报表写死)
        rowData.add("");
        rowData.add("桥梁技术状况试验检测记录表(附图)");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getDeptName()) ? bridgeTechnicalCondition.getDeptName() : "");
        //记录编号为空
        String recordCode = "";
        rowData.add(Util.blank.isNotBlank(recordCode) ? recordCode : "");
        //rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionSchedule.getRecordCode()) ? bridgeTechnicalConditionSchedule.getRecordCode() : "");
        //"桥梁名称", "路线名称", "检测日期", "检测环境"
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getBridgeName()) ? bridgeTechnicalCondition.getBridgeName() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getRouteName()) ? bridgeTechnicalCondition.getRouteName() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getDetectDate()) ? simpleDateFormat.format(bridgeTechnicalCondition.getDetectDate()) : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getDetectEnvironment()) ? bridgeTechnicalCondition.getDetectEnvironment() : "");
        //"示意图1", "示意图2", "示意图3", "示意图4"
        List<byte[]> images1 = new ArrayList<>();
        images1.addAll(commonService.getImage(id1));
        rowData.add(images1);
        List<byte[]> images2 =  new ArrayList<>();
        images2.addAll(commonService.getImage(id2));
        rowData.add(images2);
        List<byte[]> images3 = new ArrayList<>();
        images3.addAll(commonService.getImage(id3));
        rowData.add(images3);
        List<byte[]> images4 = new ArrayList<>();
        images4.addAll(commonService.getImage(id4));
        rowData.add(images4);





        //"图片编号1", "图片编号2", "图片编号3", "图片编号4"(删除不显示)
        if(Util.blank.isNotBlank(bridgeTechnicalConditionRowMap1))
        {
            for (Map.Entry<String, BridgeTechnicalConditionRow> bridgeTechnicalConditionRow : bridgeTechnicalConditionRowMap1.entrySet()){
                if(bridgeTechnicalConditionRow.getKey().equals("photo"))
                {
                    bridgeTechnicalConditionRow1 = bridgeTechnicalConditionRow.getValue();
                    rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionRow.getValue().getPhotoNo()) ? bridgeTechnicalConditionRow.getValue().getPhotoNo() : "");
                }
                else if(bridgeTechnicalConditionRow.getKey().equals("picture"))
                {
                    bridgeTechnicalConditionRow1 = bridgeTechnicalConditionRow.getValue();
                    rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionRow.getValue().getPictureNo()) ? bridgeTechnicalConditionRow.getValue().getPictureNo() : "");
                }
                else
                {
                    bridgeTechnicalConditionRow1 = new BridgeTechnicalConditionRow();
                    rowData.add("");
                }
            }
        }
        else
        {
            rowData.add("");
        }
        if(Util.blank.isNotBlank(bridgeTechnicalConditionRowMap2))
        {
            for (Map.Entry<String, BridgeTechnicalConditionRow> bridgeTechnicalConditionRow : bridgeTechnicalConditionRowMap2.entrySet()){
                if(bridgeTechnicalConditionRow.getKey().equals("photo"))
                {
                    bridgeTechnicalConditionRow2 = bridgeTechnicalConditionRow.getValue();
                    rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionRow.getValue().getPhotoNo()) ? bridgeTechnicalConditionRow.getValue().getPhotoNo() : "");
                }
                else if(bridgeTechnicalConditionRow.getKey().equals("picture"))
                {
                    bridgeTechnicalConditionRow2 = bridgeTechnicalConditionRow.getValue();
                    rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionRow.getValue().getPictureNo()) ? bridgeTechnicalConditionRow.getValue().getPictureNo() : "");
                }
                else
                {
                    bridgeTechnicalConditionRow2 = new BridgeTechnicalConditionRow();
                    rowData.add("");
                }
            }
        }
        else
        {
            rowData.add("");
        }
        if(Util.blank.isNotBlank(bridgeTechnicalConditionRowMap3))
        {
            for (Map.Entry<String, BridgeTechnicalConditionRow> bridgeTechnicalConditionRow : bridgeTechnicalConditionRowMap3.entrySet()){
                if(bridgeTechnicalConditionRow.getKey().equals("photo"))
                {
                    bridgeTechnicalConditionRow3 = bridgeTechnicalConditionRow.getValue();
                    rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionRow.getValue().getPhotoNo()) ? bridgeTechnicalConditionRow.getValue().getPhotoNo() : "");
                }
                else if(bridgeTechnicalConditionRow.getKey().equals("picture"))
                {
                    bridgeTechnicalConditionRow3 = bridgeTechnicalConditionRow.getValue();
                    rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionRow.getValue().getPictureNo()) ? bridgeTechnicalConditionRow.getValue().getPictureNo() : "");
                }
                else
                {
                    bridgeTechnicalConditionRow3 = new BridgeTechnicalConditionRow();
                    rowData.add("");
                }
            }
        }
        else
        {
            rowData.add("");
        }
        if(Util.blank.isNotBlank(bridgeTechnicalConditionRowMap4))
        {
            for (Map.Entry<String, BridgeTechnicalConditionRow> bridgeTechnicalConditionRow : bridgeTechnicalConditionRowMap4.entrySet()){
                if(bridgeTechnicalConditionRow.getKey().equals("photo"))
                {
                    bridgeTechnicalConditionRow4 = bridgeTechnicalConditionRow.getValue();
                    rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionRow.getValue().getPhotoNo()) ? bridgeTechnicalConditionRow.getValue().getPhotoNo() : "");
                }
                else if(bridgeTechnicalConditionRow.getKey().equals("picture"))
                {
                    bridgeTechnicalConditionRow4 = bridgeTechnicalConditionRow.getValue();
                    rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionRow.getValue().getPictureNo()) ? bridgeTechnicalConditionRow.getValue().getPictureNo() : "");
                }
                else
                {
                    bridgeTechnicalConditionRow4 = new BridgeTechnicalConditionRow();
                    rowData.add("");
                }
            }
        }
        else
        {
            rowData.add("");
        }




        //"构件名称1", "构件名称2", "构件名称3", "构件名称4",
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionRow1.getComponentName()) ? bridgeTechnicalConditionRow1.getComponentName() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionRow2.getComponentName()) ? bridgeTechnicalConditionRow2.getComponentName() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionRow3.getComponentName()) ? bridgeTechnicalConditionRow3.getComponentName() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionRow4.getComponentName()) ? bridgeTechnicalConditionRow4.getComponentName() : "");
        //"构件编号1", "构件编号2", "构件编号3", "构件编号4",
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionRow1.getComponentNo()) ? bridgeTechnicalConditionRow1.getComponentNo() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionRow2.getComponentNo()) ? bridgeTechnicalConditionRow2.getComponentNo() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionRow3.getComponentNo()) ? bridgeTechnicalConditionRow3.getComponentNo() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionRow4.getComponentNo()) ? bridgeTechnicalConditionRow4.getComponentNo() : "");
        //"病害类型1", "病害类型2", "病害类型3", "病害类型4",
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionRow1.getDiseaseType()) ? bridgeTechnicalConditionRow1.getDiseaseType() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionRow2.getDiseaseType()) ? bridgeTechnicalConditionRow2.getDiseaseType() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionRow3.getDiseaseType()) ? bridgeTechnicalConditionRow3.getDiseaseType() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionRow4.getDiseaseType()) ? bridgeTechnicalConditionRow4.getDiseaseType() : "");
        //"病害记录页码1", "病害记录页码2", "病害记录页码3", "病害记录页码4",
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionRow1.getPageNo()) ? bridgeTechnicalConditionRow1.getPageNo() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionRow2.getPageNo()) ? bridgeTechnicalConditionRow2.getPageNo() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionRow3.getPageNo()) ? bridgeTechnicalConditionRow3.getPageNo() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionRow4.getPageNo()) ? bridgeTechnicalConditionRow4.getPageNo() : "");

        //"检测人1","检测人2","检测人3", "记录", "复核", "日期"
        // 检测人
        Map<Integer, List<byte[]>> dataMap = detectUserService.getSignData(bridgeTechnicalCondition.getId());
        for(int i = 0; i < 3; ++i)
        {
            if(Util.blank.isNotBlank(dataMap.get(i)))
            {
                List<byte[]> detectImages = new ArrayList<>(dataMap.get(i));
                rowData.add(detectImages);
            }
            else
            {
                rowData.add("");
            }
        }

        // 记录人
        if(CollectionUtil.isNotEmpty(recordUserService.getSignData(bridgeTechnicalCondition.getId())))
        {
            List<byte[]> recordImages = new ArrayList<>(recordUserService.getSignData(bridgeTechnicalCondition.getId()));
            rowData.add(recordImages);
        }
        else
        {
            rowData.add("");
        }
        // 复核人
        if(CollectionUtil.isNotEmpty(reviewUserService.getSignData(bridgeTechnicalCondition.getId())))
        {
            List<byte[]> reviewImages = new ArrayList<>(reviewUserService.getSignData(bridgeTechnicalCondition.getId()));
            rowData.add(reviewImages);
        }
        else
        {
            rowData.add("");
        }
        // 检测日期
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getRecordDate()) ? simpleDateFormat.format(bridgeTechnicalCondition.getRecordDate()) : "");

        dataList.add(rowData);
        setListData(ds, dataList);
        return ds;
    }
}
