package com.gdctjt.report.dataset.businesstable.JGLP05017.bridgetechnicalcondition;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.gdctjt.core.enums.RestCode;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import com.gdctjt.feign.upload.minio.IMinioFeign;
import com.gdctjt.report.core.entity.BaseDataSet;
import com.gdctjt.report.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.BridgeTechnicalCondition;
import com.gdctjt.report.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.IBridgeTechnicalConditionService;
import com.gdctjt.report.testdetect.businesstable.recordreviewtable.IRecordReviewTableService;
import com.gdctjt.report.testdetect.businesstable.recordreviewtable.RecordReviewTable;
import com.gdctjt.report.testdetect.businesstable.recorduser.IRecordUserService;
import com.gdctjt.report.testdetect.businesstable.reviewUser.IReviewUserService;
import com.raqsoft.report.dataset.DataSet;
import com.raqsoft.report.dataset.IDataSetFactory;
import com.raqsoft.report.usermodel.Context;
import com.raqsoft.report.usermodel.DataSetConfig;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * 桥梁技术状况试验检测记录表
 * @author leiyunhong
 * @date 2021-05-25 16:33:36
 */
@Slf4j
public class BridgeTechnicalConditionDataSet extends BaseDataSet implements IDataSetFactory
{

    String[] arrTitle = {"第几页","总页数","表编号","标题", "检测单位名称", "记录编号",
            "桥梁名称", "路线名称", "委托", "仪器名称及编号", "检测环境", "检测依据", "检测日期",
            "构件名称1", "构件名称2", "构件名称3", "构件名称4","构件名称5","构件名称6","构件名称7","构件名称8","构件名称9","构件名称10","构件名称11","构件名称12","构件名称13","构件名称14","构件名称15","构件名称16",
            "构件编号1", "构件编号2", "构件编号3", "构件编号4","构件编号5","构件编号6","构件编号7","构件编号8","构件编号9","构件编号10","构件编号11","构件编号12","构件编号13","构件编号14","构件编号15","构件编号16",
            "病害类型1", "病害类型2", "病害类型3", "病害类型4","病害类型5","病害类型6","病害类型7","病害类型8","病害类型9","病害类型10","病害类型11","病害类型12","病害类型13","病害类型14","病害类型15","病害类型16",
            "位置1", "位置2", "位置3", "位置4","位置5","位置6","位置7","位置8","位置9","位置10","位置11","位置12","位置13","位置14","位置15","位置16",
            "面积1", "面积2", "面积3", "面积4","面积5","面积6","面积7","面积8","面积9","面积10","面积11","面积12","面积13","面积14","面积15","面积16",
            "长度1", "长度2", "长度3", "长度4","长度5","长度6","长度7","长度8","长度9","长度10","长度11","长度12","长度13","长度14","长度15","长度16",
            "宽度1", "宽度2", "宽度3", "宽度4","宽度5","宽度6","宽度7","宽度8","宽度9","宽度10","宽度11","宽度12","宽度13","宽度14","宽度15","宽度16",
            "照片编号1", "照片编号2", "照片编号3", "照片编号4","照片编号5","照片编号6","照片编号7","照片编号8","照片编号9","照片编号10","照片编号11","照片编号12","照片编号13","照片编号14","照片编号15","照片编号16",
            "图片编号1", "图片编号2", "图片编号3", "图片编号4","图片编号5","图片编号6","图片编号7","图片编号8","图片编号9","图片编号10","图片编号11","图片编号12","图片编号13","图片编号14","图片编号15","图片编号16",
            "检测", "记录", "复核", "记录日期"};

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
        IRecordReviewTableService recordReviewTableService = applicationContext.getBean(IRecordReviewTableService.class);
        IBridgeTechnicalConditionService bridgeTechnicalConditionService = applicationContext.getBean(IBridgeTechnicalConditionService.class);
        String id = getParamValue(ctx, "id");
        RecordReviewTable recordReviewTable =recordReviewTableService.getOne(id);
        BridgeTechnicalCondition bridgeTechnicalCondition = bridgeTechnicalConditionService.getOne(recordReviewTable.getObjId());
        IRecordUserService recordUserService = applicationContext.getBean(IRecordUserService.class);
        IReviewUserService reviewUserService = applicationContext.getBean(IReviewUserService.class);

        // 页数
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPageNo()) ? String.valueOf(bridgeTechnicalCondition.getPageNo()) : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getTotalPage()) ? String.valueOf(bridgeTechnicalCondition.getTotalPage()) : "");
        // 表编号
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getTableCodes()) ? bridgeTechnicalCondition.getTableCodes() : "");
        rowData.add("桥梁技术状况试验检测记录表");
        rowData.add(bridgeTechnicalCondition.getDeptName());
        rowData.add(bridgeTechnicalCondition.getRecordCode());

        rowData.add(bridgeTechnicalCondition.getBridgeName());
        rowData.add(bridgeTechnicalCondition.getRouteName());
        rowData.add(bridgeTechnicalCondition.getTaskNumber());
        rowData.add(bridgeTechnicalCondition.getInstrumentName());
        rowData.add(bridgeTechnicalCondition.getDetectEnvironment());
        rowData.add(bridgeTechnicalCondition.getDetectBasis());
        rowData.add(bridgeTechnicalCondition.getDetectDate());

        rowData.add(bridgeTechnicalCondition.getComponentName1());
        rowData.add(bridgeTechnicalCondition.getComponentName2());
        rowData.add(bridgeTechnicalCondition.getComponentName3());
        rowData.add(bridgeTechnicalCondition.getComponentName4());
        rowData.add(bridgeTechnicalCondition.getComponentName5());
        rowData.add(bridgeTechnicalCondition.getComponentName6());
        rowData.add(bridgeTechnicalCondition.getComponentName7());
        rowData.add(bridgeTechnicalCondition.getComponentName8());
        rowData.add(bridgeTechnicalCondition.getComponentName9());
        rowData.add(bridgeTechnicalCondition.getComponentName10());
        rowData.add(bridgeTechnicalCondition.getComponentName11());
        rowData.add(bridgeTechnicalCondition.getComponentName12());
        rowData.add(bridgeTechnicalCondition.getComponentName13());
        rowData.add(bridgeTechnicalCondition.getComponentName14());
        rowData.add(bridgeTechnicalCondition.getComponentName15());
        rowData.add(bridgeTechnicalCondition.getComponentName16());

        rowData.add(bridgeTechnicalCondition.getComponentNo1());
        rowData.add(bridgeTechnicalCondition.getComponentNo2());
        rowData.add(bridgeTechnicalCondition.getComponentNo3());
        rowData.add(bridgeTechnicalCondition.getComponentNo4());
        rowData.add(bridgeTechnicalCondition.getComponentNo5());
        rowData.add(bridgeTechnicalCondition.getComponentNo6());
        rowData.add(bridgeTechnicalCondition.getComponentNo7());
        rowData.add(bridgeTechnicalCondition.getComponentNo8());
        rowData.add(bridgeTechnicalCondition.getComponentNo9());
        rowData.add(bridgeTechnicalCondition.getComponentNo10());
        rowData.add(bridgeTechnicalCondition.getComponentNo11());
        rowData.add(bridgeTechnicalCondition.getComponentNo12());
        rowData.add(bridgeTechnicalCondition.getComponentNo13());
        rowData.add(bridgeTechnicalCondition.getComponentNo14());
        rowData.add(bridgeTechnicalCondition.getComponentNo15());
        rowData.add(bridgeTechnicalCondition.getComponentNo16());

        rowData.add(bridgeTechnicalCondition.getDiseaseType1());
        rowData.add(bridgeTechnicalCondition.getDiseaseType2());
        rowData.add(bridgeTechnicalCondition.getDiseaseType3());
        rowData.add(bridgeTechnicalCondition.getDiseaseType4());
        rowData.add(bridgeTechnicalCondition.getDiseaseType5());
        rowData.add(bridgeTechnicalCondition.getDiseaseType6());
        rowData.add(bridgeTechnicalCondition.getDiseaseType7());
        rowData.add(bridgeTechnicalCondition.getDiseaseType8());
        rowData.add(bridgeTechnicalCondition.getDiseaseType9());
        rowData.add(bridgeTechnicalCondition.getDiseaseType10());
        rowData.add(bridgeTechnicalCondition.getDiseaseType11());
        rowData.add(bridgeTechnicalCondition.getDiseaseType12());
        rowData.add(bridgeTechnicalCondition.getDiseaseType13());
        rowData.add(bridgeTechnicalCondition.getDiseaseType14());
        rowData.add(bridgeTechnicalCondition.getDiseaseType15());
        rowData.add(bridgeTechnicalCondition.getDiseaseType16());

        rowData.add(bridgeTechnicalCondition.getPosition1());
        rowData.add(bridgeTechnicalCondition.getPosition2());
        rowData.add(bridgeTechnicalCondition.getPosition3());
        rowData.add(bridgeTechnicalCondition.getPosition4());
        rowData.add(bridgeTechnicalCondition.getPosition5());
        rowData.add(bridgeTechnicalCondition.getPosition6());
        rowData.add(bridgeTechnicalCondition.getPosition7());
        rowData.add(bridgeTechnicalCondition.getPosition8());
        rowData.add(bridgeTechnicalCondition.getPosition9());
        rowData.add(bridgeTechnicalCondition.getPosition10());
        rowData.add(bridgeTechnicalCondition.getPosition11());
        rowData.add(bridgeTechnicalCondition.getPosition12());
        rowData.add(bridgeTechnicalCondition.getPosition13());
        rowData.add(bridgeTechnicalCondition.getPosition14());
        rowData.add(bridgeTechnicalCondition.getPosition15());
        rowData.add(bridgeTechnicalCondition.getPosition16());

        rowData.add(bridgeTechnicalCondition.getArea1());
        rowData.add(bridgeTechnicalCondition.getArea2());
        rowData.add(bridgeTechnicalCondition.getArea3());
        rowData.add(bridgeTechnicalCondition.getArea4());
        rowData.add(bridgeTechnicalCondition.getArea5());
        rowData.add(bridgeTechnicalCondition.getArea6());
        rowData.add(bridgeTechnicalCondition.getArea7());
        rowData.add(bridgeTechnicalCondition.getArea8());
        rowData.add(bridgeTechnicalCondition.getArea9());
        rowData.add(bridgeTechnicalCondition.getArea10());
        rowData.add(bridgeTechnicalCondition.getArea11());
        rowData.add(bridgeTechnicalCondition.getArea12());
        rowData.add(bridgeTechnicalCondition.getArea13());
        rowData.add(bridgeTechnicalCondition.getArea14());
        rowData.add(bridgeTechnicalCondition.getArea15());
        rowData.add(bridgeTechnicalCondition.getArea16());

        rowData.add(bridgeTechnicalCondition.getLength1());
        rowData.add(bridgeTechnicalCondition.getLength2());
        rowData.add(bridgeTechnicalCondition.getLength3());
        rowData.add(bridgeTechnicalCondition.getLength4());
        rowData.add(bridgeTechnicalCondition.getLength5());
        rowData.add(bridgeTechnicalCondition.getLength6());
        rowData.add(bridgeTechnicalCondition.getLength7());
        rowData.add(bridgeTechnicalCondition.getLength8());
        rowData.add(bridgeTechnicalCondition.getLength9());
        rowData.add(bridgeTechnicalCondition.getLength10());
        rowData.add(bridgeTechnicalCondition.getLength11());
        rowData.add(bridgeTechnicalCondition.getLength12());
        rowData.add(bridgeTechnicalCondition.getLength13());
        rowData.add(bridgeTechnicalCondition.getLength14());
        rowData.add(bridgeTechnicalCondition.getLength15());
        rowData.add(bridgeTechnicalCondition.getLength16());

        rowData.add(bridgeTechnicalCondition.getWidth1());
        rowData.add(bridgeTechnicalCondition.getWidth2());
        rowData.add(bridgeTechnicalCondition.getWidth3());
        rowData.add(bridgeTechnicalCondition.getWidth4());
        rowData.add(bridgeTechnicalCondition.getWidth5());
        rowData.add(bridgeTechnicalCondition.getWidth6());
        rowData.add(bridgeTechnicalCondition.getWidth7());
        rowData.add(bridgeTechnicalCondition.getWidth8());
        rowData.add(bridgeTechnicalCondition.getWidth9());
        rowData.add(bridgeTechnicalCondition.getWidth10());
        rowData.add(bridgeTechnicalCondition.getWidth11());
        rowData.add(bridgeTechnicalCondition.getWidth12());
        rowData.add(bridgeTechnicalCondition.getWidth13());
        rowData.add(bridgeTechnicalCondition.getWidth14());
        rowData.add(bridgeTechnicalCondition.getWidth15());
        rowData.add(bridgeTechnicalCondition.getWidth16());

        rowData.add(bridgeTechnicalCondition.getPhotoNo1());
        rowData.add(bridgeTechnicalCondition.getPhotoNo2());
        rowData.add(bridgeTechnicalCondition.getPhotoNo3());
        rowData.add(bridgeTechnicalCondition.getPhotoNo4());
        rowData.add(bridgeTechnicalCondition.getPhotoNo5());
        rowData.add(bridgeTechnicalCondition.getPhotoNo6());
        rowData.add(bridgeTechnicalCondition.getPhotoNo7());
        rowData.add(bridgeTechnicalCondition.getPhotoNo8());
        rowData.add(bridgeTechnicalCondition.getPhotoNo9());
        rowData.add(bridgeTechnicalCondition.getPhotoNo10());
        rowData.add(bridgeTechnicalCondition.getPhotoNo11());
        rowData.add(bridgeTechnicalCondition.getPhotoNo12());
        rowData.add(bridgeTechnicalCondition.getPhotoNo13());
        rowData.add(bridgeTechnicalCondition.getPhotoNo14());
        rowData.add(bridgeTechnicalCondition.getPhotoNo15());
        rowData.add(bridgeTechnicalCondition.getPhotoNo16());

        rowData.add(bridgeTechnicalCondition.getPictureNo1());
        rowData.add(bridgeTechnicalCondition.getPictureNo2());
        rowData.add(bridgeTechnicalCondition.getPictureNo3());
        rowData.add(bridgeTechnicalCondition.getPictureNo4());
        rowData.add(bridgeTechnicalCondition.getPictureNo5());
        rowData.add(bridgeTechnicalCondition.getPictureNo6());
        rowData.add(bridgeTechnicalCondition.getPictureNo7());
        rowData.add(bridgeTechnicalCondition.getPictureNo8());
        rowData.add(bridgeTechnicalCondition.getPictureNo9());
        rowData.add(bridgeTechnicalCondition.getPictureNo10());
        rowData.add(bridgeTechnicalCondition.getPictureNo11());
        rowData.add(bridgeTechnicalCondition.getPictureNo12());
        rowData.add(bridgeTechnicalCondition.getPictureNo13());
        rowData.add(bridgeTechnicalCondition.getPictureNo14());
        rowData.add(bridgeTechnicalCondition.getPictureNo15());
        rowData.add(bridgeTechnicalCondition.getPictureNo16());

        // 检测人姓名
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getDetectUserNames()) ? bridgeTechnicalCondition.getDetectUserNames() : "");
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
        rowData.add(bridgeTechnicalCondition.getRecordDate());

        dataList.add(rowData);
        setListData(ds, dataList);
        return ds;
    }

}
