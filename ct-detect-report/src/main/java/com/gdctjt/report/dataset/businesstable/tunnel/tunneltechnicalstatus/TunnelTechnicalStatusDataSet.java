package com.gdctjt.report.dataset.businesstable.tunnel.tunneltechnicalstatus;

import cn.hutool.core.collection.CollectionUtil;
import com.gdctjt.core.utils.Util;
import com.gdctjt.report.core.entity.BaseDataSet;
import com.gdctjt.report.testdetect.businesstable.detectuser.IDetectUserService;
import com.gdctjt.report.testdetect.businesstable.recorduser.IRecordUserService;
import com.gdctjt.report.testdetect.businesstable.reviewUser.IReviewUserService;
import com.gdctjt.report.testdetect.businesstable.tunnel.tunneltechnicalstatus.ITunnelTechnicalStatusService;
import com.gdctjt.report.testdetect.businesstable.tunnel.tunneltechnicalstatus.TunnelTechnicalStatus;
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
 * 隧道技术状况试验检测记录表
 * @author houxiaohui
 * @date 2022/6/24 14:45
 */
public class TunnelTechnicalStatusDataSet extends BaseDataSet implements IDataSetFactory
{
    String[] arrTitle = {
            "第几页","总页数","表编号","检测单位","记录编号","隧道名称","路线名称","任务编号",
            "仪器名称及编号","检测环境","检测依据","检测日期",
            "部件名称第1行","部件名称第2行","部件名称第3行","部件名称第4行","部件名称第5行","部件名称第6行","部件名称第7行","部件名称第8行","部件名称第9行",
            "部件名称第10行","部件名称第11行","部件名称第12行","部件名称第13行","部件名称第14行","部件名称第15行","部件名称第16行","部件名称第17行",
            "里程桩号第1行","里程桩号第2行","里程桩号第3行","里程桩号第4行","里程桩号第5行","里程桩号第6行","里程桩号第7行","里程桩号第8行","里程桩号第9行",
            "里程桩号第10行","里程桩号第11行","里程桩号第12行","里程桩号第13行","里程桩号第14行","里程桩号第15行","里程桩号第16行","里程桩号第17行",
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
        ITunnelTechnicalStatusService tunnelTechnicalStatusService = applicationContext.getBean(ITunnelTechnicalStatusService.class);
        TunnelTechnicalStatus tunnelTechnicalStatus = tunnelTechnicalStatusService.findTopById(id);
        IRecordUserService recordUserService = applicationContext.getBean(IRecordUserService.class);
        IReviewUserService reviewUserService = applicationContext.getBean(IReviewUserService.class);
        IDetectUserService detectUserService = applicationContext.getBean(IDetectUserService.class);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        if (Util.blank.isNotBlank(tunnelTechnicalStatus))
        {
            // 页数
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPageNo()) ? String.valueOf(tunnelTechnicalStatus.getPageNo()) : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getTotalPage()) ? String.valueOf(tunnelTechnicalStatus.getTotalPage()) : "");
            // 表编号
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getTableCodes()) ? tunnelTechnicalStatus.getTableCodes() : "");
            // 检测单位
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getDeptName()) ? tunnelTechnicalStatus.getDeptName() : "");
            // 记录编号
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getRecordCode()) ? tunnelTechnicalStatus.getRecordCode() : "");
            // 隧道名称
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getTunnelName()) ? tunnelTechnicalStatus.getTunnelName() : "");
            // 路线名称
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getLineName()) ? tunnelTechnicalStatus.getLineName() : "");
            // 委托/任务编号
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getTaskCode()) ? tunnelTechnicalStatus.getTaskCode() : "");
            // 仪器名称及编号
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getInstrumentCode()) ? tunnelTechnicalStatus.getInstrumentCode() : "");
            // 检测环境
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getDetectInstrument()) ? tunnelTechnicalStatus.getDetectInstrument() : "");
            // 检测依据
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getDetectBasis()) ? tunnelTechnicalStatus.getDetectBasis() : "");
            // 检测日期
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getDetectDate()) ? tunnelTechnicalStatus.getDetectDate() : "");

            // 部件名称
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPartNameRow1()) ? tunnelTechnicalStatus.getPartNameRow1() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPartNameRow2()) ? tunnelTechnicalStatus.getPartNameRow2() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPartNameRow3()) ? tunnelTechnicalStatus.getPartNameRow3() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPartNameRow4()) ? tunnelTechnicalStatus.getPartNameRow4() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPartNameRow5()) ? tunnelTechnicalStatus.getPartNameRow5() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPartNameRow6()) ? tunnelTechnicalStatus.getPartNameRow6() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPartNameRow7()) ? tunnelTechnicalStatus.getPartNameRow7() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPartNameRow8()) ? tunnelTechnicalStatus.getPartNameRow8() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPartNameRow9()) ? tunnelTechnicalStatus.getPartNameRow9() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPartNameRow10()) ? tunnelTechnicalStatus.getPartNameRow10() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPartNameRow11()) ? tunnelTechnicalStatus.getPartNameRow11() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPartNameRow12()) ? tunnelTechnicalStatus.getPartNameRow12() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPartNameRow13()) ? tunnelTechnicalStatus.getPartNameRow13() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPartNameRow14()) ? tunnelTechnicalStatus.getPartNameRow14() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPartNameRow15()) ? tunnelTechnicalStatus.getPartNameRow15() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPartNameRow16()) ? tunnelTechnicalStatus.getPartNameRow16() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPartNameRow17()) ? tunnelTechnicalStatus.getPartNameRow17() : "");

            // 里程桩号
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getMileageRow1()) ? tunnelTechnicalStatus.getMileageRow1() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getMileageRow2()) ? tunnelTechnicalStatus.getMileageRow2() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getMileageRow3()) ? tunnelTechnicalStatus.getMileageRow3() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getMileageRow4()) ? tunnelTechnicalStatus.getMileageRow4() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getMileageRow5()) ? tunnelTechnicalStatus.getMileageRow5() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getMileageRow6()) ? tunnelTechnicalStatus.getMileageRow6() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getMileageRow7()) ? tunnelTechnicalStatus.getMileageRow7() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getMileageRow8()) ? tunnelTechnicalStatus.getMileageRow8() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getMileageRow9()) ? tunnelTechnicalStatus.getMileageRow9() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getMileageRow10()) ? tunnelTechnicalStatus.getMileageRow10() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getMileageRow11()) ? tunnelTechnicalStatus.getMileageRow11() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getMileageRow12()) ? tunnelTechnicalStatus.getMileageRow12() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getMileageRow13()) ? tunnelTechnicalStatus.getMileageRow13() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getMileageRow14()) ? tunnelTechnicalStatus.getMileageRow14() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getMileageRow15()) ? tunnelTechnicalStatus.getMileageRow15() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getMileageRow16()) ? tunnelTechnicalStatus.getMileageRow16() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getMileageRow17()) ? tunnelTechnicalStatus.getMileageRow17() : "");

            // 位置
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPositionRow1()) ? tunnelTechnicalStatus.getPositionRow1() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPositionRow2()) ? tunnelTechnicalStatus.getPositionRow2() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPositionRow3()) ? tunnelTechnicalStatus.getPositionRow3() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPositionRow4()) ? tunnelTechnicalStatus.getPositionRow4() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPositionRow5()) ? tunnelTechnicalStatus.getPositionRow5() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPositionRow6()) ? tunnelTechnicalStatus.getPositionRow6() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPositionRow7()) ? tunnelTechnicalStatus.getPositionRow7() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPositionRow8()) ? tunnelTechnicalStatus.getPositionRow8() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPositionRow9()) ? tunnelTechnicalStatus.getPositionRow9() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPositionRow10()) ? tunnelTechnicalStatus.getPositionRow10() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPositionRow11()) ? tunnelTechnicalStatus.getPositionRow11() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPositionRow12()) ? tunnelTechnicalStatus.getPositionRow12() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPositionRow13()) ? tunnelTechnicalStatus.getPositionRow13() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPositionRow14()) ? tunnelTechnicalStatus.getPositionRow14() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPositionRow15()) ? tunnelTechnicalStatus.getPositionRow15() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPositionRow16()) ? tunnelTechnicalStatus.getPositionRow16() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPositionRow17()) ? tunnelTechnicalStatus.getPositionRow17() : "");

            // 病害类型
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getDiseaseTypeRow1()) ? tunnelTechnicalStatus.getDiseaseTypeRow1() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getDiseaseTypeRow2()) ? tunnelTechnicalStatus.getDiseaseTypeRow2() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getDiseaseTypeRow3()) ? tunnelTechnicalStatus.getDiseaseTypeRow3() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getDiseaseTypeRow4()) ? tunnelTechnicalStatus.getDiseaseTypeRow4() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getDiseaseTypeRow5()) ? tunnelTechnicalStatus.getDiseaseTypeRow5() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getDiseaseTypeRow6()) ? tunnelTechnicalStatus.getDiseaseTypeRow6() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getDiseaseTypeRow7()) ? tunnelTechnicalStatus.getDiseaseTypeRow7() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getDiseaseTypeRow8()) ? tunnelTechnicalStatus.getDiseaseTypeRow8() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getDiseaseTypeRow9()) ? tunnelTechnicalStatus.getDiseaseTypeRow9() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getDiseaseTypeRow10()) ? tunnelTechnicalStatus.getDiseaseTypeRow10() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getDiseaseTypeRow11()) ? tunnelTechnicalStatus.getDiseaseTypeRow11() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getDiseaseTypeRow12()) ? tunnelTechnicalStatus.getDiseaseTypeRow12() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getDiseaseTypeRow13()) ? tunnelTechnicalStatus.getDiseaseTypeRow13() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getDiseaseTypeRow14()) ? tunnelTechnicalStatus.getDiseaseTypeRow14() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getDiseaseTypeRow15()) ? tunnelTechnicalStatus.getDiseaseTypeRow15() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getDiseaseTypeRow16()) ? tunnelTechnicalStatus.getDiseaseTypeRow16() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getDiseaseTypeRow17()) ? tunnelTechnicalStatus.getDiseaseTypeRow17() : "");

            // 病害数量
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getDiseaseNumRow1()) ? tunnelTechnicalStatus.getDiseaseNumRow1().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getDiseaseNumRow2()) ? tunnelTechnicalStatus.getDiseaseNumRow2().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getDiseaseNumRow3()) ? tunnelTechnicalStatus.getDiseaseNumRow3().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getDiseaseNumRow4()) ? tunnelTechnicalStatus.getDiseaseNumRow4().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getDiseaseNumRow5()) ? tunnelTechnicalStatus.getDiseaseNumRow5().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getDiseaseNumRow6()) ? tunnelTechnicalStatus.getDiseaseNumRow6().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getDiseaseNumRow7()) ? tunnelTechnicalStatus.getDiseaseNumRow7().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getDiseaseNumRow8()) ? tunnelTechnicalStatus.getDiseaseNumRow8().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getDiseaseNumRow9()) ? tunnelTechnicalStatus.getDiseaseNumRow9().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getDiseaseNumRow10()) ? tunnelTechnicalStatus.getDiseaseNumRow10().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getDiseaseNumRow11()) ? tunnelTechnicalStatus.getDiseaseNumRow11().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getDiseaseNumRow12()) ? tunnelTechnicalStatus.getDiseaseNumRow12().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getDiseaseNumRow13()) ? tunnelTechnicalStatus.getDiseaseNumRow13().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getDiseaseNumRow14()) ? tunnelTechnicalStatus.getDiseaseNumRow14().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getDiseaseNumRow15()) ? tunnelTechnicalStatus.getDiseaseNumRow15().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getDiseaseNumRow16()) ? tunnelTechnicalStatus.getDiseaseNumRow16().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getDiseaseNumRow17()) ? tunnelTechnicalStatus.getDiseaseNumRow17().stripTrailingZeros().toPlainString() : "");

            // 面积
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getAreaRow1()) ? tunnelTechnicalStatus.getAreaRow1().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getAreaRow2()) ? tunnelTechnicalStatus.getAreaRow2().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getAreaRow3()) ? tunnelTechnicalStatus.getAreaRow3().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getAreaRow4()) ? tunnelTechnicalStatus.getAreaRow4().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getAreaRow5()) ? tunnelTechnicalStatus.getAreaRow5().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getAreaRow6()) ? tunnelTechnicalStatus.getAreaRow6().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getAreaRow7()) ? tunnelTechnicalStatus.getAreaRow7().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getAreaRow8()) ? tunnelTechnicalStatus.getAreaRow8().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getAreaRow9()) ? tunnelTechnicalStatus.getAreaRow9().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getAreaRow10()) ? tunnelTechnicalStatus.getAreaRow10().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getAreaRow11()) ? tunnelTechnicalStatus.getAreaRow11().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getAreaRow12()) ? tunnelTechnicalStatus.getAreaRow12().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getAreaRow13()) ? tunnelTechnicalStatus.getAreaRow13().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getAreaRow14()) ? tunnelTechnicalStatus.getAreaRow14().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getAreaRow15()) ? tunnelTechnicalStatus.getAreaRow15().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getAreaRow16()) ? tunnelTechnicalStatus.getAreaRow16().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getAreaRow17()) ? tunnelTechnicalStatus.getAreaRow17().stripTrailingZeros().toPlainString() : "");

            // 长度
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getLengthRow1()) ? tunnelTechnicalStatus.getLengthRow1().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getLengthRow2()) ? tunnelTechnicalStatus.getLengthRow2().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getLengthRow3()) ? tunnelTechnicalStatus.getLengthRow3().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getLengthRow4()) ? tunnelTechnicalStatus.getLengthRow4().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getLengthRow5()) ? tunnelTechnicalStatus.getLengthRow5().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getLengthRow6()) ? tunnelTechnicalStatus.getLengthRow6().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getLengthRow7()) ? tunnelTechnicalStatus.getLengthRow7().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getLengthRow8()) ? tunnelTechnicalStatus.getLengthRow8().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getLengthRow9()) ? tunnelTechnicalStatus.getLengthRow9().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getLengthRow10()) ? tunnelTechnicalStatus.getLengthRow10().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getLengthRow11()) ? tunnelTechnicalStatus.getLengthRow11().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getLengthRow12()) ? tunnelTechnicalStatus.getLengthRow12().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getLengthRow13()) ? tunnelTechnicalStatus.getLengthRow13().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getLengthRow14()) ? tunnelTechnicalStatus.getLengthRow14().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getLengthRow15()) ? tunnelTechnicalStatus.getLengthRow15().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getLengthRow16()) ? tunnelTechnicalStatus.getLengthRow16().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getLengthRow17()) ? tunnelTechnicalStatus.getLengthRow17().stripTrailingZeros().toPlainString() : "");

            // 宽度
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getWidthRow1()) ? tunnelTechnicalStatus.getWidthRow1().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getWidthRow2()) ? tunnelTechnicalStatus.getWidthRow2().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getWidthRow3()) ? tunnelTechnicalStatus.getWidthRow3().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getWidthRow4()) ? tunnelTechnicalStatus.getWidthRow4().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getWidthRow5()) ? tunnelTechnicalStatus.getWidthRow5().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getWidthRow6()) ? tunnelTechnicalStatus.getWidthRow6().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getWidthRow7()) ? tunnelTechnicalStatus.getWidthRow7().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getWidthRow8()) ? tunnelTechnicalStatus.getWidthRow8().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getWidthRow9()) ? tunnelTechnicalStatus.getWidthRow9().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getWidthRow10()) ? tunnelTechnicalStatus.getWidthRow10().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getWidthRow11()) ? tunnelTechnicalStatus.getWidthRow11().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getWidthRow12()) ? tunnelTechnicalStatus.getWidthRow12().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getWidthRow13()) ? tunnelTechnicalStatus.getWidthRow13().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getWidthRow14()) ? tunnelTechnicalStatus.getWidthRow14().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getWidthRow15()) ? tunnelTechnicalStatus.getWidthRow15().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getWidthRow16()) ? tunnelTechnicalStatus.getWidthRow16().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getWidthRow17()) ? tunnelTechnicalStatus.getWidthRow17().stripTrailingZeros().toPlainString() : "");

            // 照片编号
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPhotoCodeRow1()) ? tunnelTechnicalStatus.getPhotoCodeRow1() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPhotoCodeRow2()) ? tunnelTechnicalStatus.getPhotoCodeRow2() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPhotoCodeRow3()) ? tunnelTechnicalStatus.getPhotoCodeRow3() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPhotoCodeRow4()) ? tunnelTechnicalStatus.getPhotoCodeRow4() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPhotoCodeRow5()) ? tunnelTechnicalStatus.getPhotoCodeRow5() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPhotoCodeRow6()) ? tunnelTechnicalStatus.getPhotoCodeRow6() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPhotoCodeRow7()) ? tunnelTechnicalStatus.getPhotoCodeRow7() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPhotoCodeRow8()) ? tunnelTechnicalStatus.getPhotoCodeRow8() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPhotoCodeRow9()) ? tunnelTechnicalStatus.getPhotoCodeRow9() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPhotoCodeRow10()) ? tunnelTechnicalStatus.getPhotoCodeRow10() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPhotoCodeRow11()) ? tunnelTechnicalStatus.getPhotoCodeRow11() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPhotoCodeRow12()) ? tunnelTechnicalStatus.getPhotoCodeRow12() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPhotoCodeRow13()) ? tunnelTechnicalStatus.getPhotoCodeRow13() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPhotoCodeRow14()) ? tunnelTechnicalStatus.getPhotoCodeRow14() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPhotoCodeRow15()) ? tunnelTechnicalStatus.getPhotoCodeRow15() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPhotoCodeRow16()) ? tunnelTechnicalStatus.getPhotoCodeRow16() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getPhotoCodeRow17()) ? tunnelTechnicalStatus.getPhotoCodeRow17() : "");

            // 图片编号
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getImgCodeRow1()) ? tunnelTechnicalStatus.getImgCodeRow1() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getImgCodeRow2()) ? tunnelTechnicalStatus.getImgCodeRow2() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getImgCodeRow3()) ? tunnelTechnicalStatus.getImgCodeRow3() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getImgCodeRow4()) ? tunnelTechnicalStatus.getImgCodeRow4() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getImgCodeRow5()) ? tunnelTechnicalStatus.getImgCodeRow5() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getImgCodeRow6()) ? tunnelTechnicalStatus.getImgCodeRow6() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getImgCodeRow7()) ? tunnelTechnicalStatus.getImgCodeRow7() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getImgCodeRow8()) ? tunnelTechnicalStatus.getImgCodeRow8() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getImgCodeRow9()) ? tunnelTechnicalStatus.getImgCodeRow9() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getImgCodeRow10()) ? tunnelTechnicalStatus.getImgCodeRow10() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getImgCodeRow11()) ? tunnelTechnicalStatus.getImgCodeRow11() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getImgCodeRow12()) ? tunnelTechnicalStatus.getImgCodeRow12() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getImgCodeRow13()) ? tunnelTechnicalStatus.getImgCodeRow13() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getImgCodeRow14()) ? tunnelTechnicalStatus.getImgCodeRow14() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getImgCodeRow15()) ? tunnelTechnicalStatus.getImgCodeRow15() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getImgCodeRow16()) ? tunnelTechnicalStatus.getImgCodeRow16() : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getImgCodeRow17()) ? tunnelTechnicalStatus.getImgCodeRow17() : "");

            // 检测人
            Map<Integer, List<byte[]>> dataMap = detectUserService.getSignData(tunnelTechnicalStatus.getId());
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
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getRecordDate()) ? simpleDateFormat.format(tunnelTechnicalStatus.getRecordDate()) : "");
            // 记录人
            if(CollectionUtil.isNotEmpty(recordUserService.getSignData(tunnelTechnicalStatus.getId())))
            {
                List<byte[]> recordImages = new ArrayList<>(recordUserService.getSignData(tunnelTechnicalStatus.getId()));
                stringList.add(recordImages);
            }
            else
            {
                stringList.add("");
            }
            // 复核人
            if(CollectionUtil.isNotEmpty(reviewUserService.getSignData(tunnelTechnicalStatus.getId())))
            {
                List<byte[]> reviewImages = new ArrayList<>(reviewUserService.getSignData(tunnelTechnicalStatus.getId()));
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
