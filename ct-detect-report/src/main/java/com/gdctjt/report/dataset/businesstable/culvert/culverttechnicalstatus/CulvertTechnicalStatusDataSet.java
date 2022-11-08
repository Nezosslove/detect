package com.gdctjt.report.dataset.businesstable.culvert.culverttechnicalstatus;

import cn.hutool.core.collection.CollectionUtil;
import com.gdctjt.core.utils.Util;
import com.gdctjt.report.core.entity.BaseDataSet;
import com.gdctjt.report.testdetect.businesstable.culvert.culverttechnicalstatus.CulvertTechnicalStatus;
import com.gdctjt.report.testdetect.businesstable.culvert.culverttechnicalstatus.ICulvertTechnicalStatusService;
import com.gdctjt.report.testdetect.businesstable.detectuser.IDetectUserService;
import com.gdctjt.report.testdetect.businesstable.recorduser.IRecordUserService;
import com.gdctjt.report.testdetect.businesstable.reviewUser.IReviewUserService;
import com.raqsoft.report.dataset.DataSet;
import com.raqsoft.report.dataset.IDataSetFactory;
import com.raqsoft.report.usermodel.Context;
import com.raqsoft.report.usermodel.DataSetConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 涵洞技术状况试验检测记录表
 * @author houxiaohui
 * @date 2022/6/24 15:48
 */
public class CulvertTechnicalStatusDataSet extends BaseDataSet implements IDataSetFactory
{
    String[] arrTitle = {
            "第几页","总页数","表编号","检测单位","记录编号","涵洞名称","路线名称","任务编号",
            "仪器名称及编号","检测环境","检测依据","检测日期","涵洞类型",
            "构件编号第1行","构件编号第2行","构件编号第3行","构件编号第4行","构件编号第5行","构件编号第6行","构件编号第7行","构件编号第8行","构件编号第9行",
            "构件编号第10行","构件编号第11行","构件编号第12行","构件编号第13行","构件编号第14行","构件编号第15行","构件编号第16行","构件编号第17行",
            "构件名称第1行","构件名称第2行","构件名称第3行","构件名称第4行","构件名称第5行","构件名称第6行","构件名称第7行","构件名称第8行","构件名称第9行",
            "构件名称第10行","构件名称第11行","构件名称第12行","构件名称第13行","构件名称第14行","构件名称第15行","构件名称第16行","构件名称第17行",
            "位置第1行","位置第2行","位置第3行","位置第4行","位置第5行","位置第6行","位置第7行","位置第8行","位置第9行",
            "位置第10行","位置第11行","位置第12行","位置第13行","位置第14行","位置第15行","位置第16行","位置第17行",
            "病害类型第1行","病害类型第2行","病害类型第3行","病害类型第4行","病害类型第5行","病害类型第6行","病害类型第7行","病害类型第8行","病害类型第9行",
            "病害类型第10行","病害类型第11行","病害类型第12行","病害类型第13行","病害类型第14行","病害类型第15行","病害类型第16行","病害类型第17行",
            "病害数量第1行","病害数量第2行","病害数量第3行","病害数量第4行","病害数量第5行","病害数量第6行","病害数量第7行","病害数量第8行","病害数量第9行",
            "病害数量第10行","病害数量第11行","病害数量第12行","病害数量第13行","病害数量第14行","病害数量第15行","病害数量第16行","病害数量第17行",
            "面积第1行","面积第2行","面积第3行","面积第4行","面积第5行","面积第6行","面积第7行","面积第8行","面积第9行",
            "面积第10行","面积第11行","面积第12行","面积第13行","面积第14行","面积第15行","面积第16行","面积第17行",
            "长度第1行","长度第2行","长度第3行","长度第4行","长度第5行","长度第6行","长度第7行","长度第8行","长度第9行",
            "长度第10行","长度第11行","长度第12行","长度第13行","长度第14行","长度第15行","长度第16行","长度第17行",
            "宽度第1行","宽度第2行","宽度第3行","宽度第4行","宽度第5行","宽度第6行","宽度第7行","宽度第8行","宽度第9行",
            "宽度第10行","宽度第11行","宽度第12行","宽度第13行","宽度第14行","宽度第15行","宽度第16行","宽度第17行",
            "照片编号第1行","照片编号第2行","照片编号第3行","照片编号第4行","照片编号第5行","照片编号第6行","照片编号第7行","照片编号第8行","照片编号第9行",
            "照片编号第10行","照片编号第11行","照片编号第12行","照片编号第13行","照片编号第14行","照片编号第15行","照片编号第16行","照片编号第17行",
            "图片编号第1行","图片编号第2行","图片编号第3行","图片编号第4行","图片编号第5行","图片编号第6行","图片编号第7行","图片编号第8行","图片编号第9行",
            "图片编号第10行","图片编号第11行","图片编号第12行","图片编号第13行","图片编号第14行","图片编号第15行","图片编号第16行","图片编号第17行",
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

        ApplicationContext applicationContext = WebApplicationContextUtils
                .getRequiredWebApplicationContext(context.getApplication());
        ICulvertTechnicalStatusService culvertTechnicalStatusService = applicationContext.getBean(ICulvertTechnicalStatusService.class);
        CulvertTechnicalStatus culvertTechnicalStatus = culvertTechnicalStatusService.findTopById(id);
        IRecordUserService recordUserService = applicationContext.getBean(IRecordUserService.class);
        IReviewUserService reviewUserService = applicationContext.getBean(IReviewUserService.class);
        IDetectUserService detectUserService = applicationContext.getBean(IDetectUserService.class);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        if (Util.blank.isNotBlank(culvertTechnicalStatus))
        {
            // 页数
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getPageNo()) ? String.valueOf(culvertTechnicalStatus.getPageNo()) : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getTotalPage()) ? String.valueOf(culvertTechnicalStatus.getTotalPage()) : "");
            // 表编号
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getTableCodes()) ? culvertTechnicalStatus.getTableCodes() : "");
            // 检测单位
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getDeptName()) ? culvertTechnicalStatus.getDeptName() : "");
            // 记录编号
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getRecordCode()) ? culvertTechnicalStatus.getRecordCode() : "");
            // 涵洞名称
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getCulvertName()) ? culvertTechnicalStatus.getCulvertName() : "");
            // 路线名称
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getLineName()) ? culvertTechnicalStatus.getLineName() : "");
            // 委托/任务编号
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getTaskCode()) ? culvertTechnicalStatus.getTaskCode() : "");
            // 仪器名称及编号
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getInstrumentCode()) ? culvertTechnicalStatus.getInstrumentCode() : "");
            // 检测环境
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getDetectInstrument()) ? culvertTechnicalStatus.getDetectInstrument() : "");
            // 检测依据
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getDetectBasis()) ? culvertTechnicalStatus.getDetectBasis() : "");
            // 检测日期
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getDetectDate()) ? culvertTechnicalStatus.getDetectDate() : "");
            // 涵洞类型
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getCulvertType()) ? culvertTechnicalStatus.getCulvertType() : "");

            // 构件编号
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getComponentCodeRow1()) ? culvertTechnicalStatus.getComponentCodeRow1() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getComponentCodeRow2()) ? culvertTechnicalStatus.getComponentCodeRow2() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getComponentCodeRow3()) ? culvertTechnicalStatus.getComponentCodeRow3() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getComponentCodeRow4()) ? culvertTechnicalStatus.getComponentCodeRow4() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getComponentCodeRow5()) ? culvertTechnicalStatus.getComponentCodeRow5() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getComponentCodeRow6()) ? culvertTechnicalStatus.getComponentCodeRow6() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getComponentCodeRow7()) ? culvertTechnicalStatus.getComponentCodeRow7() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getComponentCodeRow8()) ? culvertTechnicalStatus.getComponentCodeRow8() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getComponentCodeRow9()) ? culvertTechnicalStatus.getComponentCodeRow9() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getComponentCodeRow10()) ? culvertTechnicalStatus.getComponentCodeRow10() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getComponentCodeRow11()) ? culvertTechnicalStatus.getComponentCodeRow11() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getComponentCodeRow12()) ? culvertTechnicalStatus.getComponentCodeRow12() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getComponentCodeRow13()) ? culvertTechnicalStatus.getComponentCodeRow13() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getComponentCodeRow14()) ? culvertTechnicalStatus.getComponentCodeRow14() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getComponentCodeRow15()) ? culvertTechnicalStatus.getComponentCodeRow15() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getComponentCodeRow16()) ? culvertTechnicalStatus.getComponentCodeRow16() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getComponentCodeRow17()) ? culvertTechnicalStatus.getComponentCodeRow17() : "");

            // 构件名称
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getComponentNameRow1()) ? culvertTechnicalStatus.getComponentNameRow1() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getComponentNameRow2()) ? culvertTechnicalStatus.getComponentNameRow2() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getComponentNameRow3()) ? culvertTechnicalStatus.getComponentNameRow3() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getComponentNameRow4()) ? culvertTechnicalStatus.getComponentNameRow4() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getComponentNameRow5()) ? culvertTechnicalStatus.getComponentNameRow5() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getComponentNameRow6()) ? culvertTechnicalStatus.getComponentNameRow6() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getComponentNameRow7()) ? culvertTechnicalStatus.getComponentNameRow7() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getComponentNameRow8()) ? culvertTechnicalStatus.getComponentNameRow8() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getComponentNameRow9()) ? culvertTechnicalStatus.getComponentNameRow9() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getComponentNameRow10()) ? culvertTechnicalStatus.getComponentNameRow10() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getComponentNameRow11()) ? culvertTechnicalStatus.getComponentNameRow11() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getComponentNameRow12()) ? culvertTechnicalStatus.getComponentNameRow12() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getComponentNameRow13()) ? culvertTechnicalStatus.getComponentNameRow13() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getComponentNameRow14()) ? culvertTechnicalStatus.getComponentNameRow14() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getComponentNameRow15()) ? culvertTechnicalStatus.getComponentNameRow15() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getComponentNameRow16()) ? culvertTechnicalStatus.getComponentNameRow16() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getComponentNameRow17()) ? culvertTechnicalStatus.getComponentNameRow17() : "");

            // 位置
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getPositionRow1()) ? culvertTechnicalStatus.getPositionRow1() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getPositionRow2()) ? culvertTechnicalStatus.getPositionRow2() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getPositionRow3()) ? culvertTechnicalStatus.getPositionRow3() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getPositionRow4()) ? culvertTechnicalStatus.getPositionRow4() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getPositionRow5()) ? culvertTechnicalStatus.getPositionRow5() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getPositionRow6()) ? culvertTechnicalStatus.getPositionRow6() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getPositionRow7()) ? culvertTechnicalStatus.getPositionRow7() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getPositionRow8()) ? culvertTechnicalStatus.getPositionRow8() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getPositionRow9()) ? culvertTechnicalStatus.getPositionRow9() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getPositionRow10()) ? culvertTechnicalStatus.getPositionRow10() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getPositionRow11()) ? culvertTechnicalStatus.getPositionRow11() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getPositionRow12()) ? culvertTechnicalStatus.getPositionRow12() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getPositionRow13()) ? culvertTechnicalStatus.getPositionRow13() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getPositionRow14()) ? culvertTechnicalStatus.getPositionRow14() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getPositionRow15()) ? culvertTechnicalStatus.getPositionRow15() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getPositionRow16()) ? culvertTechnicalStatus.getPositionRow16() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getPositionRow17()) ? culvertTechnicalStatus.getPositionRow17() : "");

            // 病害类型
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getDiseaseTypeRow1()) ? culvertTechnicalStatus.getDiseaseTypeRow1() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getDiseaseTypeRow2()) ? culvertTechnicalStatus.getDiseaseTypeRow2() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getDiseaseTypeRow3()) ? culvertTechnicalStatus.getDiseaseTypeRow3() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getDiseaseTypeRow4()) ? culvertTechnicalStatus.getDiseaseTypeRow4() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getDiseaseTypeRow5()) ? culvertTechnicalStatus.getDiseaseTypeRow5() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getDiseaseTypeRow6()) ? culvertTechnicalStatus.getDiseaseTypeRow6() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getDiseaseTypeRow7()) ? culvertTechnicalStatus.getDiseaseTypeRow7() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getDiseaseTypeRow8()) ? culvertTechnicalStatus.getDiseaseTypeRow8() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getDiseaseTypeRow9()) ? culvertTechnicalStatus.getDiseaseTypeRow9() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getDiseaseTypeRow10()) ? culvertTechnicalStatus.getDiseaseTypeRow10() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getDiseaseTypeRow11()) ? culvertTechnicalStatus.getDiseaseTypeRow11() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getDiseaseTypeRow12()) ? culvertTechnicalStatus.getDiseaseTypeRow12() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getDiseaseTypeRow13()) ? culvertTechnicalStatus.getDiseaseTypeRow13() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getDiseaseTypeRow14()) ? culvertTechnicalStatus.getDiseaseTypeRow14() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getDiseaseTypeRow15()) ? culvertTechnicalStatus.getDiseaseTypeRow15() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getDiseaseTypeRow16()) ? culvertTechnicalStatus.getDiseaseTypeRow16() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getDiseaseTypeRow17()) ? culvertTechnicalStatus.getDiseaseTypeRow17() : "");

            // 病害数量
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getDiseaseNumRow1()) ? culvertTechnicalStatus.getDiseaseNumRow1().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getDiseaseNumRow2()) ? culvertTechnicalStatus.getDiseaseNumRow2().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getDiseaseNumRow3()) ? culvertTechnicalStatus.getDiseaseNumRow3().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getDiseaseNumRow4()) ? culvertTechnicalStatus.getDiseaseNumRow4().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getDiseaseNumRow5()) ? culvertTechnicalStatus.getDiseaseNumRow5().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getDiseaseNumRow6()) ? culvertTechnicalStatus.getDiseaseNumRow6().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getDiseaseNumRow7()) ? culvertTechnicalStatus.getDiseaseNumRow7().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getDiseaseNumRow8()) ? culvertTechnicalStatus.getDiseaseNumRow8().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getDiseaseNumRow9()) ? culvertTechnicalStatus.getDiseaseNumRow9().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getDiseaseNumRow10()) ? culvertTechnicalStatus.getDiseaseNumRow10().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getDiseaseNumRow11()) ? culvertTechnicalStatus.getDiseaseNumRow11().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getDiseaseNumRow12()) ? culvertTechnicalStatus.getDiseaseNumRow12().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getDiseaseNumRow13()) ? culvertTechnicalStatus.getDiseaseNumRow13().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getDiseaseNumRow14()) ? culvertTechnicalStatus.getDiseaseNumRow14().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getDiseaseNumRow15()) ? culvertTechnicalStatus.getDiseaseNumRow15().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getDiseaseNumRow16()) ? culvertTechnicalStatus.getDiseaseNumRow16().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getDiseaseNumRow17()) ? culvertTechnicalStatus.getDiseaseNumRow17().stripTrailingZeros().toPlainString() : "");

            // 面积
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getAreaRow1()) ? culvertTechnicalStatus.getAreaRow1().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getAreaRow2()) ? culvertTechnicalStatus.getAreaRow2().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getAreaRow3()) ? culvertTechnicalStatus.getAreaRow3().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getAreaRow4()) ? culvertTechnicalStatus.getAreaRow4().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getAreaRow5()) ? culvertTechnicalStatus.getAreaRow5().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getAreaRow6()) ? culvertTechnicalStatus.getAreaRow6().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getAreaRow7()) ? culvertTechnicalStatus.getAreaRow7().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getAreaRow8()) ? culvertTechnicalStatus.getAreaRow8().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getAreaRow9()) ? culvertTechnicalStatus.getAreaRow9().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getAreaRow10()) ? culvertTechnicalStatus.getAreaRow10().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getAreaRow11()) ? culvertTechnicalStatus.getAreaRow11().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getAreaRow12()) ? culvertTechnicalStatus.getAreaRow12().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getAreaRow13()) ? culvertTechnicalStatus.getAreaRow13().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getAreaRow14()) ? culvertTechnicalStatus.getAreaRow14().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getAreaRow15()) ? culvertTechnicalStatus.getAreaRow15().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getAreaRow16()) ? culvertTechnicalStatus.getAreaRow16().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getAreaRow17()) ? culvertTechnicalStatus.getAreaRow17().stripTrailingZeros().toPlainString() : "");

            // 长度
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getLengthRow1()) ? culvertTechnicalStatus.getLengthRow1().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getLengthRow2()) ? culvertTechnicalStatus.getLengthRow2().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getLengthRow3()) ? culvertTechnicalStatus.getLengthRow3().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getLengthRow4()) ? culvertTechnicalStatus.getLengthRow4().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getLengthRow5()) ? culvertTechnicalStatus.getLengthRow5().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getLengthRow6()) ? culvertTechnicalStatus.getLengthRow6().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getLengthRow7()) ? culvertTechnicalStatus.getLengthRow7().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getLengthRow8()) ? culvertTechnicalStatus.getLengthRow8().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getLengthRow9()) ? culvertTechnicalStatus.getLengthRow9().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getLengthRow10()) ? culvertTechnicalStatus.getLengthRow10().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getLengthRow11()) ? culvertTechnicalStatus.getLengthRow11().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getLengthRow12()) ? culvertTechnicalStatus.getLengthRow12().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getLengthRow13()) ? culvertTechnicalStatus.getLengthRow13().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getLengthRow14()) ? culvertTechnicalStatus.getLengthRow14().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getLengthRow15()) ? culvertTechnicalStatus.getLengthRow15().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getLengthRow16()) ? culvertTechnicalStatus.getLengthRow16().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getLengthRow17()) ? culvertTechnicalStatus.getLengthRow17().stripTrailingZeros().toPlainString() : "");

            // 宽度
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getWidthRow1()) ? culvertTechnicalStatus.getWidthRow1().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getWidthRow2()) ? culvertTechnicalStatus.getWidthRow2().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getWidthRow3()) ? culvertTechnicalStatus.getWidthRow3().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getWidthRow4()) ? culvertTechnicalStatus.getWidthRow4().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getWidthRow5()) ? culvertTechnicalStatus.getWidthRow5().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getWidthRow6()) ? culvertTechnicalStatus.getWidthRow6().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getWidthRow7()) ? culvertTechnicalStatus.getWidthRow7().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getWidthRow8()) ? culvertTechnicalStatus.getWidthRow8().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getWidthRow9()) ? culvertTechnicalStatus.getWidthRow9().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getWidthRow10()) ? culvertTechnicalStatus.getWidthRow10().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getWidthRow11()) ? culvertTechnicalStatus.getWidthRow11().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getWidthRow12()) ? culvertTechnicalStatus.getWidthRow12().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getWidthRow13()) ? culvertTechnicalStatus.getWidthRow13().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getWidthRow14()) ? culvertTechnicalStatus.getWidthRow14().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getWidthRow15()) ? culvertTechnicalStatus.getWidthRow15().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getWidthRow16()) ? culvertTechnicalStatus.getWidthRow16().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getWidthRow17()) ? culvertTechnicalStatus.getWidthRow17().stripTrailingZeros().toPlainString() : "");

            // 照片编号
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getPhotoCodeRow1()) ? culvertTechnicalStatus.getPhotoCodeRow1() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getPhotoCodeRow2()) ? culvertTechnicalStatus.getPhotoCodeRow2() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getPhotoCodeRow3()) ? culvertTechnicalStatus.getPhotoCodeRow3() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getPhotoCodeRow4()) ? culvertTechnicalStatus.getPhotoCodeRow4() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getPhotoCodeRow5()) ? culvertTechnicalStatus.getPhotoCodeRow5() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getPhotoCodeRow6()) ? culvertTechnicalStatus.getPhotoCodeRow6() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getPhotoCodeRow7()) ? culvertTechnicalStatus.getPhotoCodeRow7() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getPhotoCodeRow8()) ? culvertTechnicalStatus.getPhotoCodeRow8() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getPhotoCodeRow9()) ? culvertTechnicalStatus.getPhotoCodeRow9() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getPhotoCodeRow10()) ? culvertTechnicalStatus.getPhotoCodeRow10() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getPhotoCodeRow11()) ? culvertTechnicalStatus.getPhotoCodeRow11() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getPhotoCodeRow12()) ? culvertTechnicalStatus.getPhotoCodeRow12() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getPhotoCodeRow13()) ? culvertTechnicalStatus.getPhotoCodeRow13() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getPhotoCodeRow14()) ? culvertTechnicalStatus.getPhotoCodeRow14() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getPhotoCodeRow15()) ? culvertTechnicalStatus.getPhotoCodeRow15() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getPhotoCodeRow16()) ? culvertTechnicalStatus.getPhotoCodeRow16() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getPhotoCodeRow17()) ? culvertTechnicalStatus.getPhotoCodeRow17() : "");

            // 图片编号
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getImgCodeRow1()) ? culvertTechnicalStatus.getImgCodeRow1() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getImgCodeRow2()) ? culvertTechnicalStatus.getImgCodeRow2() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getImgCodeRow3()) ? culvertTechnicalStatus.getImgCodeRow3() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getImgCodeRow4()) ? culvertTechnicalStatus.getImgCodeRow4() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getImgCodeRow5()) ? culvertTechnicalStatus.getImgCodeRow5() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getImgCodeRow6()) ? culvertTechnicalStatus.getImgCodeRow6() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getImgCodeRow7()) ? culvertTechnicalStatus.getImgCodeRow7() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getImgCodeRow8()) ? culvertTechnicalStatus.getImgCodeRow8() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getImgCodeRow9()) ? culvertTechnicalStatus.getImgCodeRow9() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getImgCodeRow10()) ? culvertTechnicalStatus.getImgCodeRow10() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getImgCodeRow11()) ? culvertTechnicalStatus.getImgCodeRow11() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getImgCodeRow12()) ? culvertTechnicalStatus.getImgCodeRow12() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getImgCodeRow13()) ? culvertTechnicalStatus.getImgCodeRow13() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getImgCodeRow14()) ? culvertTechnicalStatus.getImgCodeRow14() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getImgCodeRow15()) ? culvertTechnicalStatus.getImgCodeRow15() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getImgCodeRow16()) ? culvertTechnicalStatus.getImgCodeRow16() : "");
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getImgCodeRow17()) ? culvertTechnicalStatus.getImgCodeRow17() : "");

            // 检测
            Map<Integer, List<byte[]>> map = detectUserService.getSignData(culvertTechnicalStatus.getId());
            for(int i = 0; i < 3; ++i)
            {
                if(Util.blank.isNotBlank(map.get(i)))
                {
                    List<byte[]> detectImages = new ArrayList<>(map.get(i));
                    stringList.add(detectImages);
                }
                else
                {
                    stringList.add("");
                }
            }
            // 检测日期
            stringList.add(Util.blank.isNotBlank(culvertTechnicalStatus.getRecordDate()) ? simpleDateFormat.format(culvertTechnicalStatus.getRecordDate()) : "");

            // 记录人
            if(CollectionUtil.isNotEmpty(recordUserService.getSignData(culvertTechnicalStatus.getId())))
            {
                List<byte[]> recordImages = new ArrayList<>(recordUserService.getSignData(culvertTechnicalStatus.getId()));
                stringList.add(recordImages);
            }
            else
            {
                stringList.add("");
            }
            // 复核人
            if(CollectionUtil.isNotEmpty(reviewUserService.getSignData(culvertTechnicalStatus.getId())))
            {
                List<byte[]> reviewImages = new ArrayList<>(reviewUserService.getSignData(culvertTechnicalStatus.getId()));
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

