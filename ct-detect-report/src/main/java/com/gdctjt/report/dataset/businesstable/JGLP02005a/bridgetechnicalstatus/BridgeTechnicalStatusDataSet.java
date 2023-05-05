package com.gdctjt.report.dataset.businesstable.JGLP02005a.bridgetechnicalstatus;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.convert.Convert;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import com.gdctjt.feign.backstage.user.IUserFeign;
import com.gdctjt.report.core.entity.BaseDataSet;
import com.gdctjt.report.testdetect.businesstable.JGLP02005a.bridgetechnicalstatus.BridgeTechnicalStatus;
import com.gdctjt.report.testdetect.businesstable.JGLP02005a.bridgetechnicalstatus.IBridgeTechnicalStatusService;
import com.gdctjt.report.testdetect.businesstable.detectuser.IDetectUserService;
import com.gdctjt.report.testdetect.businesstable.recordreview.IRecordReviewService;
import com.gdctjt.report.testdetect.businesstable.recordreview.RecordReview;
import com.gdctjt.report.testdetect.businesstable.recorduser.IRecordUserService;
import com.gdctjt.report.testdetect.businesstable.recorduser.RecordUser;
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
 * JGLP02005a桥梁技术状况试验检测记录表
 * @author houxiaohui
 * @date 2022/6/23 16:39
 */
public class BridgeTechnicalStatusDataSet extends BaseDataSet implements IDataSetFactory
{
    String[] arrTitle = {
            "第几页","总页数","表编号","检测单位","记录编号","桥梁名称","路线名称","任务编号",
            "仪器名称及编号","检测环境","检测依据","检测日期","跨径组合","结构形式",
            "部件名称第1行","部件名称第2行","部件名称第3行","部件名称第4行","部件名称第5行","部件名称第6行","部件名称第7行",
            "数量第1行","数量第2行","数量第3行","数量第4行","数量第5行","数量第6行","数量第7行","数量第8行","数量第9行",
            "数量第10行","数量第11行","数量第12行","数量第13行","数量第14行","数量第15行","数量第16行","数量第17行",
            "数量第18行","数量第19行","数量第20行","检测人1","检测人2","检测人3","记录日期","记录","复核"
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
        Integer employeeNumber1 = Convert.toInt(getParamValue(context, "employeeNumber"));

        ApplicationContext applicationContext = WebApplicationContextUtils
                .getRequiredWebApplicationContext(context.getApplication());
        IBridgeTechnicalStatusService bridgeTechnicalStatusService = applicationContext.getBean(IBridgeTechnicalStatusService.class);
        BridgeTechnicalStatus bridgeTechnicalStatus = bridgeTechnicalStatusService.findTopById(id);
        IRecordReviewService recordReviewService = applicationContext.getBean(IRecordReviewService.class);
        RecordReview recordReview = recordReviewService.getOne(bridgeTechnicalStatus.getRecordReviewId());
        IRecordUserService recordUserService = applicationContext.getBean(IRecordUserService.class);
        IReviewUserService reviewUserService = applicationContext.getBean(IReviewUserService.class);
        IDetectUserService detectUserService = applicationContext.getBean(IDetectUserService.class);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        RecordUser recordUser  = recordUserService.getRecordUser(id);
        IUserFeign userFeign = applicationContext.getBean(IUserFeign.class);
        String employeeNumber ="";
        if(Util.blank.isNotBlank(recordUser))
        {
            RestResult<String> restResult = userFeign.getEmployeeNumber(recordUser.getUserId());
            employeeNumber = restResult.getData();
        }
        if (Util.blank.isNotBlank(bridgeTechnicalStatus))
        {

            // 第几页
            stringList.add(Util.blank.isNotBlank(bridgeTechnicalStatus.getPageNo()) ? bridgeTechnicalStatus.getPageNo() : "");
            // 总页数
            stringList.add(Util.blank.isNotBlank(bridgeTechnicalStatus.getTotalPage()) ? bridgeTechnicalStatus.getTotalPage() : "");
            // 表编号
            stringList.add(Util.blank.isNotBlank(recordReview.getRecordCode()) ? recordReview.getRecordCode() : "");
            // 检测单位
            stringList.add(Util.blank.isNotBlank(bridgeTechnicalStatus.getDeptName()) ? bridgeTechnicalStatus.getDeptName() : "");
            // 记录编号
            String recordCode = "";
            if(CollectionUtil.isNotEmpty(recordUserService.getSignData(bridgeTechnicalStatus.getId())) && Util.blank.isNotBlank(bridgeTechnicalStatus.getRecordDate()))
            {
                SimpleDateFormat sf = new SimpleDateFormat("yyyyMMdd");
                Format formatCount = new DecimalFormat("000");
                if(recordReview.getRecordCode().length()>=9)
                {
                    recordCode = recordReview.getRecordCode().substring(0, 9) +"-"+ sf.format(bridgeTechnicalStatus.getRecordDate())+"-"+employeeNumber+formatCount.format(bridgeTechnicalStatus.getPageNo());
                }
                else
                {
                    recordCode = recordReview.getRecordCode() +"-"+ sf.format(bridgeTechnicalStatus.getRecordDate())+"-"+employeeNumber+formatCount.format(bridgeTechnicalStatus.getPageNo());
                }
            }
            stringList.add(Util.blank.isNotBlank(recordCode) ? recordCode : "");
            //stringList.add(Util.blank.isNotBlank(bridgeTechnicalStatus.getRecordCode()) ? bridgeTechnicalStatus.getRecordCode() : "");
            // 桥梁名称
            stringList.add(Util.blank.isNotBlank(bridgeTechnicalStatus.getBridgeName()) ? bridgeTechnicalStatus.getBridgeName() : "");
            // 路线名称
            stringList.add(Util.blank.isNotBlank(bridgeTechnicalStatus.getLineName()) ? bridgeTechnicalStatus.getLineName() : "");
            // 委托/任务编号
            stringList.add(Util.blank.isNotBlank(bridgeTechnicalStatus.getTaskCode()) ? bridgeTechnicalStatus.getTaskCode() : "");
            // 仪器名称及编号
            stringList.add(Util.blank.isNotBlank(bridgeTechnicalStatus.getInstrumentCode()) ? bridgeTechnicalStatus.getInstrumentCode() : "");
            // 检测环境
            stringList.add(Util.blank.isNotBlank(bridgeTechnicalStatus.getDetectInstrument()) ? bridgeTechnicalStatus.getDetectInstrument() : "");
            // 检测依据
            stringList.add(Util.blank.isNotBlank(bridgeTechnicalStatus.getDetectBasis()) ? bridgeTechnicalStatus.getDetectBasis() : "");
            // 检测日期
            stringList.add(Util.blank.isNotBlank(bridgeTechnicalStatus.getDetectDate()) ? simpleDateFormat.format(bridgeTechnicalStatus.getDetectDate()) : "");
            // 跨径组合
            stringList.add(Util.blank.isNotBlank(bridgeTechnicalStatus.getSpanCombination()) ? bridgeTechnicalStatus.getSpanCombination() : "");
            // 结构形式
            stringList.add(Util.blank.isNotBlank(bridgeTechnicalStatus.getStructuralStyle()) ? bridgeTechnicalStatus.getStructuralStyle() : "");

            // 部件名称
            stringList.add(Util.blank.isNotBlank(bridgeTechnicalStatus.getPartNameRow1()) ? bridgeTechnicalStatus.getPartNameRow1() : "");
            stringList.add(Util.blank.isNotBlank(bridgeTechnicalStatus.getPartNameRow2()) ? bridgeTechnicalStatus.getPartNameRow2() : "");
            stringList.add(Util.blank.isNotBlank(bridgeTechnicalStatus.getPartNameRow3()) ? bridgeTechnicalStatus.getPartNameRow3() : "");
            stringList.add(Util.blank.isNotBlank(bridgeTechnicalStatus.getPartNameRow4()) ? bridgeTechnicalStatus.getPartNameRow4() : "");
            stringList.add(Util.blank.isNotBlank(bridgeTechnicalStatus.getPartNameRow5()) ? bridgeTechnicalStatus.getPartNameRow5() : "");
            stringList.add(Util.blank.isNotBlank(bridgeTechnicalStatus.getPartNameRow6()) ? bridgeTechnicalStatus.getPartNameRow6() : "");
            stringList.add(Util.blank.isNotBlank(bridgeTechnicalStatus.getPartNameRow7()) ? bridgeTechnicalStatus.getPartNameRow7() : "");

            // 数量
            stringList.add(Util.blank.isNotBlank(bridgeTechnicalStatus.getNumRow1()) ? bridgeTechnicalStatus.getNumRow1().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(bridgeTechnicalStatus.getNumRow2()) ? bridgeTechnicalStatus.getNumRow2().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(bridgeTechnicalStatus.getNumRow3()) ? bridgeTechnicalStatus.getNumRow3().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(bridgeTechnicalStatus.getNumRow4()) ? bridgeTechnicalStatus.getNumRow4().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(bridgeTechnicalStatus.getNumRow5()) ? bridgeTechnicalStatus.getNumRow5().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(bridgeTechnicalStatus.getNumRow6()) ? bridgeTechnicalStatus.getNumRow6().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(bridgeTechnicalStatus.getNumRow7()) ? bridgeTechnicalStatus.getNumRow7().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(bridgeTechnicalStatus.getNumRow8()) ? bridgeTechnicalStatus.getNumRow8().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(bridgeTechnicalStatus.getNumRow9()) ? bridgeTechnicalStatus.getNumRow9().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(bridgeTechnicalStatus.getNumRow10()) ? bridgeTechnicalStatus.getNumRow10().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(bridgeTechnicalStatus.getNumRow11()) ? bridgeTechnicalStatus.getNumRow11().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(bridgeTechnicalStatus.getNumRow12()) ? bridgeTechnicalStatus.getNumRow12().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(bridgeTechnicalStatus.getNumRow13()) ? bridgeTechnicalStatus.getNumRow13().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(bridgeTechnicalStatus.getNumRow14()) ? bridgeTechnicalStatus.getNumRow14().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(bridgeTechnicalStatus.getNumRow15()) ? bridgeTechnicalStatus.getNumRow15().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(bridgeTechnicalStatus.getNumRow16()) ? bridgeTechnicalStatus.getNumRow16().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(bridgeTechnicalStatus.getNumRow17()) ? bridgeTechnicalStatus.getNumRow17().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(bridgeTechnicalStatus.getNumRow18()) ? bridgeTechnicalStatus.getNumRow18().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(bridgeTechnicalStatus.getNumRow19()) ? bridgeTechnicalStatus.getNumRow19().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(bridgeTechnicalStatus.getNumRow20()) ? bridgeTechnicalStatus.getNumRow20().stripTrailingZeros().toPlainString() : "");

            // 检测人
            Map<Integer, List<byte[]>> dataMap = detectUserService.getSignData(bridgeTechnicalStatus.getId());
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
            stringList.add(Util.blank.isNotBlank(bridgeTechnicalStatus.getRecordDate()) ? simpleDateFormat.format(bridgeTechnicalStatus.getRecordDate()) : "");

            // 记录人
            if(CollectionUtil.isNotEmpty(recordUserService.getSignData(bridgeTechnicalStatus.getId())))
            {
                List<byte[]> recordImages = new ArrayList<>(recordUserService.getSignData(bridgeTechnicalStatus.getId()));
                stringList.add(recordImages);
            }
            else
            {
                stringList.add("");
            }
            // 复核人
            if(CollectionUtil.isNotEmpty(reviewUserService.getSignData(bridgeTechnicalStatus.getId())))
            {
                List<byte[]> reviewImages = new ArrayList<>(reviewUserService.getSignData(bridgeTechnicalStatus.getId()));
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
