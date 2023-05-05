package com.gdctjt.report.dataset.businesstable.tunnel.tunneltechnicalstatus;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.convert.Convert;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import com.gdctjt.feign.backstage.user.IUserFeign;
import com.gdctjt.report.core.constants.BusinessTableEnum;
import com.gdctjt.report.core.entity.BaseDataSet;
import com.gdctjt.report.testdetect.businesstable.detectuser.IDetectUserService;
import com.gdctjt.report.testdetect.businesstable.recordreview.IRecordReviewService;
import com.gdctjt.report.testdetect.businesstable.recordreview.RecordReview;
import com.gdctjt.report.testdetect.businesstable.recorduser.IRecordUserService;
import com.gdctjt.report.testdetect.businesstable.recorduser.RecordUser;
import com.gdctjt.report.testdetect.businesstable.reviewUser.IReviewUserService;
import com.gdctjt.report.testdetect.businesstable.tunnel.tunneltechnicalstatus.ITunnelTechnicalStatusService;
import com.gdctjt.report.testdetect.businesstable.tunnel.tunneltechnicalstatus.TunnelTechnicalStatus;
import com.gdctjt.report.testdetect.businesstable.tunnel.tunneltechnicalstatus.tunneltechnicalstatusrow.ITunnelTechnicalStatusRowService;
import com.gdctjt.report.testdetect.businesstable.tunnel.tunneltechnicalstatus.tunneltechnicalstatusrow.TunnelTechnicalStatusRow;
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
            "特征一1", "特征一2", "特征一3", "特征一4","特征一5","特征一6","特征一7","特征一8","特征一9","特征一10","特征一11","特征一12","特征一13","特征一14","特征一15","特征一16","特征一17",
            "值一1", "值一2", "值一3", "值一4","值一5","值一6","值一7","值一8","值一9","值一10","值一11","值一12","值一13","值一14","值一15","值一16","值一17",
            "特征二1", "特征二2", "特征二3", "特征二4","特征二5","特征二6","特征二7","特征二8","特征二9","特征二10","特征二11","特征二12","特征二13","特征二14","特征二15","特征二16","特征二17",
            "值二1", "值二2", "值二3", "值二4","值二5","值二6","值二7","值二8","值二9","值二10","值二11","值二12","值二13","值二14","值二15","值二16","值二17",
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
        Integer pageNo = Convert.toInt(getParamValue(context, "pageNo"));
        Integer employeeNumber1 = Convert.toInt(getParamValue(context, "employeeNumber"));
        String saveAsName = getParamValue(context, "saveAsName");

        ApplicationContext applicationContext = WebApplicationContextUtils.getRequiredWebApplicationContext(context.getApplication());
        ITunnelTechnicalStatusService tunnelTechnicalStatusService = applicationContext.getBean(ITunnelTechnicalStatusService.class);
        TunnelTechnicalStatus tunnelTechnicalStatus = tunnelTechnicalStatusService.findTopById(id);
        ITunnelTechnicalStatusRowService tunnelTechnicalStatusRowService = applicationContext.getBean(ITunnelTechnicalStatusRowService.class);
        List<TunnelTechnicalStatusRow> tunnelTechnicalStatusRowList = tunnelTechnicalStatusRowService.findByRecordReviewIdAndRowParentIdAndPageNo(tunnelTechnicalStatus.getRecordReviewId(), tunnelTechnicalStatus.getId(), pageNo);
        List<TunnelTechnicalStatusRow> tunnelTechnicalStatusRows = Util.blank.isNotBlank(tunnelTechnicalStatusRowList) ? tunnelTechnicalStatusRowList : new ArrayList<>();
        IRecordReviewService recordReviewService = applicationContext.getBean(IRecordReviewService.class);
        RecordReview recordReview = recordReviewService.getOne(tunnelTechnicalStatus.getRecordReviewId());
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

        if (Util.blank.isNotBlank(tunnelTechnicalStatus))
        {
            // 页数
            stringList.add(Util.blank.isNotBlank(pageNo) ? String.valueOf(pageNo) : "");
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getTotalPage()) ? String.valueOf(tunnelTechnicalStatus.getTotalPage()) : "");
            // 表编号
            stringList.add(Util.blank.isNotBlank(recordReview.getRecordCode()) ? recordReview.getRecordCode() : "");
            // 检测单位
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getDeptName()) ? tunnelTechnicalStatus.getDeptName() : "");
            // 记录编号
            String recordCode = "";
            if(CollectionUtil.isNotEmpty(recordUserService.getSignData(tunnelTechnicalStatus.getId())) && Util.blank.isNotBlank(tunnelTechnicalStatus.getRecordDate()))
            {
                SimpleDateFormat sf = new SimpleDateFormat("yyyyMMdd");
                Format formatCount = new DecimalFormat("000");
                if(recordReview.getRecordCode().length()>=9)
                {
                    recordCode = recordReview.getRecordCode().substring(0, 9) +"-"+ sf.format(tunnelTechnicalStatus.getRecordDate())+"-"+employeeNumber+formatCount.format(pageNo);
                }
                else
                {
                    recordCode = recordReview.getRecordCode() +"-"+ sf.format(tunnelTechnicalStatus.getRecordDate())+"-"+employeeNumber+formatCount.format(pageNo);
                }
            }
            stringList.add(Util.blank.isNotBlank(recordCode) ? recordCode : "");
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
            stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatus.getDetectDate()) ? simpleDateFormat.format(tunnelTechnicalStatus.getDetectDate()) : "");

            // 部件名称
            for (int i = 0; i < BusinessTableEnum.TUNNELTECHNICALSTATUS.getRowTotal(); i++)
            {
                if (tunnelTechnicalStatusRows.size() > i)
                {
                    TunnelTechnicalStatusRow tunnelTechnicalStatusRow = tunnelTechnicalStatusRows.get(i);
                    stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatusRow.getPartName()) ? tunnelTechnicalStatusRow.getPartName() : "");
                }
                else
                {
                    stringList.add("");
                }
            }

            // 里程桩号
            for (int i = 0; i < BusinessTableEnum.TUNNELTECHNICALSTATUS.getRowTotal(); i++)
            {
                if (tunnelTechnicalStatusRows.size() > i)
                {
                    TunnelTechnicalStatusRow tunnelTechnicalStatusRow = tunnelTechnicalStatusRows.get(i);
                    stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatusRow.getMileage()) ? tunnelTechnicalStatusRow.getMileage() : "");
                }
                else
                {
                    stringList.add("");
                }
            }

            // 位置
            for (int i = 0; i < BusinessTableEnum.TUNNELTECHNICALSTATUS.getRowTotal(); i++)
            {
                if (tunnelTechnicalStatusRows.size() > i)
                {
                    TunnelTechnicalStatusRow tunnelTechnicalStatusRow = tunnelTechnicalStatusRows.get(i);
                    stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatusRow.getPosition()) ? tunnelTechnicalStatusRow.getPosition() : "");
                }
                else
                {
                    stringList.add("");
                }
            }

            // 病害类型
            for (int i = 0; i < BusinessTableEnum.TUNNELTECHNICALSTATUS.getRowTotal(); i++)
            {
                if (tunnelTechnicalStatusRows.size() > i)
                {
                    TunnelTechnicalStatusRow tunnelTechnicalStatusRow = tunnelTechnicalStatusRows.get(i);
                    stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatusRow.getDiseaseType()) ? tunnelTechnicalStatusRow.getDiseaseType() : "");
                }
                else
                {
                    stringList.add("");
                }
            }

            // 病害数量
            for (int i = 0; i < BusinessTableEnum.TUNNELTECHNICALSTATUS.getRowTotal(); i++)
            {
                if (tunnelTechnicalStatusRows.size() > i)
                {
                    TunnelTechnicalStatusRow tunnelTechnicalStatusRow = tunnelTechnicalStatusRows.get(i);
                    stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatusRow.getDiseaseNum()) ? tunnelTechnicalStatusRow.getDiseaseNum() : "");
                }
                else
                {
                    stringList.add("");
                }
            }

            // 特征1
            for (int i = 0; i < BusinessTableEnum.TUNNELTECHNICALSTATUS.getRowTotal(); i++)
            {
                if (tunnelTechnicalStatusRows.size() > i)
                {
                    TunnelTechnicalStatusRow tunnelTechnicalStatusRow = tunnelTechnicalStatusRows.get(i);
                    stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatusRow.getFeatureOne()) ? tunnelTechnicalStatusRow.getFeatureOne() : "");
                }
                else
                {
                    stringList.add("");
                }
            }

            // 值1
            for (int i = 0; i < BusinessTableEnum.TUNNELTECHNICALSTATUS.getRowTotal(); i++)
            {
                if (tunnelTechnicalStatusRows.size() > i)
                {
                    TunnelTechnicalStatusRow tunnelTechnicalStatusRow = tunnelTechnicalStatusRows.get(i);
                    stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatusRow.getValueOne()) ? tunnelTechnicalStatusRow.getValueOne() : "");
                }
                else
                {
                    stringList.add("");
                }
            }

            // 特征2
            for (int i = 0; i < BusinessTableEnum.TUNNELTECHNICALSTATUS.getRowTotal(); i++)
            {
                if (tunnelTechnicalStatusRows.size() > i)
                {
                    TunnelTechnicalStatusRow tunnelTechnicalStatusRow = tunnelTechnicalStatusRows.get(i);
                    stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatusRow.getFeatureTwo()) ? tunnelTechnicalStatusRow.getFeatureTwo() : "");
                }
                else
                {
                    stringList.add("");
                }
            }

            // 值2
            for (int i = 0; i < BusinessTableEnum.TUNNELTECHNICALSTATUS.getRowTotal(); i++)
            {
                if (tunnelTechnicalStatusRows.size() > i)
                {
                    TunnelTechnicalStatusRow tunnelTechnicalStatusRow = tunnelTechnicalStatusRows.get(i);
                    stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatusRow.getValueTwo()) ? tunnelTechnicalStatusRow.getValueTwo() : "");
                }
                else
                {
                    stringList.add("");
                }
            }

            // 照片编号
            for (int i = 0; i < BusinessTableEnum.TUNNELTECHNICALSTATUS.getRowTotal(); i++)
            {
                if (tunnelTechnicalStatusRows.size() > i)
                {
                    TunnelTechnicalStatusRow tunnelTechnicalStatusRow = tunnelTechnicalStatusRows.get(i);
                    stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatusRow.getPhotoCode()) ? tunnelTechnicalStatusRow.getPhotoCode() : "");
                }
                else
                {
                    stringList.add("");
                }
            }

            // 图片编号
            for (int i = 0; i < BusinessTableEnum.TUNNELTECHNICALSTATUS.getRowTotal(); i++)
            {
                if (tunnelTechnicalStatusRows.size() > i)
                {
                    TunnelTechnicalStatusRow tunnelTechnicalStatusRow = tunnelTechnicalStatusRows.get(i);
                    stringList.add(Util.blank.isNotBlank(tunnelTechnicalStatusRow.getImgCode()) ? tunnelTechnicalStatusRow.getImgCode() : "");
                }
                else
                {
                    stringList.add("");
                }
            }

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
