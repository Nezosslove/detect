package com.gdctjt.report.dataset.businesstable.culvert.culverttechnicalstatusimg;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.convert.Convert;
import com.gdctjt.core.utils.Util;
import com.gdctjt.feign.upload.minio.IMinioFeign;
import com.gdctjt.report.common.CommonService;
import com.gdctjt.report.core.entity.BaseDataSet;
import com.gdctjt.report.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.BridgeTechnicalCondition;
import com.gdctjt.report.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.IBridgeTechnicalConditionService;
import com.gdctjt.report.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.bridgetechnicalconditionrow.BridgeTechnicalConditionRow;
import com.gdctjt.report.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.bridgetechnicalconditionrow.IBridgeTechnicalConditionRowService;
import com.gdctjt.report.testdetect.businesstable.culvert.culverttechnicalstatus.CulvertTechnicalStatus;
import com.gdctjt.report.testdetect.businesstable.culvert.culverttechnicalstatus.ICulvertTechnicalStatusService;
import com.gdctjt.report.testdetect.businesstable.culvert.culverttechnicalstatus.culverttechnicalstatusrow.CulvertTechnicalStatusRow;
import com.gdctjt.report.testdetect.businesstable.culvert.culverttechnicalstatus.culverttechnicalstatusrow.ICulvertTechnicalStatusRowService;
import com.gdctjt.report.testdetect.businesstable.culvert.culverttechnicalstatusimg.CulvertTechnicalStatusImg;
import com.gdctjt.report.testdetect.businesstable.culvert.culverttechnicalstatusimg.ICulvertTechnicalStatusImgService;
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
 * @author houxiaohui
 * @date 2022/6/24 15:49
 */
public class CulvertTechnicalStatusImgDataSet extends BaseDataSet implements IDataSetFactory
{
    String[] arrTitle = {"第几页","总页数","表编号","标题", "检测单位", "记录编号",
            "涵洞名称", "路线名称", "涵洞类型", "检测日期",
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
        DataSet ds = new DataSet("contentDS");
        setTitle(ds, arrTitle);
        List<List<Object>> dataList = new ArrayList<>();
        List<Object> rowData = new ArrayList<>();
        ApplicationContext applicationContext = WebApplicationContextUtils.getRequiredWebApplicationContext(ctx.getApplication());
        ICulvertTechnicalStatusService culvertTechnicalStatusService = applicationContext.getBean(ICulvertTechnicalStatusService.class);
        ICulvertTechnicalStatusRowService culvertTechnicalStatusRowService = applicationContext.getBean(ICulvertTechnicalStatusRowService.class);
        CommonService commonService = applicationContext.getBean(CommonService.class);

        String id = getParamValue(ctx, "id");
        String id1 = getParamValue(ctx, "id1");
        String id2 = getParamValue(ctx, "id2");
        String id3 = getParamValue(ctx, "id3");
        String id4 = getParamValue(ctx, "id4");
        Integer pageNo = Convert.toInt(getParamValue(ctx, "pageNo"));
        Integer totalPage = Convert.toInt(getParamValue(ctx, "totalPage"));
        CulvertTechnicalStatus culvertTechnicalStatus = culvertTechnicalStatusService.findTopById(id);

        Map<String, CulvertTechnicalStatusRow> culvertTechnicalStatusRowMap1 = culvertTechnicalStatusRowService.findByAttachmentId(id1);
        CulvertTechnicalStatusRow culvertTechnicalStatusRow1 = new CulvertTechnicalStatusRow();
        Map<String,CulvertTechnicalStatusRow> culvertTechnicalStatusRowMap2 = culvertTechnicalStatusRowService.findByAttachmentId(id2);
        CulvertTechnicalStatusRow culvertTechnicalStatusRow2 = new CulvertTechnicalStatusRow();
        Map<String,CulvertTechnicalStatusRow> culvertTechnicalStatusRowMap3 = culvertTechnicalStatusRowService.findByAttachmentId(id3);
        CulvertTechnicalStatusRow culvertTechnicalStatusRow3 = new CulvertTechnicalStatusRow();
        Map<String,CulvertTechnicalStatusRow> culvertTechnicalStatusRowMap4 = culvertTechnicalStatusRowService.findByAttachmentId(id4);
        CulvertTechnicalStatusRow culvertTechnicalStatusRow4 = new CulvertTechnicalStatusRow();
        IRecordUserService recordUserService = applicationContext.getBean(IRecordUserService.class);
        IReviewUserService reviewUserService = applicationContext.getBean(IReviewUserService.class);
        IDetectUserService detectUserService = applicationContext.getBean(IDetectUserService.class);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");

        // 页数
        rowData.add(Util.blank.isNotBlank(pageNo) ? String.valueOf(pageNo) : "");
        rowData.add(Util.blank.isNotBlank(totalPage) ? String.valueOf(totalPage) : "");
        // 表编号(报表写死)
        rowData.add("");
        rowData.add("涵洞技术状况试验检测记录表(附图)");
        rowData.add(Util.blank.isNotBlank(culvertTechnicalStatus.getDeptName()) ? culvertTechnicalStatus.getDeptName() : "");
        //记录编号为空
        String recordCode = "";
        rowData.add(Util.blank.isNotBlank(recordCode) ? recordCode : "");
        //rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionSchedule.getRecordCode()) ? bridgeTechnicalConditionSchedule.getRecordCode() : "");
        //"涵洞名称", "路线名称", "涵洞类型", "检测日期"
        rowData.add(Util.blank.isNotBlank(culvertTechnicalStatus.getCulvertName()) ? culvertTechnicalStatus.getCulvertName() : "");
        rowData.add(Util.blank.isNotBlank(culvertTechnicalStatus.getLineName()) ? culvertTechnicalStatus.getLineName() : "");
        rowData.add(Util.blank.isNotBlank(culvertTechnicalStatus.getCulvertType()) ? culvertTechnicalStatus.getCulvertType() : "");
        rowData.add(Util.blank.isNotBlank(culvertTechnicalStatus.getDetectDate()) ? simpleDateFormat.format(culvertTechnicalStatus.getDetectDate()) : "");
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
        if(Util.blank.isNotBlank(culvertTechnicalStatusRowMap1))
        {
            for (Map.Entry<String, CulvertTechnicalStatusRow> culvertTechnicalStatusRow : culvertTechnicalStatusRowMap1.entrySet()){
                if(culvertTechnicalStatusRow.getKey().equals("photo"))
                {
                    culvertTechnicalStatusRow1 = culvertTechnicalStatusRow.getValue();
                    rowData.add(Util.blank.isNotBlank(culvertTechnicalStatusRow.getValue().getPhotoCode()) ? culvertTechnicalStatusRow.getValue().getPhotoCode() : "");
                }
                else if(culvertTechnicalStatusRow.getKey().equals("picture"))
                {
                    culvertTechnicalStatusRow1 = culvertTechnicalStatusRow.getValue();
                    rowData.add(Util.blank.isNotBlank(culvertTechnicalStatusRow.getValue().getImgCode()) ? culvertTechnicalStatusRow.getValue().getImgCode() : "");
                }
                else
                {
                    culvertTechnicalStatusRow1 = new CulvertTechnicalStatusRow();
                    rowData.add("");
                }
            }
        }
        else
        {
            rowData.add("");
        }
        if(Util.blank.isNotBlank(culvertTechnicalStatusRowMap2))
        {
            for (Map.Entry<String, CulvertTechnicalStatusRow> culvertTechnicalStatusRow : culvertTechnicalStatusRowMap2.entrySet()){
                if(culvertTechnicalStatusRow.getKey().equals("photo"))
                {
                    culvertTechnicalStatusRow2 = culvertTechnicalStatusRow.getValue();
                    rowData.add(Util.blank.isNotBlank(culvertTechnicalStatusRow.getValue().getPhotoCode()) ? culvertTechnicalStatusRow.getValue().getPhotoCode() : "");
                }
                else if(culvertTechnicalStatusRow.getKey().equals("picture"))
                {
                    culvertTechnicalStatusRow2 = culvertTechnicalStatusRow.getValue();
                    rowData.add(Util.blank.isNotBlank(culvertTechnicalStatusRow.getValue().getImgCode()) ? culvertTechnicalStatusRow.getValue().getImgCode() : "");
                }
                else
                {
                    culvertTechnicalStatusRow2 = new CulvertTechnicalStatusRow();
                    rowData.add("");
                }
            }
        }
        else
        {
            rowData.add("");
        }
        if(Util.blank.isNotBlank(culvertTechnicalStatusRowMap3))
        {
            for (Map.Entry<String, CulvertTechnicalStatusRow> culvertTechnicalStatusRow : culvertTechnicalStatusRowMap3.entrySet()){
                if(culvertTechnicalStatusRow.getKey().equals("photo"))
                {
                    culvertTechnicalStatusRow3 = culvertTechnicalStatusRow.getValue();
                    rowData.add(Util.blank.isNotBlank(culvertTechnicalStatusRow.getValue().getPhotoCode()) ? culvertTechnicalStatusRow.getValue().getPhotoCode() : "");
                }
                else if(culvertTechnicalStatusRow.getKey().equals("picture"))
                {
                    culvertTechnicalStatusRow3 = culvertTechnicalStatusRow.getValue();
                    rowData.add(Util.blank.isNotBlank(culvertTechnicalStatusRow.getValue().getImgCode()) ? culvertTechnicalStatusRow.getValue().getImgCode() : "");
                }
                else
                {
                    culvertTechnicalStatusRow3 = new CulvertTechnicalStatusRow();
                    rowData.add("");
                }
            }
        }
        else
        {
            rowData.add("");
        }
        if(Util.blank.isNotBlank(culvertTechnicalStatusRowMap4))
        {
            for (Map.Entry<String, CulvertTechnicalStatusRow> culvertTechnicalStatusRow : culvertTechnicalStatusRowMap4.entrySet()){
                if(culvertTechnicalStatusRow.getKey().equals("photo"))
                {
                    culvertTechnicalStatusRow4 = culvertTechnicalStatusRow.getValue();
                    rowData.add(Util.blank.isNotBlank(culvertTechnicalStatusRow.getValue().getPhotoCode()) ? culvertTechnicalStatusRow.getValue().getPhotoCode() : "");
                }
                else if(culvertTechnicalStatusRow.getKey().equals("picture"))
                {
                    culvertTechnicalStatusRow4 = culvertTechnicalStatusRow.getValue();
                    rowData.add(Util.blank.isNotBlank(culvertTechnicalStatusRow.getValue().getImgCode()) ? culvertTechnicalStatusRow.getValue().getImgCode() : "");
                }
                else
                {
                    culvertTechnicalStatusRow4 = new CulvertTechnicalStatusRow();
                    rowData.add("");
                }
            }
        }
        else
        {
            rowData.add("");
        }


        //"构件名称1", "构件名称2", "构件名称3", "构件名称4",
        rowData.add(Util.blank.isNotBlank(culvertTechnicalStatusRow1.getComponentName()) ? culvertTechnicalStatusRow1.getComponentName() : "");
        rowData.add(Util.blank.isNotBlank(culvertTechnicalStatusRow2.getComponentName()) ? culvertTechnicalStatusRow2.getComponentName() : "");
        rowData.add(Util.blank.isNotBlank(culvertTechnicalStatusRow3.getComponentName()) ? culvertTechnicalStatusRow3.getComponentName() : "");
        rowData.add(Util.blank.isNotBlank(culvertTechnicalStatusRow4.getComponentName()) ? culvertTechnicalStatusRow4.getComponentName() : "");
        //"构件编号1", "构件编号2", "构件编号3", "构件编号4",
        rowData.add(Util.blank.isNotBlank(culvertTechnicalStatusRow1.getComponentCode()) ? culvertTechnicalStatusRow1.getComponentCode() : "");
        rowData.add(Util.blank.isNotBlank(culvertTechnicalStatusRow2.getComponentCode()) ? culvertTechnicalStatusRow2.getComponentCode() : "");
        rowData.add(Util.blank.isNotBlank(culvertTechnicalStatusRow3.getComponentCode()) ? culvertTechnicalStatusRow3.getComponentCode() : "");
        rowData.add(Util.blank.isNotBlank(culvertTechnicalStatusRow4.getComponentCode()) ? culvertTechnicalStatusRow4.getComponentCode() : "");
        //"病害类型1", "病害类型2", "病害类型3", "病害类型4",
        rowData.add(Util.blank.isNotBlank(culvertTechnicalStatusRow1.getDiseaseType()) ? culvertTechnicalStatusRow1.getDiseaseType() : "");
        rowData.add(Util.blank.isNotBlank(culvertTechnicalStatusRow2.getDiseaseType()) ? culvertTechnicalStatusRow2.getDiseaseType() : "");
        rowData.add(Util.blank.isNotBlank(culvertTechnicalStatusRow3.getDiseaseType()) ? culvertTechnicalStatusRow3.getDiseaseType() : "");
        rowData.add(Util.blank.isNotBlank(culvertTechnicalStatusRow4.getDiseaseType()) ? culvertTechnicalStatusRow4.getDiseaseType() : "");
        //"病害记录页码1", "病害记录页码2", "病害记录页码3", "病害记录页码4",
        rowData.add(Util.blank.isNotBlank(culvertTechnicalStatusRow1.getPageNo()) ? culvertTechnicalStatusRow1.getPageNo() : "");
        rowData.add(Util.blank.isNotBlank(culvertTechnicalStatusRow2.getPageNo()) ? culvertTechnicalStatusRow2.getPageNo() : "");
        rowData.add(Util.blank.isNotBlank(culvertTechnicalStatusRow3.getPageNo()) ? culvertTechnicalStatusRow3.getPageNo() : "");
        rowData.add(Util.blank.isNotBlank(culvertTechnicalStatusRow4.getPageNo()) ? culvertTechnicalStatusRow4.getPageNo() : "");

        //"检测人1","检测人2","检测人3", "记录", "复核", "日期"
        // 检测人
        Map<Integer, List<byte[]>> dataMap = detectUserService.getSignData(culvertTechnicalStatus.getId());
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
        if(CollectionUtil.isNotEmpty(recordUserService.getSignData(culvertTechnicalStatus.getId())))
        {
            List<byte[]> recordImages = new ArrayList<>(recordUserService.getSignData(culvertTechnicalStatus.getId()));
            rowData.add(recordImages);
        }
        else
        {
            rowData.add("");
        }
        // 复核人
        if(CollectionUtil.isNotEmpty(reviewUserService.getSignData(culvertTechnicalStatus.getId())))
        {
            List<byte[]> reviewImages = new ArrayList<>(reviewUserService.getSignData(culvertTechnicalStatus.getId()));
            rowData.add(reviewImages);
        }
        else
        {
            rowData.add("");
        }
        // 检测日期
        rowData.add(Util.blank.isNotBlank(culvertTechnicalStatus.getRecordDate()) ? simpleDateFormat.format(culvertTechnicalStatus.getRecordDate()) : "");

        dataList.add(rowData);
        setListData(ds, dataList);
        return ds;
    }

    @Override
    public int getIncreasedValueNum() {
        return 0;
    }
}
