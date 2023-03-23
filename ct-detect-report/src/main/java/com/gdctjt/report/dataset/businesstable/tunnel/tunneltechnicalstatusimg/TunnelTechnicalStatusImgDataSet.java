package com.gdctjt.report.dataset.businesstable.tunnel.tunneltechnicalstatusimg;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.convert.Convert;
import com.gdctjt.core.utils.Util;
import com.gdctjt.feign.upload.minio.IMinioFeign;
import com.gdctjt.report.common.CommonService;
import com.gdctjt.report.core.entity.BaseDataSet;
import com.gdctjt.report.testdetect.businesstable.detectuser.IDetectUserService;
import com.gdctjt.report.testdetect.businesstable.recordreview.IRecordReviewService;
import com.gdctjt.report.testdetect.businesstable.recordreview.RecordReview;
import com.gdctjt.report.testdetect.businesstable.recorduser.IRecordUserService;
import com.gdctjt.report.testdetect.businesstable.reviewUser.IReviewUserService;
import com.gdctjt.report.testdetect.businesstable.tunnel.tunneltechnicalstatusimg.ITunnelTechnicalStatusImgService;
import com.gdctjt.report.testdetect.businesstable.tunnel.tunneltechnicalstatusimg.TunnelTechnicalStatusImg;
import com.raqsoft.report.dataset.DataSet;
import com.raqsoft.report.dataset.IDataSetFactory;
import com.raqsoft.report.usermodel.Context;
import com.raqsoft.report.usermodel.DataSetConfig;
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
    String[] arrTitle = {
            "第几页","总页数","表编号","检测单位","记录编号",
            "隧道名称","路线名称","构件名称","照片编号","病害位置","检测日期",
            "示意图1","示意图2","示意图3","示意图4",
            "构件编号1","构件编号2","构件编号3","构件编号4",
            "病害类型1","病害类型2","病害类型3","病害类型4",
            "图片编号1","图片编号2","图片编号3","图片编号4",
            "病害记录页码1","病害记录页码2","病害记录页码3","病害记录页码4",
            "检测人1","检测人2","检测人3","记录日期","记录","复核"
    };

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
        Integer employeeNumber = Convert.toInt(getParamValue(context, "employeeNumber"));

        ApplicationContext applicationContext = WebApplicationContextUtils
                .getRequiredWebApplicationContext(context.getApplication());
        CommonService commonService = applicationContext.getBean(CommonService.class);
        ITunnelTechnicalStatusImgService tunnelTechnicalStatusImgService = applicationContext.getBean(ITunnelTechnicalStatusImgService.class);
        TunnelTechnicalStatusImg tunnelTechnicalStatusImg = tunnelTechnicalStatusImgService.findTopById(id);
        IRecordReviewService recordReviewService = applicationContext.getBean(IRecordReviewService.class);
        RecordReview recordReview = recordReviewService.getOne(tunnelTechnicalStatusImg.getRecordReviewId());
        IRecordUserService recordUserService = applicationContext.getBean(IRecordUserService.class);
        IReviewUserService reviewUserService = applicationContext.getBean(IReviewUserService.class);
        IDetectUserService detectUserService = applicationContext.getBean(IDetectUserService.class);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        if (Util.blank.isNotBlank(tunnelTechnicalStatusImg))
        {
            // 页数
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatusImg.getPageNo()) ? String.valueOf(tunnelTechnicalStatusImg.getPageNo()) : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatusImg.getTotalPage()) ? String.valueOf(tunnelTechnicalStatusImg.getTotalPage()) : "");
            // 表编号
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatusImg.getTableCodes()) ? tunnelTechnicalStatusImg.getTableCodes() : "");
            // 检测单位
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatusImg.getDeptName()) ? tunnelTechnicalStatusImg.getDeptName() : "");
            // 记录编号
            // 记录编号
            String recordCode = "";
            if(CollectionUtil.isNotEmpty(recordUserService.getSignData(tunnelTechnicalStatusImg.getId())) && Util.blank.isNotBlank(tunnelTechnicalStatusImg.getRecordDate()))
            {
                SimpleDateFormat sf = new SimpleDateFormat("yyyyMMdd");
                Format formatCount = new DecimalFormat("000");
                recordCode = recordReview.getRecordCode() +"-"+ sf.format(tunnelTechnicalStatusImg.getRecordDate())+"-"+employeeNumber+formatCount.format(tunnelTechnicalStatusImg.getPageNo());
            }
            stringList.add(Util.blank.isNotBlank(recordCode) ? recordCode : "");
            //stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatusImg.getRecordCode()) ? tunnelTechnicalStatusImg.getRecordCode() : "");
            // 隧道名称
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatusImg.getTunnelName()) ? tunnelTechnicalStatusImg.getTunnelName() : "");
            // 路线名称
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatusImg.getLineName()) ? tunnelTechnicalStatusImg.getLineName() : "");
            // 构件名称
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatusImg.getComponentName()) ? tunnelTechnicalStatusImg.getComponentName() : "");
            // 图片/照片编号
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatusImg.getPhotoCode()) ? tunnelTechnicalStatusImg.getPhotoCode() : "");
            // 病害位置
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatusImg.getDiseaseLocation()) ? tunnelTechnicalStatusImg.getDiseaseLocation() : "");
            // 检测日期
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatusImg.getDetectDate()) ? tunnelTechnicalStatusImg.getDetectDate() : "");

            List<String> sessionIdList = new ArrayList<>();
            if(Util.blank.isNotBlank(tunnelTechnicalStatusImg.getImgSessionId1()))
            {
                sessionIdList.add(tunnelTechnicalStatusImg.getImgSessionId1());
            }
            if(Util.blank.isNotBlank(tunnelTechnicalStatusImg.getImgSessionId2()))
            {
                sessionIdList.add(tunnelTechnicalStatusImg.getImgSessionId2());
            }
            if(Util.blank.isNotBlank(tunnelTechnicalStatusImg.getImgSessionId3()))
            {
                sessionIdList.add(tunnelTechnicalStatusImg.getImgSessionId3());
            }
            if(Util.blank.isNotBlank(tunnelTechnicalStatusImg.getImgSessionId4()))
            {
                sessionIdList.add(tunnelTechnicalStatusImg.getImgSessionId4());
            }
            Map<String, List<byte[]>> map = commonService.getImagesMap(sessionIdList);

            // 示意图
            if(Util.blank.isNotBlank(map.get(tunnelTechnicalStatusImg.getImgSessionId1())))
            {
                List<byte[]> images1 = new ArrayList<>(map.get(tunnelTechnicalStatusImg.getImgSessionId1()));
                stringList.add(images1);
            }
            else
            {
                stringList.add("");
            }
            if(Util.blank.isNotBlank(map.get(tunnelTechnicalStatusImg.getImgSessionId2())))
            {
                List<byte[]> images2 = new ArrayList<>(map.get(tunnelTechnicalStatusImg.getImgSessionId2()));
                stringList.add(images2);
            }
            else
            {
                stringList.add("");
            }
            if(Util.blank.isNotBlank(map.get(tunnelTechnicalStatusImg.getImgSessionId3())))
            {
                List<byte[]> images3 = new ArrayList<>(map.get(tunnelTechnicalStatusImg.getImgSessionId3()));
                stringList.add(images3);
            }
            else
            {
                stringList.add("");
            }
            if(Util.blank.isNotBlank(map.get(tunnelTechnicalStatusImg.getImgSessionId4())))
            {
                List<byte[]> images4 = new ArrayList<>(map.get(tunnelTechnicalStatusImg.getImgSessionId4()));
                stringList.add(images4);
            }
            else
            {
                stringList.add("");
            }

            // 构件编号
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatusImg.getComponentCode1()) ? tunnelTechnicalStatusImg.getComponentCode1() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatusImg.getComponentCode2()) ? tunnelTechnicalStatusImg.getComponentCode2() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatusImg.getComponentCode3()) ? tunnelTechnicalStatusImg.getComponentCode3() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatusImg.getComponentCode4()) ? tunnelTechnicalStatusImg.getComponentCode4() : "");

            // 病害类型
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatusImg.getDiseaseType1()) ? tunnelTechnicalStatusImg.getDiseaseType1() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatusImg.getDiseaseType2()) ? tunnelTechnicalStatusImg.getDiseaseType2() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatusImg.getDiseaseType3()) ? tunnelTechnicalStatusImg.getDiseaseType3() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatusImg.getDiseaseType4()) ? tunnelTechnicalStatusImg.getDiseaseType4() : "");

            // 图片编号
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatusImg.getImgCode1()) ? tunnelTechnicalStatusImg.getImgCode1() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatusImg.getImgCode2()) ? tunnelTechnicalStatusImg.getImgCode2() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatusImg.getImgCode3()) ? tunnelTechnicalStatusImg.getImgCode3() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatusImg.getImgCode4()) ? tunnelTechnicalStatusImg.getImgCode4() : "");

            // 病害记录页码
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatusImg.getDiseasePage1()) ? tunnelTechnicalStatusImg.getDiseasePage1() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatusImg.getDiseasePage2()) ? tunnelTechnicalStatusImg.getDiseasePage2() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatusImg.getDiseasePage3()) ? tunnelTechnicalStatusImg.getDiseasePage3() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatusImg.getDiseasePage4()) ? tunnelTechnicalStatusImg.getDiseasePage4() : "");

            // 检测人姓名
            Map<Integer, List<byte[]>> dataMap = detectUserService.getSignData(tunnelTechnicalStatusImg.getId());
            for(int i = 0; i < 3; ++i)
            {
                if(Util.blank.isNotBlank(dataMap.get(i)))
                {
                    List<byte[]> detectImages = new ArrayList<>(dataMap.get(i));
                    stringList.add(detectImages);
                }
                else
                {
                    stringList.add("");
                }
            }
            // 检测日期
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatusImg.getRecordDate()) ? simpleDateFormat.format(tunnelTechnicalStatusImg.getRecordDate()) : "");

            // 记录人
            if(CollectionUtil.isNotEmpty(recordUserService.getSignData(tunnelTechnicalStatusImg.getId())))
            {
                List<byte[]> recordImages = new ArrayList<>(recordUserService.getSignData(tunnelTechnicalStatusImg.getId()));
                stringList.add(recordImages);
            }
            else
            {
                stringList.add("");
            }
            // 复核人
            if(CollectionUtil.isNotEmpty(reviewUserService.getSignData(tunnelTechnicalStatusImg.getId())))
            {
                List<byte[]> reviewImages = new ArrayList<>(reviewUserService.getSignData(tunnelTechnicalStatusImg.getId()));
                stringList.add(reviewImages);
            }
            else
            {
                stringList.add("");
            }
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

