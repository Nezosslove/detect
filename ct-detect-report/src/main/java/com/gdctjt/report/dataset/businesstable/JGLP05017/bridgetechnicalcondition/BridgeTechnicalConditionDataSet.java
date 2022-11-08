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
import com.gdctjt.report.testdetect.businesstable.detectuser.IDetectUserService;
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

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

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
            "检测人1","检测人2","检测人3", "记录", "复核", "记录日期"};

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
        String id = getParamValue(ctx, "id");
        BridgeTechnicalCondition bridgeTechnicalCondition = bridgeTechnicalConditionService.findTopById(id);
        IRecordUserService recordUserService = applicationContext.getBean(IRecordUserService.class);
        IReviewUserService reviewUserService = applicationContext.getBean(IReviewUserService.class);
        IDetectUserService detectUserService = applicationContext.getBean(IDetectUserService.class);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        // 页数
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPageNo()) ? String.valueOf(bridgeTechnicalCondition.getPageNo()) : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getTotalPage()) ? String.valueOf(bridgeTechnicalCondition.getTotalPage()) : "");
        // 表编号
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getTableCodes()) ? bridgeTechnicalCondition.getTableCodes() : "");
        rowData.add("桥梁技术状况试验检测记录表");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getDeptName()) ? bridgeTechnicalCondition.getDeptName() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getRecordCode()) ? bridgeTechnicalCondition.getRecordCode() : "");

        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getBridgeName()) ? bridgeTechnicalCondition.getBridgeName() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getRouteName()) ? bridgeTechnicalCondition.getRouteName() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getTaskNumber()) ? bridgeTechnicalCondition.getTaskNumber() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getInstrumentName()) ? bridgeTechnicalCondition.getInstrumentName() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getDetectEnvironment()) ? bridgeTechnicalCondition.getDetectEnvironment() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getDetectBasis()) ? bridgeTechnicalCondition.getDetectBasis() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getDetectDate()) ? bridgeTechnicalCondition.getDetectDate() : "");

        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getComponentName1()) ? bridgeTechnicalCondition.getComponentName1() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getComponentName2()) ? bridgeTechnicalCondition.getComponentName2() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getComponentName3()) ? bridgeTechnicalCondition.getComponentName3() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getComponentName4()) ? bridgeTechnicalCondition.getComponentName4() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getComponentName5()) ? bridgeTechnicalCondition.getComponentName5() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getComponentName6()) ? bridgeTechnicalCondition.getComponentName6() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getComponentName7()) ? bridgeTechnicalCondition.getComponentName7() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getComponentName8()) ? bridgeTechnicalCondition.getComponentName8() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getComponentName9()) ? bridgeTechnicalCondition.getComponentName9() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getComponentName10()) ? bridgeTechnicalCondition.getComponentName10() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getComponentName11()) ? bridgeTechnicalCondition.getComponentName11() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getComponentName12()) ? bridgeTechnicalCondition.getComponentName12() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getComponentName13()) ? bridgeTechnicalCondition.getComponentName13() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getComponentName14()) ? bridgeTechnicalCondition.getComponentName14() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getComponentName15()) ? bridgeTechnicalCondition.getComponentName15() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getComponentName16()) ? bridgeTechnicalCondition.getComponentName16() : "");

        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getComponentNo1()) ? bridgeTechnicalCondition.getComponentNo1() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getComponentNo2()) ? bridgeTechnicalCondition.getComponentNo2() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getComponentNo3()) ? bridgeTechnicalCondition.getComponentNo3() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getComponentNo4()) ? bridgeTechnicalCondition.getComponentNo4() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getComponentNo5()) ? bridgeTechnicalCondition.getComponentNo5() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getComponentNo6()) ? bridgeTechnicalCondition.getComponentNo6() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getComponentNo7()) ? bridgeTechnicalCondition.getComponentNo7() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getComponentNo8()) ? bridgeTechnicalCondition.getComponentNo8() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getComponentNo9()) ? bridgeTechnicalCondition.getComponentNo9() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getComponentNo10()) ? bridgeTechnicalCondition.getComponentNo10() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getComponentNo11()) ? bridgeTechnicalCondition.getComponentNo11() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getComponentNo12()) ? bridgeTechnicalCondition.getComponentNo12() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getComponentNo13()) ? bridgeTechnicalCondition.getComponentNo13() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getComponentNo14()) ? bridgeTechnicalCondition.getComponentNo14() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getComponentNo15()) ? bridgeTechnicalCondition.getComponentNo15() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getComponentNo16()) ? bridgeTechnicalCondition.getComponentNo16() : "");

        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getDiseaseType1()) ? bridgeTechnicalCondition.getDiseaseType1() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getDiseaseType2()) ? bridgeTechnicalCondition.getDiseaseType2() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getDiseaseType3()) ? bridgeTechnicalCondition.getDiseaseType3() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getDiseaseType4()) ? bridgeTechnicalCondition.getDiseaseType4() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getDiseaseType5()) ? bridgeTechnicalCondition.getDiseaseType5() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getDiseaseType6()) ? bridgeTechnicalCondition.getDiseaseType6() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getDiseaseType7()) ? bridgeTechnicalCondition.getDiseaseType7() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getDiseaseType8()) ? bridgeTechnicalCondition.getDiseaseType8() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getDiseaseType9()) ? bridgeTechnicalCondition.getDiseaseType9() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getDiseaseType10()) ? bridgeTechnicalCondition.getDiseaseType10() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getDiseaseType11()) ? bridgeTechnicalCondition.getDiseaseType11() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getDiseaseType12()) ? bridgeTechnicalCondition.getDiseaseType12() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getDiseaseType13()) ? bridgeTechnicalCondition.getDiseaseType13() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getDiseaseType14()) ? bridgeTechnicalCondition.getDiseaseType14() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getDiseaseType15()) ? bridgeTechnicalCondition.getDiseaseType15() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getDiseaseType16()) ? bridgeTechnicalCondition.getDiseaseType16() : "");

        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPosition1()) ? bridgeTechnicalCondition.getPosition1() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPosition2()) ? bridgeTechnicalCondition.getPosition2() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPosition3()) ? bridgeTechnicalCondition.getPosition3() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPosition4()) ? bridgeTechnicalCondition.getPosition4() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPosition5()) ? bridgeTechnicalCondition.getPosition5() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPosition6()) ? bridgeTechnicalCondition.getPosition6() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPosition7()) ? bridgeTechnicalCondition.getPosition7() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPosition8()) ? bridgeTechnicalCondition.getPosition8() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPosition9()) ? bridgeTechnicalCondition.getPosition9() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPosition10()) ? bridgeTechnicalCondition.getPosition10() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPosition11()) ? bridgeTechnicalCondition.getPosition11() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPosition12()) ? bridgeTechnicalCondition.getPosition12() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPosition13()) ? bridgeTechnicalCondition.getPosition13() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPosition14()) ? bridgeTechnicalCondition.getPosition14() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPosition15()) ? bridgeTechnicalCondition.getPosition15() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPosition16()) ? bridgeTechnicalCondition.getPosition16() : "");

        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getArea1()) ? bridgeTechnicalCondition.getArea1() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getArea2()) ? bridgeTechnicalCondition.getArea2() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getArea3()) ? bridgeTechnicalCondition.getArea3() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getArea4()) ? bridgeTechnicalCondition.getArea4() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getArea5()) ? bridgeTechnicalCondition.getArea5() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getArea6()) ? bridgeTechnicalCondition.getArea6() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getArea7()) ? bridgeTechnicalCondition.getArea7() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getArea8()) ? bridgeTechnicalCondition.getArea8() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getArea9()) ? bridgeTechnicalCondition.getArea9() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getArea10()) ? bridgeTechnicalCondition.getArea10() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getArea11()) ? bridgeTechnicalCondition.getArea11() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getArea12()) ? bridgeTechnicalCondition.getArea12() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getArea13()) ? bridgeTechnicalCondition.getArea13() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getArea14()) ? bridgeTechnicalCondition.getArea14() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getArea15()) ? bridgeTechnicalCondition.getArea15() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getArea16()) ? bridgeTechnicalCondition.getArea16() : "");

        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getLength1()) ? bridgeTechnicalCondition.getLength1() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getLength2()) ? bridgeTechnicalCondition.getLength2() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getLength3()) ? bridgeTechnicalCondition.getLength3() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getLength4()) ? bridgeTechnicalCondition.getLength4() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getLength5()) ? bridgeTechnicalCondition.getLength5() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getLength6()) ? bridgeTechnicalCondition.getLength6() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getLength7()) ? bridgeTechnicalCondition.getLength7() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getLength8()) ? bridgeTechnicalCondition.getLength8() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getLength9()) ? bridgeTechnicalCondition.getLength9() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getLength10()) ? bridgeTechnicalCondition.getLength10() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getLength11()) ? bridgeTechnicalCondition.getLength11() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getLength12()) ? bridgeTechnicalCondition.getLength12() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getLength13()) ? bridgeTechnicalCondition.getLength13() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getLength14()) ? bridgeTechnicalCondition.getLength14() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getLength15()) ? bridgeTechnicalCondition.getLength15() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getLength16()) ? bridgeTechnicalCondition.getLength16() : "");

        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getWidth1()) ? bridgeTechnicalCondition.getWidth1() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getWidth2()) ? bridgeTechnicalCondition.getWidth2() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getWidth3()) ? bridgeTechnicalCondition.getWidth3() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getWidth4()) ? bridgeTechnicalCondition.getWidth4() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getWidth5()) ? bridgeTechnicalCondition.getWidth5() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getWidth6()) ? bridgeTechnicalCondition.getWidth6() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getWidth7()) ? bridgeTechnicalCondition.getWidth7() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getWidth8()) ? bridgeTechnicalCondition.getWidth8() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getWidth9()) ? bridgeTechnicalCondition.getWidth9() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getWidth10()) ? bridgeTechnicalCondition.getWidth10() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getWidth11()) ? bridgeTechnicalCondition.getWidth11() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getWidth12()) ? bridgeTechnicalCondition.getWidth12() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getWidth13()) ? bridgeTechnicalCondition.getWidth13() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getWidth14()) ? bridgeTechnicalCondition.getWidth14() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getWidth15()) ? bridgeTechnicalCondition.getWidth15() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getWidth16()) ? bridgeTechnicalCondition.getWidth16() : "");

        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPhotoNo1()) ? bridgeTechnicalCondition.getPhotoNo1() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPhotoNo2()) ? bridgeTechnicalCondition.getPhotoNo2() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPhotoNo3()) ? bridgeTechnicalCondition.getPhotoNo3() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPhotoNo4()) ? bridgeTechnicalCondition.getPhotoNo4() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPhotoNo5()) ? bridgeTechnicalCondition.getPhotoNo5() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPhotoNo6()) ? bridgeTechnicalCondition.getPhotoNo6() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPhotoNo7()) ? bridgeTechnicalCondition.getPhotoNo7() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPhotoNo8()) ? bridgeTechnicalCondition.getPhotoNo8() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPhotoNo9()) ? bridgeTechnicalCondition.getPhotoNo9() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPhotoNo10()) ? bridgeTechnicalCondition.getPhotoNo10() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPhotoNo11()) ? bridgeTechnicalCondition.getPhotoNo11() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPhotoNo12()) ? bridgeTechnicalCondition.getPhotoNo12() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPhotoNo13()) ? bridgeTechnicalCondition.getPhotoNo13() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPhotoNo14()) ? bridgeTechnicalCondition.getPhotoNo14() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPhotoNo15()) ? bridgeTechnicalCondition.getPhotoNo15() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPhotoNo16()) ? bridgeTechnicalCondition.getPhotoNo16() : "");

        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPictureNo1()) ? bridgeTechnicalCondition.getPictureNo1() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPictureNo2()) ? bridgeTechnicalCondition.getPictureNo2() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPictureNo3()) ? bridgeTechnicalCondition.getPictureNo3() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPictureNo4()) ? bridgeTechnicalCondition.getPictureNo4() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPictureNo5()) ? bridgeTechnicalCondition.getPictureNo5() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPictureNo6()) ? bridgeTechnicalCondition.getPictureNo6() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPictureNo7()) ? bridgeTechnicalCondition.getPictureNo7() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPictureNo8()) ? bridgeTechnicalCondition.getPictureNo8() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPictureNo9()) ? bridgeTechnicalCondition.getPictureNo9() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPictureNo10()) ? bridgeTechnicalCondition.getPictureNo10() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPictureNo11()) ? bridgeTechnicalCondition.getPictureNo11() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPictureNo12()) ? bridgeTechnicalCondition.getPictureNo12() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPictureNo13()) ? bridgeTechnicalCondition.getPictureNo13() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPictureNo14()) ? bridgeTechnicalCondition.getPictureNo14() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPictureNo15()) ? bridgeTechnicalCondition.getPictureNo15() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getPictureNo16()) ? bridgeTechnicalCondition.getPictureNo16() : "");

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
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getRecordDate()) ? simpleDateFormat.format(bridgeTechnicalCondition.getRecordDate()) : "");

        dataList.add(rowData);
        setListData(ds, dataList);
        return ds;
    }

}
