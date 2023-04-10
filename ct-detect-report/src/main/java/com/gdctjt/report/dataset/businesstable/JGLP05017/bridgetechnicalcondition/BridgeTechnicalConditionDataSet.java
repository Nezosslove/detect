package com.gdctjt.report.dataset.businesstable.JGLP05017.bridgetechnicalcondition;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.convert.Convert;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import com.gdctjt.feign.backstage.user.IUserFeign;
import com.gdctjt.report.core.constants.BusinessTableEnum;
import com.gdctjt.report.core.entity.BaseDataSet;
import com.gdctjt.report.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.BridgeTechnicalCondition;
import com.gdctjt.report.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.IBridgeTechnicalConditionService;
import com.gdctjt.report.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.bridgetechnicalconditionrow.BridgeTechnicalConditionRow;
import com.gdctjt.report.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.bridgetechnicalconditionrow.IBridgeTechnicalConditionRowService;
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
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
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
 * 桥梁技术状况试验检测记录表
 * @author leiyunhong
 * @date 202一05-25 16:33:36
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
            "特征一1", "特征一2", "特征一3", "特征一4","特征一5","特征一6","特征一7","特征一8","特征一9","特征一10","特征一11","特征一12","特征一13","特征一14","特征一15","特征一16",
            "值一1", "值一2", "值一3", "值一4","值一5","值一6","值一7","值一8","值一9","值一10","值一11","值一12","值一13","值一14","值一15","值一16",
            "特征二1", "特征二2", "特征二3", "特征二4","特征二5","特征二6","特征二7","特征二8","特征二9","特征二10","特征二11","特征二12","特征二13","特征二14","特征二15","特征二16",
            "值二1", "值二2", "值二3", "值二4","值二5","值二6","值二7","值二8","值二9","值二10","值二11","值二12","值二13","值二14","值二15","值二16",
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
        IBridgeTechnicalConditionRowService bridgeTechnicalConditionRowService = applicationContext.getBean(IBridgeTechnicalConditionRowService.class);
        IRecordReviewService recordReviewService = applicationContext.getBean(IRecordReviewService.class);

        //获取参数
        String id = getParamValue(ctx, "id");
        Integer pageNo = Convert.toInt(getParamValue(ctx, "pageNo"));
        Integer employeeNumber1 = Convert.toInt(getParamValue(ctx, "employeeNumber"));

        BridgeTechnicalCondition bridgeTechnicalCondition = bridgeTechnicalConditionService.findTopById(id);
        List<BridgeTechnicalConditionRow> bridgeTechnicalConditionRowList = bridgeTechnicalConditionRowService.
                findByRecordReviewIdAndRowParentIdAndPageNo(bridgeTechnicalCondition.getRecordReviewId(), bridgeTechnicalCondition.getId(), pageNo);
        List<BridgeTechnicalConditionRow> bridgeTechnicalConditionRows = Util.blank.isNotBlank(bridgeTechnicalConditionRowList) ? bridgeTechnicalConditionRowList : new ArrayList<>();
        RecordReview recordReview = recordReviewService.getOne(bridgeTechnicalCondition.getRecordReviewId());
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
        // 页数
        rowData.add(pageNo);
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getTotalPage()) ? String.valueOf(bridgeTechnicalCondition.getTotalPage()) : "");
        // 表编号
        rowData.add(Util.blank.isNotBlank(recordReview.getRecordCode()) ? recordReview.getRecordCode() : "");
        rowData.add("桥梁技术状况试验检测记录表");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getDeptName()) ? bridgeTechnicalCondition.getDeptName() : "");
        // 记录编号
        String recordCode = "";
        if(CollectionUtil.isNotEmpty(recordUserService.getSignData(bridgeTechnicalCondition.getId())) && Util.blank.isNotBlank(bridgeTechnicalCondition.getRecordDate()))
        {
            SimpleDateFormat sf = new SimpleDateFormat("yyyyMMdd");
            Format formatCount = new DecimalFormat("000");
            if(recordReview.getRecordCode().length()>=9)
            {
                recordCode = recordReview.getRecordCode().substring(0, 9) +"-"+ sf.format(bridgeTechnicalCondition.getRecordDate())+"-"+employeeNumber+formatCount.format(pageNo);
            }
            else
            {
                recordCode = recordReview.getRecordCode() +"-"+ sf.format(bridgeTechnicalCondition.getRecordDate())+"-"+employeeNumber+formatCount.format(pageNo);
            }
        }
        rowData.add(Util.blank.isNotBlank(recordCode) ? recordCode : "");

        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getBridgeName()) ? bridgeTechnicalCondition.getBridgeName() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getRouteName()) ? bridgeTechnicalCondition.getRouteName() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getTaskNumber()) ? bridgeTechnicalCondition.getTaskNumber() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getInstrumentName()) ? bridgeTechnicalCondition.getInstrumentName() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getDetectEnvironment()) ? bridgeTechnicalCondition.getDetectEnvironment() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getDetectBasis()) ? bridgeTechnicalCondition.getDetectBasis() : "");
        rowData.add(Util.blank.isNotBlank(bridgeTechnicalCondition.getDetectDate()) ? simpleDateFormat.format(bridgeTechnicalCondition.getDetectDate()) : "");

        // 构件名称
        for (int i = 0; i < BusinessTableEnum.BRIDGETECHNICALCONDITION.getRowTotal(); i++)
        {
            if (bridgeTechnicalConditionRows.size() > i)
            {
                BridgeTechnicalConditionRow bridgeTechnicalConditionRow = bridgeTechnicalConditionRows.get(i);
                rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionRow.getComponentName()) ? bridgeTechnicalConditionRow.getComponentName() : "");
            }
            else
            {
                rowData.add("");
            }
        }
        // 构件编号
        for (int i = 0; i < BusinessTableEnum.BRIDGETECHNICALCONDITION.getRowTotal(); i++)
        {
            if (bridgeTechnicalConditionRows.size() > i)
            {
                BridgeTechnicalConditionRow bridgeTechnicalConditionRow = bridgeTechnicalConditionRows.get(i);
                rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionRow.getComponentNo()) ? bridgeTechnicalConditionRow.getComponentNo() : "");
            }
            else
            {
                rowData.add("");
            }
        }
        // 病害类型
        for (int i = 0; i < BusinessTableEnum.BRIDGETECHNICALCONDITION.getRowTotal(); i++)
        {
            if (bridgeTechnicalConditionRows.size() > i)
            {
                BridgeTechnicalConditionRow bridgeTechnicalConditionRow = bridgeTechnicalConditionRows.get(i);
                rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionRow.getDiseaseType()) ? bridgeTechnicalConditionRow.getDiseaseType() : "");
            }
            else
            {
                rowData.add("");
            }
        }
        // 位置
        for (int i = 0; i < BusinessTableEnum.BRIDGETECHNICALCONDITION.getRowTotal(); i++)
        {
            if (bridgeTechnicalConditionRows.size() > i)
            {
                BridgeTechnicalConditionRow bridgeTechnicalConditionRow = bridgeTechnicalConditionRows.get(i);
                rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionRow.getPosition()) ? bridgeTechnicalConditionRow.getPosition() : "");
            }
            else
            {
                rowData.add("");
            }
        }
        // 特征1
        for (int i = 0; i < BusinessTableEnum.BRIDGETECHNICALCONDITION.getRowTotal(); i++)
        {
            if (bridgeTechnicalConditionRows.size() > i)
            {
                BridgeTechnicalConditionRow bridgeTechnicalConditionRow = bridgeTechnicalConditionRows.get(i);
                rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionRow.getFeatureOne()) ? bridgeTechnicalConditionRow.getFeatureOne() : "");
            }
            else
            {
                rowData.add("");
            }
        }
        // 值1
        for (int i = 0; i < BusinessTableEnum.BRIDGETECHNICALCONDITION.getRowTotal(); i++)
        {
            if (bridgeTechnicalConditionRows.size() > i)
            {
                BridgeTechnicalConditionRow bridgeTechnicalConditionRow = bridgeTechnicalConditionRows.get(i);
                rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionRow.getValueOne()) ? bridgeTechnicalConditionRow.getValueOne() : "");
            }
            else
            {
                rowData.add("");
            }
        }
        // 特征2
        for (int i = 0; i < BusinessTableEnum.BRIDGETECHNICALCONDITION.getRowTotal(); i++)
        {
            if (bridgeTechnicalConditionRows.size() > i)
            {
                BridgeTechnicalConditionRow bridgeTechnicalConditionRow = bridgeTechnicalConditionRows.get(i);
                rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionRow.getFeatureTwo()) ? bridgeTechnicalConditionRow.getFeatureTwo() : "");
            }
            else
            {
                rowData.add("");
            }
        }
        // 值2
        for (int i = 0; i < BusinessTableEnum.BRIDGETECHNICALCONDITION.getRowTotal(); i++)
        {
            if (bridgeTechnicalConditionRows.size() > i)
            {
                BridgeTechnicalConditionRow bridgeTechnicalConditionRow = bridgeTechnicalConditionRows.get(i);
                rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionRow.getValueTwo()) ? bridgeTechnicalConditionRow.getValueTwo() : "");
            }
            else
            {
                rowData.add("");
            }
        }
        // 照片编号
        for (int i = 0; i < BusinessTableEnum.BRIDGETECHNICALCONDITION.getRowTotal(); i++)
        {
            if (bridgeTechnicalConditionRows.size() > i)
            {
                BridgeTechnicalConditionRow bridgeTechnicalConditionRow = bridgeTechnicalConditionRows.get(i);
                rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionRow.getPhotoNo()) ? bridgeTechnicalConditionRow.getPhotoNo() : "");
            }
            else
            {
                rowData.add("");
            }
        }
        // 图片编号
        for (int i = 0; i < BusinessTableEnum.BRIDGETECHNICALCONDITION.getRowTotal(); i++)
        {
            if (bridgeTechnicalConditionRows.size() > i)
            {
                BridgeTechnicalConditionRow bridgeTechnicalConditionRow = bridgeTechnicalConditionRows.get(i);
                rowData.add(Util.blank.isNotBlank(bridgeTechnicalConditionRow.getPictureNo()) ? bridgeTechnicalConditionRow.getPictureNo() : "");
            }
            else
            {
                rowData.add("");
            }
        }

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
