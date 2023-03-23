package com.gdctjt.report.dataset.businesstable.culvert.culverttechnicalstatusimg;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.convert.Convert;
import com.gdctjt.core.utils.Util;
import com.gdctjt.feign.upload.minio.IMinioFeign;
import com.gdctjt.report.common.CommonService;
import com.gdctjt.report.core.entity.BaseDataSet;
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
    IMinioFeign minioFeign = null;
    String[] arrTitle = {
            "第几页","总页数","表编号","检测单位","记录编号",
            "涵洞名称","路线名称","涵洞类型","照片编号","构件名称","检测日期",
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
        ICulvertTechnicalStatusImgService culvertTechnicalStatusImgService = applicationContext.getBean(ICulvertTechnicalStatusImgService.class);
        CulvertTechnicalStatusImg culvertTechnicalStatusImg = culvertTechnicalStatusImgService.findTopById(id);
        IRecordReviewService recordReviewService = applicationContext.getBean(IRecordReviewService.class);
        RecordReview recordReview = recordReviewService.getOne(culvertTechnicalStatusImg.getRecordReviewId());
        IRecordUserService recordUserService = applicationContext.getBean(IRecordUserService.class);
        IReviewUserService reviewUserService = applicationContext.getBean(IReviewUserService.class);
        IDetectUserService detectUserService = applicationContext.getBean(IDetectUserService.class);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        if (Util.blank.isNotBlank(culvertTechnicalStatusImg))
        {
            // 页数
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatusImg.getPageNo()) ? String.valueOf(culvertTechnicalStatusImg.getPageNo()) : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatusImg.getTotalPage()) ? String.valueOf(culvertTechnicalStatusImg.getTotalPage()) : "");
            // 表编号
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatusImg.getTableCodes()) ? culvertTechnicalStatusImg.getTableCodes() : "");
            // 检测单位
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatusImg.getDeptName()) ? culvertTechnicalStatusImg.getDeptName() : "");
            // 记录编号
            String recordCode = "";
            if(CollectionUtil.isNotEmpty(recordUserService.getSignData(culvertTechnicalStatusImg.getId())) && Util.blank.isNotBlank(culvertTechnicalStatusImg.getRecordDate()))
            {
                SimpleDateFormat sf = new SimpleDateFormat("yyyyMMdd");
                Format formatCount = new DecimalFormat("000");
                recordCode = recordReview.getRecordCode() +"-"+ sf.format(culvertTechnicalStatusImg.getRecordDate())+"-"+employeeNumber+formatCount.format(culvertTechnicalStatusImg.getPageNo());
            }
            stringList.add(Util.blank.isNotBlank(recordCode) ? recordCode : "");
            //stringList.add(Util.blank.isNotBlank(culvertTechnicalStatusImg.getRecordCode()) ? culvertTechnicalStatusImg.getRecordCode() : "");
            // 涵洞名称
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatusImg.getCulvertName()) ? culvertTechnicalStatusImg.getCulvertName() : "");
            // 路线名称
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatusImg.getLineName()) ? culvertTechnicalStatusImg.getLineName() : "");
            // 涵洞类型
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatusImg.getCulvertType()) ? culvertTechnicalStatusImg.getCulvertType() : "");
            // 图片/照片编号
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatusImg.getPhotoCode()) ? culvertTechnicalStatusImg.getPhotoCode() : "");
            // 构件名称
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatusImg.getComponentName()) ? culvertTechnicalStatusImg.getComponentName() : "");
            // 检测日期
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatusImg.getDetectDate()) ? culvertTechnicalStatusImg.getDetectDate() : "");

            List<String> sessionIdList = new ArrayList<>();
            if(Util.blank.isNotBlank(culvertTechnicalStatusImg.getImgSessionId1()))
            {
                sessionIdList.add(culvertTechnicalStatusImg.getImgSessionId1());
            }
            if(Util.blank.isNotBlank(culvertTechnicalStatusImg.getImgSessionId2()))
            {
                sessionIdList.add(culvertTechnicalStatusImg.getImgSessionId2());
            }
            if(Util.blank.isNotBlank(culvertTechnicalStatusImg.getImgSessionId3()))
            {
                sessionIdList.add(culvertTechnicalStatusImg.getImgSessionId3());
            }
            if(Util.blank.isNotBlank(culvertTechnicalStatusImg.getImgSessionId4()))
            {
                sessionIdList.add(culvertTechnicalStatusImg.getImgSessionId4());
            }
            Map<String, List<byte[]>> map = commonService.getImagesMap(sessionIdList);

            // 示意图
            if(Util.blank.isNotBlank(map.get(culvertTechnicalStatusImg.getImgSessionId1())))
            {
                List<byte[]> images1 = new ArrayList<>(map.get(culvertTechnicalStatusImg.getImgSessionId1()));
                stringList.add(images1);
            }
            else
            {
                stringList.add("");
            }
            if(Util.blank.isNotBlank(map.get(culvertTechnicalStatusImg.getImgSessionId2())))
            {
                List<byte[]> images2 = new ArrayList<>(map.get(culvertTechnicalStatusImg.getImgSessionId2()));
                stringList.add(images2);
            }
            else
            {
                stringList.add("");
            }
            if(Util.blank.isNotBlank(map.get(culvertTechnicalStatusImg.getImgSessionId3())))
            {
                List<byte[]> images3 = new ArrayList<>(map.get(culvertTechnicalStatusImg.getImgSessionId3()));
                stringList.add(images3);
            }
            else
            {
                stringList.add("");
            }
            if(Util.blank.isNotBlank(map.get(culvertTechnicalStatusImg.getImgSessionId4())))
            {
                List<byte[]> images4 = new ArrayList<>(map.get(culvertTechnicalStatusImg.getImgSessionId4()));
                stringList.add(images4);
            }
            else
            {
                stringList.add("");
            }

            // 构件编号
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatusImg.getComponentCode1()) ? culvertTechnicalStatusImg.getComponentCode1() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatusImg.getComponentCode2()) ? culvertTechnicalStatusImg.getComponentCode2() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatusImg.getComponentCode3()) ? culvertTechnicalStatusImg.getComponentCode3() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatusImg.getComponentCode4()) ? culvertTechnicalStatusImg.getComponentCode4() : "");

            // 病害类型
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatusImg.getDiseaseType1()) ? culvertTechnicalStatusImg.getDiseaseType1() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatusImg.getDiseaseType2()) ? culvertTechnicalStatusImg.getDiseaseType2() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatusImg.getDiseaseType3()) ? culvertTechnicalStatusImg.getDiseaseType3() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatusImg.getDiseaseType4()) ? culvertTechnicalStatusImg.getDiseaseType4() : "");

            // 图片编号
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatusImg.getImgCode1()) ? culvertTechnicalStatusImg.getImgCode1() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatusImg.getImgCode2()) ? culvertTechnicalStatusImg.getImgCode2() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatusImg.getImgCode3()) ? culvertTechnicalStatusImg.getImgCode3() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatusImg.getImgCode4()) ? culvertTechnicalStatusImg.getImgCode4() : "");

            // 病害记录页码
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatusImg.getDiseasePage1()) ? culvertTechnicalStatusImg.getDiseasePage1() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatusImg.getDiseasePage2()) ? culvertTechnicalStatusImg.getDiseasePage2() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatusImg.getDiseasePage3()) ? culvertTechnicalStatusImg.getDiseasePage3() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatusImg.getDiseasePage4()) ? culvertTechnicalStatusImg.getDiseasePage4() : "");

            // 检测人
            Map<Integer, List<byte[]>> dataMap = detectUserService.getSignData(culvertTechnicalStatusImg.getId());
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
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatusImg.getRecordDate()) ? simpleDateFormat.format(culvertTechnicalStatusImg.getRecordDate()) : "");

            // 记录人
            if(CollectionUtil.isNotEmpty(recordUserService.getSignData(culvertTechnicalStatusImg.getId())))
            {
                List<byte[]> recordImages = new ArrayList<>(recordUserService.getSignData(culvertTechnicalStatusImg.getId()));
                stringList.add(recordImages);
            }
            else
            {
                stringList.add("");
            }
            // 复核人
            if(CollectionUtil.isNotEmpty(reviewUserService.getSignData(culvertTechnicalStatusImg.getId())))
            {
                List<byte[]> reviewImages = new ArrayList<>(reviewUserService.getSignData(culvertTechnicalStatusImg.getId()));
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
