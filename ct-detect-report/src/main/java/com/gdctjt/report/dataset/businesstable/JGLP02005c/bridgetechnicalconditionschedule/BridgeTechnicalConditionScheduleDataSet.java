package com.gdctjt.report.dataset.businesstable.JGLP02005c.bridgetechnicalconditionschedule;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.convert.Convert;
import com.gdctjt.core.utils.Util;
import com.gdctjt.feign.upload.minio.IMinioFeign;
import com.gdctjt.report.common.CommonService;
import com.gdctjt.report.core.entity.BaseDataSet;
import com.gdctjt.report.testdetect.businesstable.JGLP02005c.bridgetechnicalconditionschedule.BridgeTechnicalConditionSchedule;
import com.gdctjt.report.testdetect.businesstable.JGLP02005c.bridgetechnicalconditionschedule.IBridgeTechnicalConditionScheduleService;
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

    IMinioFeign minioFeign = null;
    String[] arrTitle = {"第几页","总页数","表编号","标题", "检测单位", "记录编号",
            "桥梁名称", "路线名称", "照片", "部件名称", "检测环境", "构件名称", "检测日期",
            "示意图1", "示意图2", "示意图3", "示意图4",
            "构件编号1", "构件编号2", "构件编号3", "构件编号4",
            "病害类型1", "病害类型2", "病害类型3", "病害类型4",
            "图片编号1", "图片编号2", "图片编号3", "图片编号4",
            "病害记录页码1", "病害记录页码2", "病害记录页码3", "病害记录页码4",
            "检测人1","检测人2","检测人3", "记录", "复核", "日期",};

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
        IBridgeTechnicalConditionScheduleService bridgeTechnicalConditionScheduleService = applicationContext.getBean(IBridgeTechnicalConditionScheduleService.class);
        CommonService commonService = applicationContext.getBean(CommonService.class);
        String id = getParamValue(ctx, "id");
        Integer employeeNumber = Convert.toInt(getParamValue(ctx, "employeeNumber"));
        BridgeTechnicalConditionSchedule bridgeTechnicalConditionSchedule = bridgeTechnicalConditionScheduleService.findTopById(id);
        IRecordReviewService recordReviewService = applicationContext.getBean(IRecordReviewService.class);
        RecordReview recordReview = recordReviewService.getOne(bridgeTechnicalConditionSchedule.getRecordReviewId());
        IRecordUserService recordUserService = applicationContext.getBean(IRecordUserService.class);
        IReviewUserService reviewUserService = applicationContext.getBean(IReviewUserService.class);
        IDetectUserService detectUserService = applicationContext.getBean(IDetectUserService.class);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        // 页数
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionSchedule.getPageNo()) ? String.valueOf(bridgeTechnicalConditionSchedule.getPageNo()) : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionSchedule.getTotalPage()) ? String.valueOf(bridgeTechnicalConditionSchedule.getTotalPage()) : "");
        // 表编号
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionSchedule.getTableCodes()) ? bridgeTechnicalConditionSchedule.getTableCodes() : "");
        rowData.add("桥梁技术状况试验检测记录表(附图)");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionSchedule.getDeptName()) ? bridgeTechnicalConditionSchedule.getDeptName() : "");

        String recordCode = "";
        if(CollectionUtil.isNotEmpty(recordUserService.getSignData(bridgeTechnicalConditionSchedule.getId())) && Util.blank.isNotBlank(bridgeTechnicalConditionSchedule.getRecordDate()))
        {
            SimpleDateFormat sf = new SimpleDateFormat("yyyyMMdd");
            Format formatCount = new DecimalFormat("000");
            recordCode = recordReview.getRecordCode() +"-"+ sf.format(bridgeTechnicalConditionSchedule.getRecordDate())+"-"+employeeNumber+formatCount.format(bridgeTechnicalConditionSchedule.getPageNo());
        }
        rowData.add(Util.blank.isNotBlank(recordCode) ? recordCode : "");
        //rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionSchedule.getRecordCode()) ? bridgeTechnicalConditionSchedule.getRecordCode() : "");

        rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionSchedule.getBridgeName()) ? bridgeTechnicalConditionSchedule.getBridgeName() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionSchedule.getRouteName()) ? bridgeTechnicalConditionSchedule.getRouteName() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionSchedule.getPhotographNo()) ? bridgeTechnicalConditionSchedule.getPhotographNo() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionSchedule.getPartName()) ? bridgeTechnicalConditionSchedule.getPartName() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionSchedule.getDetectEnvironment()) ? bridgeTechnicalConditionSchedule.getDetectEnvironment() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionSchedule.getComponentName()) ? bridgeTechnicalConditionSchedule.getComponentName() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionSchedule.getDetectDate()) ? bridgeTechnicalConditionSchedule.getDetectDate() : "");

        List<byte[]> images1 = new ArrayList<>();
        images1.addAll(commonService.getImages(bridgeTechnicalConditionSchedule.getAttachmentId1()));
        rowData.add(images1);
        List<byte[]> images2 =  new ArrayList<>();
        images2.addAll(commonService.getImages(bridgeTechnicalConditionSchedule.getAttachmentId2()));
        rowData.add(images2);
        List<byte[]> images3 = new ArrayList<>();
        images3.addAll(commonService.getImages(bridgeTechnicalConditionSchedule.getAttachmentId3()));
        rowData.add(images3);
        List<byte[]> images4 = new ArrayList<>();
        images4.addAll(commonService.getImages(bridgeTechnicalConditionSchedule.getAttachmentId4()));
        rowData.add(images4);

        rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionSchedule.getComponentNo1()) ? bridgeTechnicalConditionSchedule.getComponentNo1() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionSchedule.getComponentNo2()) ? bridgeTechnicalConditionSchedule.getComponentNo2() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionSchedule.getComponentNo3()) ? bridgeTechnicalConditionSchedule.getComponentNo3() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionSchedule.getComponentNo4()) ? bridgeTechnicalConditionSchedule.getComponentNo4() : "");

        rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionSchedule.getDiseaseType1()) ? bridgeTechnicalConditionSchedule.getDiseaseType1() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionSchedule.getDiseaseType2()) ? bridgeTechnicalConditionSchedule.getDiseaseType2() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionSchedule.getDiseaseType3()) ? bridgeTechnicalConditionSchedule.getDiseaseType3() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionSchedule.getDiseaseType4()) ? bridgeTechnicalConditionSchedule.getDiseaseType4() : "");

        rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionSchedule.getPictureNumber1()) ? bridgeTechnicalConditionSchedule.getPictureNumber1() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionSchedule.getPictureNumber2()) ? bridgeTechnicalConditionSchedule.getPictureNumber2() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionSchedule.getPictureNumber3()) ? bridgeTechnicalConditionSchedule.getPictureNumber3() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionSchedule.getPictureNumber4()) ? bridgeTechnicalConditionSchedule.getPictureNumber4() : "");

        rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionSchedule.getDiseasePage1()) ? bridgeTechnicalConditionSchedule.getDiseasePage1() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionSchedule.getDiseasePage2()) ? bridgeTechnicalConditionSchedule.getDiseasePage2() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionSchedule.getDiseasePage3()) ? bridgeTechnicalConditionSchedule.getDiseasePage3() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionSchedule.getDiseasePage4()) ? bridgeTechnicalConditionSchedule.getDiseasePage4() : "");

        // 检测人
        Map<Integer, List<byte[]>> dataMap = detectUserService.getSignData(bridgeTechnicalConditionSchedule.getId());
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
        if(CollectionUtil.isNotEmpty(recordUserService.getSignData(bridgeTechnicalConditionSchedule.getId())))
        {
            List<byte[]> recordImages = new ArrayList<>(recordUserService.getSignData(bridgeTechnicalConditionSchedule.getId()));
            rowData.add(recordImages);
        }
        else
        {
            rowData.add("");
        }
        // 复核人
        if(CollectionUtil.isNotEmpty(reviewUserService.getSignData(bridgeTechnicalConditionSchedule.getId())))
        {
            List<byte[]> reviewImages = new ArrayList<>(reviewUserService.getSignData(bridgeTechnicalConditionSchedule.getId()));
            rowData.add(reviewImages);
        }
        else
        {
            rowData.add("");
        }
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionSchedule.getRecordDate()) ? simpleDateFormat.format(bridgeTechnicalConditionSchedule.getRecordDate()) : "");

        dataList.add(rowData);
        setListData(ds, dataList);
        return ds;
    }
}
