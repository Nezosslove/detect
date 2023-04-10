package com.gdctjt.report.dataset.businesstable.cementwatercondense;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.convert.Convert;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import com.gdctjt.feign.backstage.originalrecordexport.ReviseRecordVO;
import com.gdctjt.feign.backstage.user.IUserFeign;
import com.gdctjt.report.core.entity.BaseDataSet;
import com.gdctjt.report.testdetect.businesstable.cementwatercondense.CementWaterCondense;
import com.gdctjt.report.testdetect.businesstable.cementwatercondense.ICementWaterCondenseService;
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
 * JGLQ04003a JGLQ04003b JGLQ04004水泥标准稠度用水量、凝结时间试验检测记录表
 * @author houxiaohui
 * @date 2022/6/24 11:25
 */
public class CementWaterCondenseDataSet extends BaseDataSet implements IDataSetFactory
{
    String[] arrTitle = {
            "第几页","总页数","表编号","检测单位","记录编号","工程名称","工程部位","样品信息",
            "盲样编号","试验日期","试验条件温度","试验条件湿度","检测依据","判定依据","主要仪器设备名称编号",
            "标准法调整水量法加水量第1行","标准法调整水量法加水量第2行","标准法调整水量法加水量第3行",
            "标准法调整水量法试杆下沉距底板深度第1行","标准法调整水量法试杆下沉距底板深度第2行","标准法调整水量法试杆下沉距底板深度第3行",
            "标准法调整水量法标准稠度用水量第1行","标准法调整水量法标准稠度用水量第2行","标准法调整水量法标准稠度用水量第3行",
            "代用法不变水量法加水量第1行","代用法不变水量法试锥下沉深度第1行","代用法不变水量法标准稠度用水量第1行",
            "代用法调整水量法加水量第1行","代用法调整水量法加水量第2行","代用法调整水量法加水量第3行",
            "代用法调整水量法试锥下沉深度第1行","代用法调整水量法试锥下沉深度第2行","代用法调整水量法试锥下沉深度第3行",
            "代用法调整水量法标准稠度用水量第1行","代用法调整水量法标准稠度用水量第2行","代用法调整水量法标准稠度用水量第3行",
            "开始加水时间",
            "凝结时间第1行","凝结时间第2行","凝结时间第3行","凝结时间第4行","凝结时间第5行","凝结时间第6行","凝结时间第7行","凝结时间第8行",
            "凝结时间第9行","凝结时间第10行","凝结时间第11行","凝结时间第12行","凝结时间第13行","凝结时间第14行","凝结时间第15行",
            "下沉深度第1行","下沉深度第2行","下沉深度第3行","下沉深度第4行","下沉深度第5行","下沉深度第6行","下沉深度第7行","下沉深度第8行",
            "下沉深度第9行","下沉深度第10行","下沉深度第11行","下沉深度第12行","下沉深度第13行","下沉深度第14行","下沉深度第15行",
            "初凝时间","终凝时间","检测人1","检测人2","检测人3","记录日期","记录","复核"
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
        ICementWaterCondenseService cementWaterCondenseService = applicationContext.getBean(ICementWaterCondenseService.class);
        CementWaterCondense cementWaterCondense = cementWaterCondenseService.findTopById(id);
        IRecordReviewService recordReviewService = applicationContext.getBean(IRecordReviewService.class);
        RecordReview recordReview = recordReviewService.getOne(cementWaterCondense.getRecordReviewId());
        IRecordUserService recordUserService = applicationContext.getBean(IRecordUserService.class);
        IReviewUserService reviewUserService = applicationContext.getBean(IReviewUserService.class);
        IDetectUserService detectUserService = applicationContext.getBean(IDetectUserService.class);
        SimpleDateFormat simpleDateFormat1 = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd");
        RecordUser recordUser  = recordUserService.getRecordUser(id);
        IUserFeign userFeign = applicationContext.getBean(IUserFeign.class);
        String employeeNumber ="";
        if(Util.blank.isNotBlank(recordUser))
        {
            RestResult<String> restResult = userFeign.getEmployeeNumber(recordUser.getUserId());
            employeeNumber = restResult.getData();
        }

        if (Util.blank.isNotBlank(cementWaterCondense))
        {
            // 页数
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getPageNo()) ? String.valueOf(cementWaterCondense.getPageNo()) : "");
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getTotalPage()) ? String.valueOf(cementWaterCondense.getTotalPage()) : "");
            // 表编号
            stringList.add(Util.blank.isNotBlank(recordReview.getRecordCode()) ? recordReview.getRecordCode() : "");
            // 检测单位
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getDeptName()) ? cementWaterCondense.getDeptName() : "");
            // 记录编号
            String recordCode = "";
            if(CollectionUtil.isNotEmpty(recordUserService.getSignData(cementWaterCondense.getId())) && Util.blank.isNotBlank(cementWaterCondense.getRecordDate()))
            {
                SimpleDateFormat sf = new SimpleDateFormat("yyyyMMdd");
                Format formatCount = new DecimalFormat("000");
                if(recordReview.getRecordCode().length()>=9)
                {
                    recordCode = recordReview.getRecordCode().substring(0, 9) +"-"+ sf.format(cementWaterCondense.getRecordDate())+"-"+employeeNumber+formatCount.format(cementWaterCondense.getPageNo());
                }
                else
                {
                    recordCode = recordReview.getRecordCode() +"-"+ sf.format(cementWaterCondense.getRecordDate())+"-"+employeeNumber+formatCount.format(cementWaterCondense.getPageNo());
                }
            }
            stringList.add(Util.blank.isNotBlank(recordCode) ? recordCode : "");
            //stringList.add(Util.blank.isNotBlank(cementWaterCondense.getRecordCode()) ? cementWaterCondense.getRecordCode() : "");
            // 工程名称
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getProjectName()) ? cementWaterCondense.getProjectName() : "");
            // 工程部位
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getProjectPart()) ? cementWaterCondense.getProjectPart() : "");
            // 样品信息
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getSampleInfo()) ? cementWaterCondense.getSampleInfo() : "");

            // 盲样编号
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getBlindSampleCode()) ? cementWaterCondense.getBlindSampleCode() : "");
            // 试验日期
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getDetectDate()) ? simpleDateFormat2.format(cementWaterCondense.getDetectDate()) : "");
            // 试验条件温度
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getTestConditionTemperature()) ? cementWaterCondense.getTestConditionTemperature() : "");
            // 试验条件湿度
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getTestConditionHumidity()) ? cementWaterCondense.getTestConditionHumidity() : "");
            // 检测依据
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getDetectBasis()) ? cementWaterCondense.getDetectBasis() : "");
            // 判定依据
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getJudgeBasis()) ? cementWaterCondense.getJudgeBasis() : "");
            // 主要仪器设备名称编号
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getEquipmentNo()) ? cementWaterCondense.getEquipmentNo() : "");

            // 标准法-调整水量法-加水量
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getStandardChangeAddWater1()) ? cementWaterCondense.getStandardChangeAddWater1().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getStandardChangeAddWater2()) ? cementWaterCondense.getStandardChangeAddWater2().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getStandardChangeAddWater3()) ? cementWaterCondense.getStandardChangeAddWater3().stripTrailingZeros().toPlainString() : "");

            // 标准法-调整水量法-试杆下沉距底板深度
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getStandardChangeDepth1()) ? cementWaterCondense.getStandardChangeDepth1().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getStandardChangeDepth2()) ? cementWaterCondense.getStandardChangeDepth2().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getStandardChangeDepth3()) ? cementWaterCondense.getStandardChangeDepth3().stripTrailingZeros().toPlainString() : "");

            // 标准法-调整水量法-标准稠度用水量
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getStandardChangeUseWater1()) ? cementWaterCondense.getStandardChangeUseWater1().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getStandardChangeUseWater2()) ? cementWaterCondense.getStandardChangeUseWater2().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getStandardChangeUseWater3()) ? cementWaterCondense.getStandardChangeUseWater3().stripTrailingZeros().toPlainString() : "");

            // 代用法-不变水量法-加水量
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getReplaceFixAddWater1()) ? cementWaterCondense.getReplaceFixAddWater1().stripTrailingZeros().toPlainString() : "");
            // 代用法-不变水量法-试锥下沉深度
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getReplaceFixDepth1()) ? cementWaterCondense.getReplaceFixDepth1().stripTrailingZeros().toPlainString() : "");
            // 代用法-不变水量法-标准稠度用水量
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getReplaceFixUserWater1()) ? cementWaterCondense.getReplaceFixUserWater1().stripTrailingZeros().toPlainString() : "");

            // 代用法-调整水量法-加水量
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getReplaceChangeAddWater1()) ? cementWaterCondense.getReplaceChangeAddWater1().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getReplaceChangeAddWater2()) ? cementWaterCondense.getReplaceChangeAddWater2().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getReplaceChangeAddWater3()) ? cementWaterCondense.getReplaceChangeAddWater3().stripTrailingZeros().toPlainString() : "");

            // 代用法-调整水量法-试锥下沉深度
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getReplaceChangeDepth1()) ? cementWaterCondense.getReplaceChangeDepth1().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getReplaceChangeDepth2()) ? cementWaterCondense.getReplaceChangeDepth2().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getReplaceChangeDepth3()) ? cementWaterCondense.getReplaceChangeDepth3().stripTrailingZeros().toPlainString() : "");

            // 代用法-调整水量法-标准稠度用水量
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getReplaceChangeUseWater1()) ? cementWaterCondense.getReplaceChangeUseWater1().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getReplaceChangeUseWater2()) ? cementWaterCondense.getReplaceChangeUseWater2().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getReplaceChangeUseWater3()) ? cementWaterCondense.getReplaceChangeUseWater3().stripTrailingZeros().toPlainString() : "");

            // 开始加水时间
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getAddWaterDate()) ? simpleDateFormat1.format(cementWaterCondense.getAddWaterDate()) : "");

            // 凝结时间（hh:min）
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getCondenseDate1()) ? cementWaterCondense.getCondenseDate1() : "");
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getCondenseDate2()) ? cementWaterCondense.getCondenseDate2() : "");
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getCondenseDate3()) ? cementWaterCondense.getCondenseDate3() : "");
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getCondenseDate4()) ? cementWaterCondense.getCondenseDate4() : "");
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getCondenseDate5()) ? cementWaterCondense.getCondenseDate5() : "");
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getCondenseDate6()) ? cementWaterCondense.getCondenseDate6() : "");
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getCondenseDate7()) ? cementWaterCondense.getCondenseDate7() : "");
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getCondenseDate8()) ? cementWaterCondense.getCondenseDate8() : "");
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getCondenseDate9()) ? cementWaterCondense.getCondenseDate9() : "");
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getCondenseDate10()) ? cementWaterCondense.getCondenseDate10() : "");
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getCondenseDate11()) ? cementWaterCondense.getCondenseDate11() : "");
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getCondenseDate12()) ? cementWaterCondense.getCondenseDate12() : "");
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getCondenseDate13()) ? cementWaterCondense.getCondenseDate13() : "");
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getCondenseDate14()) ? cementWaterCondense.getCondenseDate14() : "");
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getCondenseDate15()) ? cementWaterCondense.getCondenseDate15() : "");

            // 初凝：下沉距底板深度；终凝：下沉深度（mm）
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getCondenseSinkDepth1()) ? cementWaterCondense.getCondenseSinkDepth1().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getCondenseSinkDepth2()) ? cementWaterCondense.getCondenseSinkDepth2().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getCondenseSinkDepth3()) ? cementWaterCondense.getCondenseSinkDepth3().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getCondenseSinkDepth4()) ? cementWaterCondense.getCondenseSinkDepth4().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getCondenseSinkDepth5()) ? cementWaterCondense.getCondenseSinkDepth5().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getCondenseSinkDepth6()) ? cementWaterCondense.getCondenseSinkDepth6().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getCondenseSinkDepth7()) ? cementWaterCondense.getCondenseSinkDepth7().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getCondenseSinkDepth8()) ? cementWaterCondense.getCondenseSinkDepth8().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getCondenseSinkDepth9()) ? cementWaterCondense.getCondenseSinkDepth9().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getCondenseSinkDepth10()) ? cementWaterCondense.getCondenseSinkDepth10().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getCondenseSinkDepth11()) ? cementWaterCondense.getCondenseSinkDepth11().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getCondenseSinkDepth12()) ? cementWaterCondense.getCondenseSinkDepth12().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getCondenseSinkDepth13()) ? cementWaterCondense.getCondenseSinkDepth13().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getCondenseSinkDepth14()) ? cementWaterCondense.getCondenseSinkDepth14().stripTrailingZeros().toPlainString() : "");
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getCondenseSinkDepth15()) ? cementWaterCondense.getCondenseSinkDepth15().stripTrailingZeros().toPlainString() : "");

            // 初凝时间
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getStartCondenseDate()) ? cementWaterCondense.getStartCondenseDate() : "");
            // 终凝时间
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getEndCondenseDate()) ? cementWaterCondense.getEndCondenseDate() : "");
            // 检测人
            Map<Integer, List<byte[]>> map = detectUserService.getSignData(cementWaterCondense.getId());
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
            // 记录日期
            stringList.add(Util.blank.isNotBlank(cementWaterCondense.getRecordDate()) ? simpleDateFormat2.format(cementWaterCondense.getRecordDate()) : "");
            // 记录人
            if(CollectionUtil.isNotEmpty(recordUserService.getSignData(cementWaterCondense.getId())))
            {
                List<byte[]> recordImages = new ArrayList<>(recordUserService.getSignData(cementWaterCondense.getId()));
                stringList.add(recordImages);
            }
            else
            {
                stringList.add("");
            }
            // 复核人
            if(CollectionUtil.isNotEmpty(reviewUserService.getSignData(cementWaterCondense.getId())))
            {
                List<byte[]> reviewImages = new ArrayList<>(reviewUserService.getSignData(cementWaterCondense.getId()));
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
