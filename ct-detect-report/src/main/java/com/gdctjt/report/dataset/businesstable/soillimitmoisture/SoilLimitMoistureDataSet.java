package com.gdctjt.report.dataset.businesstable.soillimitmoisture;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.convert.Convert;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import com.gdctjt.feign.backstage.user.IUserFeign;
import com.gdctjt.report.core.entity.BaseDataSet;
import com.gdctjt.report.testdetect.businesstable.detectuser.IDetectUserService;
import com.gdctjt.report.testdetect.businesstable.recordreview.IRecordReviewService;
import com.gdctjt.report.testdetect.businesstable.recordreview.RecordReview;
import com.gdctjt.report.testdetect.businesstable.recorduser.IRecordUserService;
import com.gdctjt.report.testdetect.businesstable.recorduser.RecordUser;
import com.gdctjt.report.testdetect.businesstable.reviewUser.IReviewUserService;
import com.gdctjt.report.testdetect.businesstable.soillimitmoisture.ISoilLimitMoistureService;
import com.gdctjt.report.testdetect.businesstable.soillimitmoisture.SoilLimitMoisture;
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
 * JGLQ01005a土的界限含水率试验检测表（液塑限联合测定仪法）数据集
 * @author houxiaohui
 * @date 2022/6/23 13:57
 */
public class SoilLimitMoistureDataSet extends BaseDataSet implements IDataSetFactory
{
    String[] arrTitle = {
            "第几页","总页数","表编号","检测单位","记录编号","工程名称","工程部位","样品信息",
            "盲样编号","试验日期","试验条件","检测依据","判定依据","主要仪器编号",
            "第一次试验h1_1","第一次试验h1_2","第一次试验h1_3","第二次试验h1_1","第二次试验h1_2","第二次试验h1_3",
            "第一次试验h2_1","第一次试验h2_2","第一次试验h2_3", "第二次试验h2_1","第二次试验h2_2","第二次试验h2_3",
            "第一次试验平均值h1_h2_1","第一次试验平均值h1_h2_2","第一次试验平均值h1_h2_3",
            "第二次试验平均值h1_h2_1","第二次试验平均值h1_h2_2","第二次试验平均值h1_h2_3",
            "第一次试验盒号1","第一次试验盒号2","第一次试验盒号3","第一次试验盒号4","第一次试验盒号5","第一次试验盒号6",
            "第二次试验盒号1","第二次试验盒号2","第二次试验盒号3","第二次试验盒号4","第二次试验盒号5","第二次试验盒号6",
            "第一次试验盒质量1","第一次试验盒质量2","第一次试验盒质量3","第一次试验盒质量4","第一次试验盒质量5","第一次试验盒质量6",
            "第二次试验盒质量1","第二次试验盒质量2","第二次试验盒质量3","第二次试验盒质量4","第二次试验盒质量5","第二次试验盒质量6",
            "第一次试验盒湿土质量1","第一次试验盒湿土质量2","第一次试验盒湿土质量3","第一次试验盒湿土质量4","第一次试验盒湿土质量5","第一次试验盒湿土质量6",
            "第二次试验盒湿土质量1","第二次试验盒湿土质量2","第二次试验盒湿土质量3","第二次试验盒湿土质量4","第二次试验盒湿土质量5","第二次试验盒湿土质量6",
            "第一次试验盒干土质量1","第一次试验盒干土质量2","第一次试验盒干土质量3","第一次试验盒干土质量4","第一次试验盒干土质量5","第一次试验盒干土质量6",
            "第二次试验盒干土质量1","第二次试验盒干土质量2","第二次试验盒干土质量3","第二次试验盒干土质量4","第二次试验盒干土质量5","第二次试验盒干土质量6",
            "第一次试验水份质量1","第一次试验水份质量2","第一次试验水份质量3","第一次试验水份质量4","第一次试验水份质量5","第一次试验水份质量6",
            "第二次试验水份质量1","第二次试验水份质量2","第二次试验水份质量3","第二次试验水份质量4","第二次试验水份质量5","第二次试验水份质量6",
            "第一次试验干土质量1","第一次试验干土质量2","第一次试验干土质量3","第一次试验干土质量4","第一次试验干土质量5","第一次试验干土质量6",
            "第二次试验干土质量1","第二次试验干土质量2","第二次试验干土质量3","第二次试验干土质量4","第二次试验干土质量5","第二次试验干土质量6",
            "第一次试验含水率1","第一次试验含水率2","第一次试验含水率3","第一次试验含水率4","第一次试验含水率5","第一次试验含水率6",
            "第二次试验含水率1","第二次试验含水率2","第二次试验含水率3","第二次试验含水率4","第二次试验含水率5","第二次试验含水率6",
            "第一次试验平均含水率1","第一次试验平均含水率2","第一次试验平均含水率3",
            "第二次试验平均含水率1","第二次试验平均含水率2","第二次试验平均含水率3",
            "第一次试验液限","第二次试验液限",
            "第一次试验塑限","第二次试验塑限",
            "第一次试验塑性指数","第二次试验塑性指数",
            "备注","检测人1","检测人2","检测人3","检测日期","记录","复核"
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
        ISoilLimitMoistureService soilLimitMoistureService = applicationContext.getBean(ISoilLimitMoistureService.class);
        SoilLimitMoisture soilLimitMoisture = soilLimitMoistureService.findTopById(id);
        IRecordReviewService recordReviewService = applicationContext.getBean(IRecordReviewService.class);
        RecordReview recordReview = recordReviewService.getOne(soilLimitMoisture.getRecordReviewId());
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
        if (Util.blank.isNotBlank(soilLimitMoisture))
        {
            // 页数
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getPageNo()) ? String.valueOf(soilLimitMoisture.getPageNo()) : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getTotalPage()) ? String.valueOf(soilLimitMoisture.getTotalPage()) : "");
            // 表编号
            stringList.add(Util.blank.isNotBlank(recordReview.getRecordCode()) ? recordReview.getRecordCode() : "");
            // 检测单位
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getDeptName()) ? soilLimitMoisture.getDeptName() : "");
            // 记录编号
            String recordCode = "";
            if(CollectionUtil.isNotEmpty(recordUserService.getSignData(soilLimitMoisture.getId())) && Util.blank.isNotBlank(soilLimitMoisture.getRecordDate()))
            {
                SimpleDateFormat sf = new SimpleDateFormat("yyyyMMdd");
                Format formatCount = new DecimalFormat("000");
                if(recordReview.getRecordCode().length()>=9)
                {
                    recordCode = recordReview.getRecordCode().substring(0, 9) +"-"+ sf.format(soilLimitMoisture.getRecordDate())+"-"+employeeNumber+formatCount.format(soilLimitMoisture.getPageNo());
                }
                else
                {
                    recordCode = recordReview.getRecordCode() +"-"+ sf.format(soilLimitMoisture.getRecordDate())+"-"+employeeNumber+formatCount.format(soilLimitMoisture.getPageNo());
                }
            }
            stringList.add(Util.blank.isNotBlank(recordCode) ? recordCode : "");
            //stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getRecordCode()) ? soilLimitMoisture.getRecordCode() : "");
            // 工程名称
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getProjectName()) ? soilLimitMoisture.getProjectName() : "");
            // 工程部位
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getProjectPart()) ? soilLimitMoisture.getProjectPart() : "");
            // 样品信息
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getSampleInfo()) ? soilLimitMoisture.getSampleInfo() : "");

            // 盲样编号
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBlindSampleCode()) ? soilLimitMoisture.getBlindSampleCode() : "");
            // 试验日期
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getDetectDate()) ? simpleDateFormat.format(soilLimitMoisture.getDetectDate()) : "");
            // 试验条件
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getTestCondition()) ? soilLimitMoisture.getTestCondition() : "");
            // 检测依据
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getDetectBasis()) ? soilLimitMoisture.getDetectBasis() : "");
            // 判定依据
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getJudgeBasis()) ? soilLimitMoisture.getJudgeBasis() : "");
            // 主要仪器编号
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getEquipmentNo()) ? soilLimitMoisture.getEquipmentNo() : "");

            // 第一次试验h1
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getDeepH1First1()) ? soilLimitMoisture.getDeepH1First1().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getDeepH1First2()) ? soilLimitMoisture.getDeepH1First2().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getDeepH1First3()) ? soilLimitMoisture.getDeepH1First3().stripTrailingZeros().toPlainString() : "");
            // 第二次试验h1
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getDeepH1Second1()) ? soilLimitMoisture.getDeepH1Second1().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getDeepH1Second2()) ? soilLimitMoisture.getDeepH1Second2().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getDeepH1Second3()) ? soilLimitMoisture.getDeepH1Second3().stripTrailingZeros().toPlainString() : "");

            // 第一次试验h2
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getDeepH2First1()) ? soilLimitMoisture.getDeepH2First1().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getDeepH2First2()) ? soilLimitMoisture.getDeepH2First2().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getDeepH2First3()) ? soilLimitMoisture.getDeepH2First3().stripTrailingZeros().toPlainString() : "");
            // 第二次试验h2
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getDeepH2Second1()) ? soilLimitMoisture.getDeepH2Second1().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getDeepH2Second2()) ? soilLimitMoisture.getDeepH2Second2().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getDeepH2Second3()) ? soilLimitMoisture.getDeepH2Second3().stripTrailingZeros().toPlainString() : "");

            // 第一次试验平均值h1_h2
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getDeepAvgFirst1()) ? soilLimitMoisture.getDeepAvgFirst1().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getDeepAvgFirst2()) ? soilLimitMoisture.getDeepAvgFirst2().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getDeepAvgFirst3()) ? soilLimitMoisture.getDeepAvgFirst3().stripTrailingZeros().toPlainString() : "");
            // 第二次试验平均值h1_h2
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getDeepAvgSecond1()) ? soilLimitMoisture.getDeepAvgSecond1().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getDeepAvgSecond2()) ? soilLimitMoisture.getDeepAvgSecond2().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getDeepAvgSecond3()) ? soilLimitMoisture.getDeepAvgSecond3().stripTrailingZeros().toPlainString() : "");

            // 第一次试验盒号
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxNumberFirst1()) ? soilLimitMoisture.getBoxNumberFirst1() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxNumberFirst2()) ? soilLimitMoisture.getBoxNumberFirst2() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxNumberFirst3()) ? soilLimitMoisture.getBoxNumberFirst3() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxNumberFirst4()) ? soilLimitMoisture.getBoxNumberFirst4() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxNumberFirst5()) ? soilLimitMoisture.getBoxNumberFirst5() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxNumberFirst6()) ? soilLimitMoisture.getBoxNumberFirst6() : "");
            // 第二次试验盒号
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxNumberSecond1()) ? soilLimitMoisture.getBoxNumberSecond1() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxNumberSecond2()) ? soilLimitMoisture.getBoxNumberSecond2() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxNumberSecond3()) ? soilLimitMoisture.getBoxNumberSecond3() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxNumberSecond4()) ? soilLimitMoisture.getBoxNumberSecond4() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxNumberSecond5()) ? soilLimitMoisture.getBoxNumberSecond5() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxNumberSecond6()) ? soilLimitMoisture.getBoxNumberSecond6() : "");

            // 第一次试验盒质量
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxQualityFirst1()) ? soilLimitMoisture.getBoxQualityFirst1().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxQualityFirst2()) ? soilLimitMoisture.getBoxQualityFirst2().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxQualityFirst3()) ? soilLimitMoisture.getBoxQualityFirst3().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxQualityFirst4()) ? soilLimitMoisture.getBoxQualityFirst4().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxQualityFirst5()) ? soilLimitMoisture.getBoxQualityFirst5().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxQualityFirst6()) ? soilLimitMoisture.getBoxQualityFirst6().stripTrailingZeros().toPlainString() : "");
            // 第二次试验盒质量
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxQualitySecond1()) ? soilLimitMoisture.getBoxQualitySecond1().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxQualitySecond2()) ? soilLimitMoisture.getBoxQualitySecond2().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxQualitySecond3()) ? soilLimitMoisture.getBoxQualitySecond3().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxQualitySecond4()) ? soilLimitMoisture.getBoxQualitySecond4().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxQualitySecond5()) ? soilLimitMoisture.getBoxQualitySecond5().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxQualitySecond6()) ? soilLimitMoisture.getBoxQualitySecond6().stripTrailingZeros().toPlainString() : "");

            // 第一次试验盒湿土质量
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxWetSoilQualityFirst1()) ? soilLimitMoisture.getBoxWetSoilQualityFirst1().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxWetSoilQualityFirst2()) ? soilLimitMoisture.getBoxWetSoilQualityFirst2().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxWetSoilQualityFirst3()) ? soilLimitMoisture.getBoxWetSoilQualityFirst3().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxWetSoilQualityFirst4()) ? soilLimitMoisture.getBoxWetSoilQualityFirst4().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxWetSoilQualityFirst5()) ? soilLimitMoisture.getBoxWetSoilQualityFirst5().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxWetSoilQualityFirst6()) ? soilLimitMoisture.getBoxWetSoilQualityFirst6().stripTrailingZeros().toPlainString() : "");
            // 第二次试验盒湿土质量
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxWetSoilQualitySecond1()) ? soilLimitMoisture.getBoxWetSoilQualitySecond1().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxWetSoilQualitySecond2()) ? soilLimitMoisture.getBoxWetSoilQualitySecond2().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxWetSoilQualitySecond3()) ? soilLimitMoisture.getBoxWetSoilQualitySecond3().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxWetSoilQualitySecond4()) ? soilLimitMoisture.getBoxWetSoilQualitySecond4().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxWetSoilQualitySecond5()) ? soilLimitMoisture.getBoxWetSoilQualitySecond5().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxWetSoilQualitySecond6()) ? soilLimitMoisture.getBoxWetSoilQualitySecond6().stripTrailingZeros().toPlainString() : "");

            // 第一次试验盒干土质量
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxGrySoilQualityFirst1()) ? soilLimitMoisture.getBoxGrySoilQualityFirst1().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxGrySoilQualityFirst2()) ? soilLimitMoisture.getBoxGrySoilQualityFirst2().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxGrySoilQualityFirst3()) ? soilLimitMoisture.getBoxGrySoilQualityFirst3().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxGrySoilQualityFirst4()) ? soilLimitMoisture.getBoxGrySoilQualityFirst4().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxGrySoilQualityFirst5()) ? soilLimitMoisture.getBoxGrySoilQualityFirst5().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxGrySoilQualityFirst6()) ? soilLimitMoisture.getBoxGrySoilQualityFirst6().stripTrailingZeros().toPlainString() : "");
            // 第二次试验盒干土质量
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxGrySoilQualitySecond1()) ? soilLimitMoisture.getBoxGrySoilQualitySecond1().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxGrySoilQualitySecond2()) ? soilLimitMoisture.getBoxGrySoilQualitySecond2().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxGrySoilQualitySecond3()) ? soilLimitMoisture.getBoxGrySoilQualitySecond3().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxGrySoilQualitySecond4()) ? soilLimitMoisture.getBoxGrySoilQualitySecond4().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxGrySoilQualitySecond5()) ? soilLimitMoisture.getBoxGrySoilQualitySecond5().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getBoxGrySoilQualitySecond6()) ? soilLimitMoisture.getBoxGrySoilQualitySecond6().stripTrailingZeros().toPlainString() : "");

            // 第一次试验水份质量
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getWaterQualityFirst1()) ? soilLimitMoisture.getWaterQualityFirst1().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getWaterQualityFirst2()) ? soilLimitMoisture.getWaterQualityFirst2().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getWaterQualityFirst3()) ? soilLimitMoisture.getWaterQualityFirst3().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getWaterQualityFirst4()) ? soilLimitMoisture.getWaterQualityFirst4().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getWaterQualityFirst5()) ? soilLimitMoisture.getWaterQualityFirst5().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getWaterQualityFirst6()) ? soilLimitMoisture.getWaterQualityFirst6().stripTrailingZeros().toPlainString() : "");
            // 第二次试验水份质量
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getWaterQualitySecond1()) ? soilLimitMoisture.getWaterQualitySecond1().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getWaterQualitySecond2()) ? soilLimitMoisture.getWaterQualitySecond2().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getWaterQualitySecond3()) ? soilLimitMoisture.getWaterQualitySecond3().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getWaterQualitySecond4()) ? soilLimitMoisture.getWaterQualitySecond4().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getWaterQualitySecond5()) ? soilLimitMoisture.getWaterQualitySecond5().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getWaterQualitySecond6()) ? soilLimitMoisture.getWaterQualitySecond6().stripTrailingZeros().toPlainString() : "");

            // 第一次试验干土质量
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getSoilQualityFirst1()) ? soilLimitMoisture.getSoilQualityFirst1().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getSoilQualityFirst2()) ? soilLimitMoisture.getSoilQualityFirst2().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getSoilQualityFirst3()) ? soilLimitMoisture.getSoilQualityFirst3().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getSoilQualityFirst4()) ? soilLimitMoisture.getSoilQualityFirst4().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getSoilQualityFirst5()) ? soilLimitMoisture.getSoilQualityFirst5().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getSoilQualityFirst6()) ? soilLimitMoisture.getSoilQualityFirst6().stripTrailingZeros().toPlainString() : "");
            // 第二次试验干土质量
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getSoilQualitySecond1()) ? soilLimitMoisture.getSoilQualitySecond1().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getSoilQualitySecond2()) ? soilLimitMoisture.getSoilQualitySecond2().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getSoilQualitySecond3()) ? soilLimitMoisture.getSoilQualitySecond3().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getSoilQualitySecond4()) ? soilLimitMoisture.getSoilQualitySecond4().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getSoilQualitySecond5()) ? soilLimitMoisture.getSoilQualitySecond5().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getSoilQualitySecond6()) ? soilLimitMoisture.getSoilQualitySecond6().stripTrailingZeros().toPlainString() : "");

            // 第一次试验含水率
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getWaterRateFirst1()) ? soilLimitMoisture.getWaterRateFirst1().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getWaterRateFirst2()) ? soilLimitMoisture.getWaterRateFirst2().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getWaterRateFirst3()) ? soilLimitMoisture.getWaterRateFirst3().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getWaterRateFirst4()) ? soilLimitMoisture.getWaterRateFirst4().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getWaterRateFirst5()) ? soilLimitMoisture.getWaterRateFirst5().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getWaterRateFirst6()) ? soilLimitMoisture.getWaterRateFirst6().stripTrailingZeros().toPlainString() : "");
            // 第二次试验含水率
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getWaterRateSecond1()) ? soilLimitMoisture.getWaterRateSecond1().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getWaterRateSecond2()) ? soilLimitMoisture.getWaterRateSecond2().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getWaterRateSecond3()) ? soilLimitMoisture.getWaterRateSecond3().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getWaterRateSecond4()) ? soilLimitMoisture.getWaterRateSecond4().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getWaterRateSecond5()) ? soilLimitMoisture.getWaterRateSecond5().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getWaterRateSecond6()) ? soilLimitMoisture.getWaterRateSecond6().stripTrailingZeros().toPlainString() : "");

            // 第一次试验平均含水率
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getWaterRateAvgFirst1()) ? soilLimitMoisture.getWaterRateAvgFirst1().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getWaterRateAvgFirst2()) ? soilLimitMoisture.getWaterRateAvgFirst2().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getWaterRateAvgFirst3()) ? soilLimitMoisture.getWaterRateAvgFirst3().stripTrailingZeros().toPlainString() : "");
            // 第二次试验平均含水率
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getWaterRateAvgSecond1()) ? soilLimitMoisture.getWaterRateAvgSecond1().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getWaterRateAvgSecond2()) ? soilLimitMoisture.getWaterRateAvgSecond2().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getWaterRateAvgSecond3()) ? soilLimitMoisture.getWaterRateAvgSecond3().stripTrailingZeros().toPlainString() : "");

            // 第一次试验液限
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getLiquidLimitFirst()) ? soilLimitMoisture.getLiquidLimitFirst().stripTrailingZeros().toPlainString() : "");
            // 第二次试验液限
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getLiquidLimitSecond()) ? soilLimitMoisture.getLiquidLimitSecond().stripTrailingZeros().toPlainString() : "");

            // 第一次试验塑限
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getPlasticLimitFirst()) ? soilLimitMoisture.getPlasticLimitFirst().stripTrailingZeros().toPlainString() : "");
            // 第二次试验塑限
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getPlasticLimitSecond()) ? soilLimitMoisture.getPlasticLimitSecond().stripTrailingZeros().toPlainString() : "");

            // 第一次试验塑性指数
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getPlasticIndexLimitFirst()) ? soilLimitMoisture.getPlasticIndexLimitFirst().stripTrailingZeros().toPlainString() : "");
            // 第二次试验塑性指数
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getPlasticIndexLimitSecond()) ? soilLimitMoisture.getPlasticIndexLimitSecond().stripTrailingZeros().toPlainString() : "");

            // 备注
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getMemo()) ? soilLimitMoisture.getMemo() : "");

            // 检测人
            Map<Integer, List<byte[]>> dataMap = detectUserService.getSignData(soilLimitMoisture.getId());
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
            stringList.add(Util.blank.isNotBlank(soilLimitMoisture.getRecordDate()) ? simpleDateFormat.format(soilLimitMoisture.getRecordDate()) : "");
            // 记录人
            if(CollectionUtil.isNotEmpty(recordUserService.getSignData(soilLimitMoisture.getId())))
            {
                List<byte[]> recordImages = new ArrayList<>(recordUserService.getSignData(soilLimitMoisture.getId()));
                stringList.add(recordImages);
            }
            else
            {
                stringList.add("");
            }
            // 复核人
            if(CollectionUtil.isNotEmpty(reviewUserService.getSignData(soilLimitMoisture.getId())))
            {
                List<byte[]> reviewImages = new ArrayList<>(reviewUserService.getSignData(soilLimitMoisture.getId()));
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
