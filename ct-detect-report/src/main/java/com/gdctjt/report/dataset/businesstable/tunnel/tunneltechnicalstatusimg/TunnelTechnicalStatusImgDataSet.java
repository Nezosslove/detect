package com.gdctjt.report.dataset.businesstable.tunnel.tunneltechnicalstatusimg;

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
import com.gdctjt.report.testdetect.businesstable.detectuser.IDetectUserService;
import com.gdctjt.report.testdetect.businesstable.recordreview.IRecordReviewService;
import com.gdctjt.report.testdetect.businesstable.recordreview.RecordReview;
import com.gdctjt.report.testdetect.businesstable.recorduser.IRecordUserService;
import com.gdctjt.report.testdetect.businesstable.reviewUser.IReviewUserService;
import com.gdctjt.report.testdetect.businesstable.tunnel.tunneltechnicalstatus.ITunnelTechnicalStatusService;
import com.gdctjt.report.testdetect.businesstable.tunnel.tunneltechnicalstatus.TunnelTechnicalStatus;
import com.gdctjt.report.testdetect.businesstable.tunnel.tunneltechnicalstatus.tunneltechnicalstatusrow.ITunnelTechnicalStatusRowService;
import com.gdctjt.report.testdetect.businesstable.tunnel.tunneltechnicalstatus.tunneltechnicalstatusrow.TunnelTechnicalStatusRow;
import com.gdctjt.report.testdetect.businesstable.tunnel.tunneltechnicalstatusimg.ITunnelTechnicalStatusImgService;
import com.gdctjt.report.testdetect.businesstable.tunnel.tunneltechnicalstatusimg.TunnelTechnicalStatusImg;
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
 * @date 2022/6/24 14:45
 */
public class TunnelTechnicalStatusImgDataSet extends BaseDataSet implements IDataSetFactory
{
    String[] arrTitle = {"第几页","总页数","表编号","标题", "检测单位", "记录编号",
            "隧道名称", "路线名称", "检测日期", "检测环境",
            "示意图1", "示意图2", "示意图3", "示意图4",
            "图片编号1", "图片编号2", "图片编号3", "图片编号4",
            "部件名称1", "部件名称2", "部件名称3", "部件名称4",
            "里程桩号1", "里程桩号2", "里程桩号3", "里程桩号4",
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
        ITunnelTechnicalStatusService tunnelTechnicalStatusService = applicationContext.getBean(ITunnelTechnicalStatusService.class);
        ITunnelTechnicalStatusRowService tunnelTechnicalStatusRowService = applicationContext.getBean(ITunnelTechnicalStatusRowService.class);
        CommonService commonService = applicationContext.getBean(CommonService.class);

        String id = getParamValue(ctx, "id");
        String id1 = getParamValue(ctx, "id1");
        String id2 = getParamValue(ctx, "id2");
        String id3 = getParamValue(ctx, "id3");
        String id4 = getParamValue(ctx, "id4");
        Integer pageNo = Convert.toInt(getParamValue(ctx, "pageNo"));
        Integer totalPage = Convert.toInt(getParamValue(ctx, "totalPage"));
        TunnelTechnicalStatus tunnelTechnicalStatus = tunnelTechnicalStatusService.findTopById(id);

        Map<String,TunnelTechnicalStatusRow> tunnelTechnicalStatusRowMap1 = tunnelTechnicalStatusRowService.findByAttachmentId(id1);
        TunnelTechnicalStatusRow tunnelTechnicalStatusRow1 = new TunnelTechnicalStatusRow();
        Map<String,TunnelTechnicalStatusRow> tunnelTechnicalStatusRowMap2 = tunnelTechnicalStatusRowService.findByAttachmentId(id2);
        TunnelTechnicalStatusRow tunnelTechnicalStatusRow2 = new TunnelTechnicalStatusRow();
        Map<String,TunnelTechnicalStatusRow> tunnelTechnicalStatusRowMap3 = tunnelTechnicalStatusRowService.findByAttachmentId(id3);
        TunnelTechnicalStatusRow tunnelTechnicalStatusRow3 = new TunnelTechnicalStatusRow();
        Map<String,TunnelTechnicalStatusRow> tunnelTechnicalStatusRowMap4 = tunnelTechnicalStatusRowService.findByAttachmentId(id4);
        TunnelTechnicalStatusRow tunnelTechnicalStatusRow4 = new TunnelTechnicalStatusRow();
        IRecordUserService recordUserService = applicationContext.getBean(IRecordUserService.class);
        IReviewUserService reviewUserService = applicationContext.getBean(IReviewUserService.class);
        IDetectUserService detectUserService = applicationContext.getBean(IDetectUserService.class);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");

        // 页数
        rowData.add(Util.blank.isNotBlank(pageNo) ? String.valueOf(pageNo) : "");
        rowData.add(Util.blank.isNotBlank(totalPage) ? String.valueOf(totalPage) : "");
        // 表编号(报表写死)
        rowData.add("");
        rowData.add("隧道技术状况试验检测记录表（附图）");
        rowData.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getDeptName()) ? tunnelTechnicalStatus.getDeptName() : "");
        //记录编号为空
        String recordCode = "";
        rowData.add(Util.blank.isNotBlank(recordCode) ? recordCode : "");
        //rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionSchedule.getRecordCode()) ? bridgeTechnicalConditionSchedule.getRecordCode() : "");

        //"隧道名称", "路线名称", "检测日期", "检测环境",
        rowData.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getTunnelName()) ? tunnelTechnicalStatus.getTunnelName() : "");
        rowData.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getLineName()) ? tunnelTechnicalStatus.getLineName() : "");
        rowData.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getDetectDate()) ? simpleDateFormat.format(tunnelTechnicalStatus.getDetectDate()) : "");
        rowData.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getDetectInstrument()) ? tunnelTechnicalStatus.getDetectInstrument() : "");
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
        if(Util.blank.isNotBlank(tunnelTechnicalStatusRowMap1))
        {
            for (Map.Entry<String, TunnelTechnicalStatusRow> tunnelTechnicalStatusRow : tunnelTechnicalStatusRowMap1.entrySet()){
                if(tunnelTechnicalStatusRow.getKey().equals("photo"))
                {
                    tunnelTechnicalStatusRow1 = tunnelTechnicalStatusRow.getValue();
                    rowData.add(Util.blank.isNotBlank(tunnelTechnicalStatusRow.getValue().getPhotoCode()) ? tunnelTechnicalStatusRow.getValue().getPhotoCode() : "");
                }
                else if(tunnelTechnicalStatusRow.getKey().equals("picture"))
                {
                    tunnelTechnicalStatusRow1 = tunnelTechnicalStatusRow.getValue();
                    rowData.add(Util.blank.isNotBlank(tunnelTechnicalStatusRow.getValue().getImgCode()) ? tunnelTechnicalStatusRow.getValue().getImgCode() : "");
                }
                else
                {
                    tunnelTechnicalStatusRow1 = new TunnelTechnicalStatusRow();
                    rowData.add("");
                }
            }
        }
        else
        {
            rowData.add("");
        }
        if(Util.blank.isNotBlank(tunnelTechnicalStatusRowMap2))
        {
            for (Map.Entry<String, TunnelTechnicalStatusRow> tunnelTechnicalStatusRow : tunnelTechnicalStatusRowMap2.entrySet()){
                if(tunnelTechnicalStatusRow.getKey().equals("photo"))
                {
                    tunnelTechnicalStatusRow2 = tunnelTechnicalStatusRow.getValue();
                    rowData.add(Util.blank.isNotBlank(tunnelTechnicalStatusRow.getValue().getPhotoCode()) ? tunnelTechnicalStatusRow.getValue().getPhotoCode() : "");
                }
                else if(tunnelTechnicalStatusRow.getKey().equals("picture"))
                {
                    tunnelTechnicalStatusRow2 = tunnelTechnicalStatusRow.getValue();
                    rowData.add(Util.blank.isNotBlank(tunnelTechnicalStatusRow.getValue().getImgCode()) ? tunnelTechnicalStatusRow.getValue().getImgCode() : "");
                }
                else
                {
                    tunnelTechnicalStatusRow2 = new TunnelTechnicalStatusRow();
                    rowData.add("");
                }
            }
        }
        else
        {
            rowData.add("");
        }
        if(Util.blank.isNotBlank(tunnelTechnicalStatusRowMap3))
        {
            for (Map.Entry<String, TunnelTechnicalStatusRow> tunnelTechnicalStatusRow : tunnelTechnicalStatusRowMap3.entrySet()){
                if(tunnelTechnicalStatusRow.getKey().equals("photo"))
                {
                    tunnelTechnicalStatusRow3 = tunnelTechnicalStatusRow.getValue();
                    rowData.add(Util.blank.isNotBlank(tunnelTechnicalStatusRow.getValue().getPhotoCode()) ? tunnelTechnicalStatusRow.getValue().getPhotoCode() : "");
                }
                else if(tunnelTechnicalStatusRow.getKey().equals("picture"))
                {
                    tunnelTechnicalStatusRow3 = tunnelTechnicalStatusRow.getValue();
                    rowData.add(Util.blank.isNotBlank(tunnelTechnicalStatusRow.getValue().getImgCode()) ? tunnelTechnicalStatusRow.getValue().getImgCode() : "");
                }
                else
                {
                    tunnelTechnicalStatusRow3 = new TunnelTechnicalStatusRow();
                    rowData.add("");
                }
            }
        }
        else
        {
            rowData.add("");
        }
        if(Util.blank.isNotBlank(tunnelTechnicalStatusRowMap4))
        {
            for (Map.Entry<String, TunnelTechnicalStatusRow> tunnelTechnicalStatusRow : tunnelTechnicalStatusRowMap4.entrySet()){
                if(tunnelTechnicalStatusRow.getKey().equals("photo"))
                {
                    tunnelTechnicalStatusRow4 = tunnelTechnicalStatusRow.getValue();
                    rowData.add(Util.blank.isNotBlank(tunnelTechnicalStatusRow.getValue().getPhotoCode()) ? tunnelTechnicalStatusRow.getValue().getPhotoCode() : "");
                }
                else if(tunnelTechnicalStatusRow.getKey().equals("picture"))
                {
                    tunnelTechnicalStatusRow4 = tunnelTechnicalStatusRow.getValue();
                    rowData.add(Util.blank.isNotBlank(tunnelTechnicalStatusRow.getValue().getImgCode()) ? tunnelTechnicalStatusRow.getValue().getImgCode() : "");
                }
                else
                {
                    tunnelTechnicalStatusRow4 = new TunnelTechnicalStatusRow();
                    rowData.add("");
                }
            }
        }
        else
        {
            rowData.add("");
        }


        //"部件名称1", "部件名称2", "部件名称3", "部件名称4"
        rowData.add(Util.blank.isNotBlank(tunnelTechnicalStatusRow1.getPartName()) ? tunnelTechnicalStatusRow1.getPartName() : "");
        rowData.add(Util.blank.isNotBlank(tunnelTechnicalStatusRow2.getPartName()) ? tunnelTechnicalStatusRow2.getPartName() : "");
        rowData.add(Util.blank.isNotBlank(tunnelTechnicalStatusRow3.getPartName()) ? tunnelTechnicalStatusRow3.getPartName() : "");
        rowData.add(Util.blank.isNotBlank(tunnelTechnicalStatusRow4.getPartName()) ? tunnelTechnicalStatusRow4.getPartName() : "");
        //"里程桩号1", "里程桩号2", "里程桩号3", "里程桩号4"
        rowData.add(Util.blank.isNotBlank(tunnelTechnicalStatusRow1.getMileage()) ? tunnelTechnicalStatusRow1.getMileage() : "");
        rowData.add(Util.blank.isNotBlank(tunnelTechnicalStatusRow2.getMileage()) ? tunnelTechnicalStatusRow2.getMileage() : "");
        rowData.add(Util.blank.isNotBlank(tunnelTechnicalStatusRow3.getMileage()) ? tunnelTechnicalStatusRow3.getMileage() : "");
        rowData.add(Util.blank.isNotBlank(tunnelTechnicalStatusRow4.getMileage()) ? tunnelTechnicalStatusRow4.getMileage() : "");
        //"病害类型1", "病害类型2", "病害类型3", "病害类型4"
        rowData.add(Util.blank.isNotBlank(tunnelTechnicalStatusRow1.getDiseaseType()) ? tunnelTechnicalStatusRow1.getDiseaseType() : "");
        rowData.add(Util.blank.isNotBlank(tunnelTechnicalStatusRow2.getDiseaseType()) ? tunnelTechnicalStatusRow2.getDiseaseType() : "");
        rowData.add(Util.blank.isNotBlank(tunnelTechnicalStatusRow3.getDiseaseType()) ? tunnelTechnicalStatusRow3.getDiseaseType() : "");
        rowData.add(Util.blank.isNotBlank(tunnelTechnicalStatusRow4.getDiseaseType()) ? tunnelTechnicalStatusRow4.getDiseaseType() : "");
        //"病害记录页码1", "病害记录页码2", "病害记录页码3", "病害记录页码4"
        rowData.add(Util.blank.isNotBlank(tunnelTechnicalStatusRow1.getPageNo()) ? tunnelTechnicalStatusRow1.getPageNo() : "");
        rowData.add(Util.blank.isNotBlank(tunnelTechnicalStatusRow2.getPageNo()) ? tunnelTechnicalStatusRow2.getPageNo() : "");
        rowData.add(Util.blank.isNotBlank(tunnelTechnicalStatusRow3.getPageNo()) ? tunnelTechnicalStatusRow3.getPageNo() : "");
        rowData.add(Util.blank.isNotBlank(tunnelTechnicalStatusRow4.getPageNo()) ? tunnelTechnicalStatusRow4.getPageNo() : "");

        //"检测人1","检测人2","检测人3", "记录", "复核", "日期"
        // 检测人
        Map<Integer, List<byte[]>> dataMap = detectUserService.getSignData(tunnelTechnicalStatus.getId());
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
        if(CollectionUtil.isNotEmpty(recordUserService.getSignData(tunnelTechnicalStatus.getId())))
        {
            List<byte[]> recordImages = new ArrayList<>(recordUserService.getSignData(tunnelTechnicalStatus.getId()));
            rowData.add(recordImages);
        }
        else
        {
            rowData.add("");
        }
        // 复核人
        if(CollectionUtil.isNotEmpty(reviewUserService.getSignData(tunnelTechnicalStatus.getId())))
        {
            List<byte[]> reviewImages = new ArrayList<>(reviewUserService.getSignData(tunnelTechnicalStatus.getId()));
            rowData.add(reviewImages);
        }
        else
        {
            rowData.add("");
        }
        // 检测日期
        rowData.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getRecordDate()) ? simpleDateFormat.format(tunnelTechnicalStatus.getRecordDate()) : "");

        dataList.add(rowData);
        setListData(ds, dataList);
        return ds;
    }

    @Override
    public int getIncreasedValueNum() {
        return 0;
    }

}

