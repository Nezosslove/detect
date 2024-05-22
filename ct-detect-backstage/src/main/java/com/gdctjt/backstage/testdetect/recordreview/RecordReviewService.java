package com.gdctjt.backstage.testdetect.recordreview;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.util.StrUtil;
import com.gdctjt.backstage.basicdata.companyinfo.CompanyInfo;
import com.gdctjt.backstage.basicdata.companyinfo.ICompanyInfoService;
import com.gdctjt.backstage.core.constant.BusinessTableEnum;
import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.core.util.BaseUtils;
import com.gdctjt.backstage.core.util.ExcelInUtils;
import com.gdctjt.backstage.core.util.ExcelUtils;
import com.gdctjt.backstage.reviseconfig.reviserecord.IReviseRecordService;
import com.gdctjt.backstage.reviseconfig.reviserecord.ReviseRecord;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartclassify.RecordChartClassify;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartclassify.RecordChartClassifyRepository;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig.IRecordChartConfigService;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig.RecordChartConfig;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig.tablecode.TableCode;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig.tablecode.TableCodeRepository;
import com.gdctjt.backstage.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.BridgeTechnicalCondition;
import com.gdctjt.backstage.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.IBridgeTechnicalConditionService;
import com.gdctjt.backstage.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.bridgetechnicalconditionrow.BridgeTechnicalConditionRow;
import com.gdctjt.backstage.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.bridgetechnicalconditionrow.IBridgeTechnicalConditionRowService;
import com.gdctjt.backstage.testdetect.businesstable.culvert.culverttechnicalstatus.CulvertTechnicalStatus;
import com.gdctjt.backstage.testdetect.businesstable.culvert.culverttechnicalstatus.ICulvertTechnicalStatusService;
import com.gdctjt.backstage.testdetect.businesstable.culvert.culverttechnicalstatus.culverttechnicalstatusrow.CulvertTechnicalStatusRow;
import com.gdctjt.backstage.testdetect.businesstable.culvert.culverttechnicalstatus.culverttechnicalstatusrow.ICulvertTechnicalStatusRowService;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.IRecordReviewTableService;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.RecordReviewTable;
import com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatus.ITunnelTechnicalStatusService;
import com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatus.TunnelTechnicalStatus;
import com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatus.tunneltechnicalstatusrow.ITunnelTechnicalStatusRowService;
import com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatus.tunneltechnicalstatusrow.TunnelTechnicalStatusRow;
import com.gdctjt.backstage.testdetect.instrument.Instrument;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.ZtreeEntity;
import com.gdctjt.core.utils.Util;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 试验检测接口
 * @author zhangke
 * @date 2022/4/1 14:09
 */
@Service
@RequiredArgsConstructor
public class RecordReviewService extends BackService<RecordReview> implements IRecordReviewService
{

	private final RecordReviewRepository recordReviewRepository;
	private final RecordChartClassifyRepository recordChartClassifyRepository;
	private final IRecordChartConfigService recordChartConfigService;
	private final TableCodeRepository tableCodeRepository;
	private final IBridgeTechnicalConditionService bridgeTechnicalConditionService;
	private final IBridgeTechnicalConditionRowService bridgeTechnicalConditionRowService;
	private final ITunnelTechnicalStatusService tunnelTechnicalStatusService;
	private final ITunnelTechnicalStatusRowService tunnelTechnicalStatusRowService;
	private final ICulvertTechnicalStatusService culvertTechnicalStatusService;
	private final ICulvertTechnicalStatusRowService culvertTechnicalStatusRowService;
	@Autowired
	private IRecordReviewTableService recordReviewTableService;
	@Autowired
	private IReviseRecordService reviseRecordService;
	@Autowired
	private ICompanyInfoService companyInfoService;

	@Override
	public Page<RecordReview> listJson(String search, String taskRegisterId, String recordCode, String status, String tableName, String userNames,
									   String recordDateStart, String recordDateEnd, Pageable pageable)
	{
		StringBuilder condition = new StringBuilder();
		if (Util.blank.isNotBlank(taskRegisterId)) {
			//只显示指定任务登记（工程名称）的试验检测数据
			condition.append("taskRegisterId = '").append(taskRegisterId.trim()).append("' and ");
		}
		//查询条件：记录编号
		if (Util.blank.isNotBlank(recordCode))
		{
			condition.append("recordCode like '%").append(recordCode.trim()).append("%' and ");
		}
		//查询条件：状态
		if (Util.blank.isNotBlank(status))
		{
			List<String> list = StrUtil.split(status, ',');
			condition.append("status in ('").append(StrUtil.join("','", list)).append("') and ");
		}
		//查询条件：表名称
		if (Util.blank.isNotBlank(tableName))
		{
			condition.append("tableName like '%").append(tableName.trim()).append("%' and ");
		}
		//查询条件：检测人
		if (Util.blank.isNotBlank(userNames))
		{
			condition.append("userNames like '%").append(userNames.trim()).append("%' and ");
		}
		//查询条件：记录日期-起
		if (Util.blank.isNotBlank(recordDateStart))
		{
			String start = recordDateStart + " 00:00:00";
			condition.append("recordDate >= '").append(start).append("' and ");
		}
		//查询条件：记录日期-止
		if (Util.blank.isNotBlank(recordDateEnd))
		{
			String end = recordDateEnd + " 23:59:59";
			condition.append("recordDate <= '").append(end).append("' and ");
		}
		return fuzzySearch(search, pageable, condition.toString(), null, null);
	}

	@Override
	public Page<RecordReview> getListJson(String search, String taskRegisterId, String recordCode, String status, String tableName, String userNames,
										  String recordDateStart, String recordDateEnd, String userId, Pageable pageable)
	{
		StringBuilder condition = new StringBuilder();
		//只显示检测人为用户的数据
		condition.append("userIds like '%").append(userId.trim()).append("%' and ");
		if (Util.blank.isNotBlank(taskRegisterId)) {
			//只显示指定任务登记（工程名称）的试验检测数据
			condition.append("taskRegisterId = '").append(taskRegisterId.trim()).append("' and ");
		}
		//查询条件：记录编号
		if (Util.blank.isNotBlank(recordCode))
		{
			condition.append("recordCode like '%").append(recordCode.trim()).append("%' and ");
		}
		//查询条件：状态
		if (Util.blank.isNotBlank(status))
		{
			List<String> list = StrUtil.split(status, ',');
			condition.append("status in ('").append(StrUtil.join("','", list)).append("') and ");
		}
		//查询条件：表名称
		if (Util.blank.isNotBlank(tableName))
		{
			condition.append("tableName like '%").append(tableName.trim()).append("%' and ");
		}
		//查询条件：检测人
		if (Util.blank.isNotBlank(userNames))
		{
			condition.append("userNames like '%").append(userNames.trim()).append("%' and ");
		}
		//查询条件：记录日期-起
		if (Util.blank.isNotBlank(recordDateStart))
		{
			String start = recordDateStart + " 00:00:00";
			condition.append("recordDate >= '").append(start).append("' and ");
		}
		//查询条件：记录日期-止
		if (Util.blank.isNotBlank(recordDateEnd))
		{
			String end = recordDateEnd + " 23:59:59";
			condition.append("recordDate <= '").append(end).append("' and ");
		}
		return fuzzySearch(search, pageable, condition.toString(), null, null);
	}

	@Override
	public List<RecordReview> findByUserIdsLike(String userId)
	{
		String userIdStr = "%" + userId + "%";
		return recordReviewRepository.findByUserIdsLike(userIdStr);
	}

	@Override
	public List<RecordReview> findByReviewUserId(String userId)
	{
		return recordReviewRepository.findByReviewUserId(userId);
	}

	@Override
	public List<RecordReview> findByRecordUserId(String userId)
	{
		return recordReviewRepository.findByRecordUserId(userId);
	}

	@Override
	public List<ZtreeEntity> getTree(String createUserId, String isIncludeCommonly)
	{
		return this.getTree(createUserId, isIncludeCommonly, null);
	}

	@Override
	public List<ZtreeEntity> getTree(String createUserId, String isIncludeCommonly , String isOffline)
	{
		//firstGradeList -> secondGradeList -> recordChartConfig -> TableCode
		List<ZtreeEntity> ztree = new ArrayList<>();
		//获取第一层记录表分类数据
		List<RecordChartClassify> firstGradeList = recordChartClassifyRepository.findByGrade(1L);
		//获取第二层记录表分类数据
		List<RecordChartClassify> secondGradeList = recordChartClassifyRepository.findByGrade(2L);
		//按编码排序
		List<RecordChartClassify> tmpList = new ArrayList<>(firstGradeList);
		//firstGradeList
		firstGradeList = tmpList.stream().filter(item -> Util.blank.isNotBlank(item.getCode())).sorted(Comparator.comparing(RecordChartClassify::getCode)).collect(Collectors.toList());
		firstGradeList.addAll(tmpList.stream().filter(item -> Util.blank.isBlank(item.getCode())).collect(Collectors.toList()));
		//secondGradeList
		tmpList = new ArrayList<>(secondGradeList);
		secondGradeList = tmpList.stream().filter(item -> Util.blank.isNotBlank(item.getCode())).sorted(Comparator.comparing(RecordChartClassify::getCode)).collect(Collectors.toList());
		secondGradeList.addAll(tmpList.stream().filter(item -> Util.blank.isBlank(item.getCode())).collect(Collectors.toList()));
		//获取全部记录表配置实体数据（recordChartConfig）
		List<RecordChartConfig> recordChartConfigList;
		if (Util.blank.isNotBlank(isOffline) && RecordChartConfig.OFFLINE_YES.equals(isOffline))
		{
			recordChartConfigList = recordChartConfigService.findByIsOffline(RecordChartConfig.OFFLINE_YES);
		}
		else
		{
			recordChartConfigList = recordChartConfigService.listByDelFlag(Constant.operate.YES);
		}
		//记录表配置实体Id数据
		List<String> recordChartConfigIdList = recordChartConfigList.stream().map(RecordChartConfig::getId).collect(Collectors.toList());
		//获取表编号数据(TableCode)
		List<TableCode> tableCodeList = tableCodeRepository.findByRecordChartConfigIdIn(recordChartConfigIdList);
		//获取记录表配置实体Id和对应表编号数据列表数据
		Map<String, List<TableCode>> configIdTableCodeListMap = tableCodeList.stream().collect(Collectors.groupingBy(TableCode::getRecordChartConfigId));
		//获取第二层（secondGradeList）记录表分类数据Id和对应记录表配置实体列表数据
		Map<String, List<RecordChartConfig>> classifyIdEntityListMap = getClassifyIdEntityListMap(recordChartConfigList);
		//第一层（firstGradeList）记录表分类Id和对应的第二层记录表分类数据列表
		Map<String, List<ZtreeEntity>> secondGradeMap = new HashMap<>();
		//记录表配置ZtreeEntity列表
		List<ZtreeEntity> recordChartConfigZtreeEntityList = new ArrayList<>();
		for(RecordChartClassify recordChartClassify : secondGradeList)
		{
			//第二层记录表分类数据Id对应第三层记录表配置实体列表
			List<RecordChartConfig> chartConfigList = classifyIdEntityListMap.get(recordChartClassify.getId());
			//第二层记录表分类数据
			ZtreeEntity ztreeEntity = recordChartClassify.toZtree();
			if(Util.blank.isNotBlank(chartConfigList))
			{
				//设置第二层记录表分类数据子数据
				List<ZtreeEntity> secondRecordChartClassifyChildrenList = getSecondRecordChartClassifyChildren(recordChartClassify, chartConfigList,
						configIdTableCodeListMap);
				recordChartConfigZtreeEntityList.addAll(secondRecordChartClassifyChildrenList);
				ztreeEntity.setChildren(secondRecordChartClassifyChildrenList);
			}
			//形成第一层记录表分类数据对应的第二层记录表分类数据
			if(!secondGradeMap.containsKey(recordChartClassify.getParentId()))
			{
				List<ZtreeEntity> ztreeEntityList = new ArrayList<>();
				ztreeEntityList.add(ztreeEntity);
				secondGradeMap.put(recordChartClassify.getParentId(), ztreeEntityList);
			}
			else
			{
				secondGradeMap.get(recordChartClassify.getParentId()).add(ztreeEntity);
			}
		}
		//是否包含常用表数据
		if(Constant.operate.YES.equals(isIncludeCommonly))
		{
			ZtreeEntity commonlyUsedZtreeEntity = generateCommonlyUsedTableZtreeEntity(createUserId, recordChartConfigZtreeEntityList);
			ztree.add(commonlyUsedZtreeEntity);
		}
		//设置第一层记录表分类数据的Children（即对应的第二层记录表分类数据列表）
		for(RecordChartClassify recordChartClassify : firstGradeList)
		{
			ZtreeEntity ztreeEntity = recordChartClassify.toZtree();
			if(secondGradeMap.containsKey(recordChartClassify.getId()))
			{
				ztreeEntity.setChildren(secondGradeMap.get(recordChartClassify.getId()));
			}
			ztree.add(ztreeEntity);
		}
		return ztree;
	}

	//获取第二层记录表分类数据Id和对应第三层记录表配置实体列表数据(输入第三层记录表配置列表)
	private Map<String, List<RecordChartConfig>> getClassifyIdEntityListMap(List<RecordChartConfig> recordChartConfigList)
	{
		Map<String, List<RecordChartConfig>> classifyIdEntityListMap = new HashMap<>();
		for(RecordChartConfig recordChartConfig : recordChartConfigList)
		{
			//第三层记录表配置所对应的第二层记录表分类数据Ids
			String classifyIds = recordChartConfig.getClassifyIds();
			String[] classifyIdArr = classifyIds.split(Util.str.COMMA);
			for(String classifyId : classifyIdArr)
			{
				if(!classifyIdEntityListMap.containsKey(classifyId))
				{
					List<RecordChartConfig> chartConfigList = new ArrayList<>();
					chartConfigList.add(recordChartConfig);
					classifyIdEntityListMap.put(classifyId, chartConfigList);
				}
				else
				{
					classifyIdEntityListMap.get(classifyId).add(recordChartConfig);
				}
			}
		}
		return classifyIdEntityListMap;
	}

	//获取第二层记录表分类数据的子数据（第三层记录表配置实体）
	private List<ZtreeEntity> getSecondRecordChartClassifyChildren(RecordChartClassify recordChartClassify, List<RecordChartConfig> recordChartConfigList,
																   Map<String, List<TableCode>> configIdTableCodeListMap)
	{
		List<ZtreeEntity> ztreeEntityList = new ArrayList<>();
		//第三层记录表配置实体列表
		for(RecordChartConfig recordChartConfig : recordChartConfigList)
		{
			ZtreeEntity ztreeEntity = recordChartConfig.toZtree();
			//获取对应表编码
			List<TableCode> tableCodeList = configIdTableCodeListMap.get(recordChartConfig.getId());
			String codes = "";
			if(Util.blank.isNotBlank(tableCodeList))
			{
				codes = tableCodeList.stream().map(TableCode::getTableCode).collect(Collectors.joining(" "));
			}
			//节点名称为：（表编码拼接 + 表名称）或表名称
			String text = Util.blank.isNotBlank(codes) ? codes + recordChartConfig.getTableName() : recordChartConfig.getTableName();
			ztreeEntity.setText(text);
			//code值为表名
			ztreeEntity.setCode(recordChartConfig.getTableName());
			//类型为模板
			ztreeEntity.setType(recordChartConfig.getTemplate());
			//设置ParentId为第二层记录表分类数据Id
			ztreeEntity.setParentId(recordChartClassify.getId());
			//设置ParentIds为第二层记录表分类数据ParentIds + 第二层记录表分类数据Id
			ztreeEntity.setParentIds(recordChartClassify.getParentIds() + Util.str.COMMA + recordChartClassify.getId());
			ztreeEntityList.add(ztreeEntity);
		}
		return ztreeEntityList;
	}

	//获取第三层记录表配置实体Id和对应ZtreeEntity的Map
	private Map<String, ZtreeEntity> getRecordChartConfigIdZtreeEntityMap(List<ZtreeEntity> recordChartConfigZtreeEntityList)
	{
		Map<String, ZtreeEntity> map = new HashMap<>();
		//重复只取最先放入
		for(ZtreeEntity ztreeEntity : recordChartConfigZtreeEntityList)
		{
			map.putIfAbsent(ztreeEntity.getId(), ztreeEntity);
		}
		return map;
	}

	//获取常用表的ZtreeEntity数据（每个用户不一样）
	private ZtreeEntity generateCommonlyUsedTableZtreeEntity(String createUserId, List<ZtreeEntity> recordChartConfigZtreeEntityList)
	{
		//获取用户创建的试验检测数据倒序排列
		List<RecordReview> recordReviewList = recordReviewRepository.findByCreateUserIdOrderByUpdateDateDesc(createUserId);
		//常用表按使用时间：记录表配置Id
		Set<String> timeCommonlyUsedSet = new LinkedHashSet<>();
		//常用表按使用次数：记录表配置Id和使用次数Map
		Map<String, Integer> countCommonlyUsedMap = new HashMap<>();
		//第三层记录表配置实体Id和对应ZtreeEntity的Map
		Map<String, ZtreeEntity> chartConfigIdZtreeEntityMap = getRecordChartConfigIdZtreeEntityMap(recordChartConfigZtreeEntityList);
		//统计数据
		for(RecordReview recordReview : recordReviewList)
		{
			String recordChartConfigId = recordReview.getRecordChartConfigId();
			//常用表按使用时间
			timeCommonlyUsedSet.add(recordChartConfigId);
			//常用表按使用次数
			if(!countCommonlyUsedMap.containsKey(recordChartConfigId))
			{
				countCommonlyUsedMap.put(recordChartConfigId, 0);
			}
			else
			{
				Integer count = countCommonlyUsedMap.get(recordChartConfigId);
				countCommonlyUsedMap.put(recordChartConfigId, ++count);
			}
		}

		//第一层节点：常用表
		ZtreeEntity oneGradeZtreeEntity = new ZtreeEntity();
		oneGradeZtreeEntity.setId(Util.uuid.uuid());
		oneGradeZtreeEntity.setText("常用表");
		oneGradeZtreeEntity.setParentId(Constant.entity.ROOT);
		oneGradeZtreeEntity.setParentIds(Constant.entity.ROOT);
		oneGradeZtreeEntity.setGrade(1L);

		//第二层节点：按使用时间
		ZtreeEntity timeTwoGradeZtreeEntity = new ZtreeEntity();
		timeTwoGradeZtreeEntity.setId(Util.uuid.uuid());
		timeTwoGradeZtreeEntity.setText("按使用时间");
		timeTwoGradeZtreeEntity.setParentId(oneGradeZtreeEntity.getId());
		timeTwoGradeZtreeEntity.setParentIds(oneGradeZtreeEntity.getParentIds() + "," + oneGradeZtreeEntity.getId());
		timeTwoGradeZtreeEntity.setGrade(2L);
		if(Util.blank.isNotBlank(recordReviewList))
		{
			//获取子节点数据
			List<ZtreeEntity> timeTwoGradeZtreeEntityChildren = generateTimeTwoGradeZtreeEntityChildren(timeTwoGradeZtreeEntity, timeCommonlyUsedSet,
					chartConfigIdZtreeEntityMap);
			timeTwoGradeZtreeEntity.setChildren(timeTwoGradeZtreeEntityChildren);
		}

		//第二层节点：按使用次数
		ZtreeEntity countTwoGradeZtreeEntity = new ZtreeEntity();
		countTwoGradeZtreeEntity.setId(Util.uuid.uuid());
		countTwoGradeZtreeEntity.setText("按使用次数");
		countTwoGradeZtreeEntity.setParentId(oneGradeZtreeEntity.getId());
		countTwoGradeZtreeEntity.setParentIds(oneGradeZtreeEntity.getParentIds() + "," + oneGradeZtreeEntity.getId());
		countTwoGradeZtreeEntity.setGrade(2L);
		if(Util.blank.isNotBlank(recordReviewList))
		{
			//获取子节点数据
			List<ZtreeEntity> countTwoGradeZtreeEntityChildren = generateCountTwoGradeZtreeEntityChildren(countTwoGradeZtreeEntity, countCommonlyUsedMap,
					chartConfigIdZtreeEntityMap);
			countTwoGradeZtreeEntity.setChildren(countTwoGradeZtreeEntityChildren);
		}

		//设置第一层的子节点（即第二层）
		List<ZtreeEntity> oneGradeChildrenList = new ArrayList<>();
		oneGradeChildrenList.add(timeTwoGradeZtreeEntity);
		oneGradeChildrenList.add(countTwoGradeZtreeEntity);
		oneGradeZtreeEntity.setChildren(oneGradeChildrenList);

		return oneGradeZtreeEntity;
	}

	//生成常用表按时间顺序的子节点
	private List<ZtreeEntity> generateTimeTwoGradeZtreeEntityChildren(ZtreeEntity timeTwoGradeZtreeEntity, Set<String> timeCommonlyUsedSet,
																	  Map<String, ZtreeEntity> chartConfigIdZtreeEntityMap)
	{
		List<ZtreeEntity> childrenList = new ArrayList<>();
		for(String recordChartConfigId : timeCommonlyUsedSet)
		{
			ZtreeEntity ztreeEntity = new ZtreeEntity();
			//获取对应第三层记录表配置ZtreeEntity
			ZtreeEntity z = chartConfigIdZtreeEntityMap.get(recordChartConfigId);
			if(Util.blank.isNotBlank(z))
			{
				BeanUtils.copyProperties(z, ztreeEntity, "parentId", "parentIds");
				ztreeEntity.setParentId(timeTwoGradeZtreeEntity.getId());
				ztreeEntity.setParentIds(timeTwoGradeZtreeEntity.getParentIds() + "," + timeTwoGradeZtreeEntity.getId());
				childrenList.add(ztreeEntity);
			}
		}
		return childrenList;
	}

	//生成常用表按使用次数顺序的子节点
	private List<ZtreeEntity> generateCountTwoGradeZtreeEntityChildren(ZtreeEntity countTwoGradeZtreeEntity, Map<String, Integer> countCommonlyUsedMap,
																	   Map<String, ZtreeEntity> chartConfigIdZtreeEntityMap)
	{
		//map按次数排序
		List<Map.Entry<String,Integer>> list = new ArrayList<>(countCommonlyUsedMap.entrySet());
		list.sort((o1, o2) -> o2.getValue() - o1.getValue());
		List<ZtreeEntity> childrenList = new ArrayList<>();
		for(Map.Entry<String,Integer> entry : list)
		{
			ZtreeEntity ztreeEntity = new ZtreeEntity();
			//获取对应第三层记录表配置ZtreeEntity
			ZtreeEntity z = chartConfigIdZtreeEntityMap.get(entry.getKey());
			if(Util.blank.isNotBlank(z))
			{
				BeanUtils.copyProperties(z, ztreeEntity, "parentId", "parentIds");
				ztreeEntity.setParentId(countTwoGradeZtreeEntity.getId());
				ztreeEntity.setParentIds(countTwoGradeZtreeEntity.getParentIds() + "," + countTwoGradeZtreeEntity.getId());
				childrenList.add(ztreeEntity);
			}
		}
		return childrenList;
	}

	@Override
	public void updateRecordReviewStatus(String id, String status)
	{
		recordReviewRepository.updateStatusById(id, status, Constant.operate.YES);
	}

	@Override
	public void removeByTaskRegisterIdIn(List<String> taskRegisterIdList)
	{
		recordReviewRepository.removeByTaskRegisterIdIn(taskRegisterIdList);
	}

	@Override
	public List<RecordReview> findByTaskRegisterId(String taskRegisterId)
	{
		return recordReviewRepository.findByTaskRegisterId(taskRegisterId);
	}

	@Override
	public List<RecordReview> findByTaskRegisterIdIn(List<String> taskRegisterIdList)
	{
		return recordReviewRepository.findByTaskRegisterIdIn(taskRegisterIdList);
	}

	@Override
	public List<RecordReview> findByTaskRegisterIdOrderByRecordCode(String taskRegisterId)
	{
		return recordReviewRepository.findByTaskRegisterIdOrderByRecordCode(taskRegisterId,Constant.operate.YES);
	}

	@Override
	public Page<RecordReview> listJsonTable(String instrumentCode, String userNames, String record, String review,
											String recordDateStart, String recordDateEnd, Pageable pageable)
	{
		StringBuilder condition = new StringBuilder();
		String search = "";
		//查询条件：记录编号
		if (Util.blank.isNotBlank(instrumentCode))
		{
			condition.append("instrumentCode like '%").append(instrumentCode.trim()).append("%' and ");
		}
		if (Util.blank.isNotBlank(record))
		{
			condition.append("record like '%").append(record.trim()).append("%' and ");
		}
		if (Util.blank.isNotBlank(review))
		{
			condition.append("review like '%").append(review.trim()).append("%' and ");
		}
		//查询条件：状态
		if (Util.blank.isNotBlank(userNames))
		{
			List<String> list = StrUtil.split(userNames, ',');
			condition.append("userNames in ('").append(StrUtil.join("','", list)).append("') and ");
		}
		//查询条件：记录日期-起
		if (Util.blank.isNotBlank(recordDateStart))
		{
			String start = recordDateStart + " 00:00:00";
			condition.append("recordDate >= '").append(start).append("' and ");
		}
		//查询条件：记录日期-止
		if (Util.blank.isNotBlank(recordDateEnd))
		{
			String end = recordDateEnd + " 23:59:59";
			condition.append("recordDate <= '").append(end).append("' and ");
		}
		Page<RecordReview>  page = fuzzySearch(search, pageable, condition.toString(), null, null);

		return page;
	}

	@Override
	public void updateInstrumentCode(String id, String instrumentCode)
	{
		if(Util.blank.isNotBlank(id))
		{
			recordReviewRepository.updateInstrumentCode(id, instrumentCode);
		}
	}

	@Override
	public void updateTaskRegisterName(String taskRegisterId, String taskRegisterName)
	{
		if(Util.blank.isNotBlank(taskRegisterId))
		{
			recordReviewRepository.updateTaskRegisterName(taskRegisterId, taskRegisterName);
		}
	}

	@Override
	public void updateProjectName(String projectId, String projectName)
	{
		if(Util.blank.isNotBlank(projectId))
		{
			recordReviewRepository.updateProjectName(projectId, projectName);
		}
	}

	@Override
	public boolean isExistRecordReview(List<String> taskRegisterIdList)
	{
		return Util.blank.isNotBlank(recordReviewRepository.findByTaskRegisterIdIn(taskRegisterIdList));
	}

	@Override
	public List<RecordReview> saveAll(List<RecordReview> recordReviewList)
	{
		return this.recordReviewRepository.saveAll(recordReviewList);
	}

	@Override
	public void deleteByProjectRegisterIds(List<String> projectIds) {
		this.recordReviewRepository.deleteByProjectRegisterIds(projectIds);
	}

	@Override
	public ImportResultVo importExcel(String recordReviewId, MultipartFile multipartFile)
	{
		//导入结果汇总
		ImportResultVo importResultVo = new ImportResultVo();
		//导入失败行号和原因列表
		List<ImportResult> resultList = new ArrayList<>();
		// lineList是获取到的每一行的值(每个list里面包含了一行所有列的数据)
		List<List<Object>> lineList = new ArrayList<>();
		try
		{
			lineList = ExcelUtils.readExcel(ExcelInUtils.getWorkbookFromExcel(multipartFile), 0);
			Iterator<List<Object>> listIterator = lineList.iterator();
			while(listIterator.hasNext())
			{
				List<Object> objectList = listIterator.next();
				if(BaseUtils.blank.isNotBlank(objectList))
				{
					int blankNum = 0;
					for (Object object : objectList)
					{
						if(Util.blank.isBlank(object) || "".equals(object))
						{
							blankNum++;
						}
					}
					// 如果一行所有数据都是空，则删除这一行
					if(blankNum == objectList.size())
					{
						listIterator.remove();
					}
				}
				else
				{
					System.out.println("存在空白行");
				}
			}
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
		String objId = "";
		String type = "";
		// 根据BusinessTableEnum类中template值(记录配置表中的表模板字段)
		RecordReview recordReview = this.getOne(recordReviewId);
		RecordChartConfig recordChartConfig = this.recordChartConfigService.getOne(recordReview.getRecordChartConfigId());
		String entityName = BusinessTableEnum.getEntityName(recordChartConfig.getTemplate());
		Integer rowTotal = BusinessTableEnum.getRowTotal(entityName);
		if(!"BridgeTechnicalCondition".equals(entityName) && !"TunnelTechnicalStatus".equals(entityName) && !"CulvertTechnicalStatus".equals(entityName))
		{
			importResultVo.setFailMsg(ImportResultVo.FAIL_MSG_NOT_SUPPORT);
			return importResultVo;
		}
		// 获取检测单位名称
		CompanyInfo companyInfo = this.companyInfoService.getCompanyInfo();
		String companyName = "";
		if(Util.blank.isNotBlank(companyInfo))
		{
			companyName = companyInfo.getCompanyName();
		}
		// 符合最少8行，且从第8行开始有18列的表格才能导入，否则提示"导入格式有误，请按【记录表查询】模块【导出数据】的表格格式进行导入"
		if(BaseUtils.blank.isNotBlank(lineList) && lineList.size() >= 8 && lineList.get(7).size() == 18)
		{
			recordReview.setRecordDate(this.parseDate(String.valueOf(lineList.get(6).get(1))));
			recordReview = this.saveOrUpdate(recordReview);
			// 分三类：
			switch(entityName)
			{
				// 桥梁
				case "BridgeTechnicalCondition":
					this.removeRecordReviewTable(recordReviewId);
					BridgeTechnicalCondition bridgeTechnicalCondition = this.saveBridgeTechnicalCondition(recordReviewId, rowTotal, lineList, companyName);
					objId = bridgeTechnicalCondition.getId();
					type = BridgeTechnicalCondition.class.getSimpleName();
					break;
				// 隧道
				case "TunnelTechnicalStatus":
					this.removeRecordReviewTable(recordReviewId);
					TunnelTechnicalStatus tunnelTechnicalStatus = this.saveTunnelTechnicalStatus(recordReviewId, rowTotal, lineList, companyName);
					objId = tunnelTechnicalStatus.getId();
					type = TunnelTechnicalStatus.class.getSimpleName();
					break;
				// 涵洞
				case "CulvertTechnicalStatus":
					this.removeRecordReviewTable(recordReviewId);
					CulvertTechnicalStatus culvertTechnicalStatus = this.saveCulvertTechnicalStatus(recordReviewId, rowTotal, lineList, companyName);
					objId = culvertTechnicalStatus.getId();
					type = CulvertTechnicalStatus.class.getSimpleName();
					break;
				default:
					return importResultVo;
			}
			if(BaseUtils.blank.isNotBlank(objId) && BaseUtils.blank.isNotBlank(type))
			{
				// 检测记录和数据表关联
				RecordReviewTable recordReviewTable = new RecordReviewTable();
				recordReviewTable.setRecordReviewId(recordReviewId);
				recordReviewTable.setObjId(objId);
				recordReviewTable.setType(type);
				this.recordReviewTableService.saveOrUpdate(recordReviewTable);
			}
			//导入失败行号和原因
			importResultVo.setImportResultList(resultList);
		}
		else
		{
			importResultVo.setFailMsg(ImportResultVo.FAIL_MSG_FORMAT_ERROR);
		}
		return importResultVo;
	}

	@Override
	public void removeRecordReview(String ids)
	{
		// 删除检测记录
		List<String> idList = StrUtil.split(ids, ",");
		this.removeByIds(idList);
		// 删除检测记录数据关联表
		List<RecordReviewTable> recordReviewTableList = this.recordReviewTableService.findByRecordReviewIdIn(idList);
		for (RecordReviewTable recordReviewTable : recordReviewTableList)
		{
			this.recordReviewTableService.remove(recordReviewTable);
			// 分三类：
			switch(recordReviewTable.getType())
			{
				// 桥梁
				case "BridgeTechnicalCondition":
					this.bridgeTechnicalConditionService.remove(recordReviewTable.getObjId());
					List<BridgeTechnicalConditionRow> bridgeTechnicalConditionRowList = this.bridgeTechnicalConditionRowService.findByRecordReviewIdAndRowParentId(recordReviewTable.getRecordReviewId(), recordReviewTable.getObjId());
					for (BridgeTechnicalConditionRow bridgeTechnicalConditionRow : bridgeTechnicalConditionRowList)
					{
						this.bridgeTechnicalConditionRowService.remove(bridgeTechnicalConditionRow);
					}
					break;
				// 隧道
				case "TunnelTechnicalStatus":
					this.tunnelTechnicalStatusService.remove(recordReviewTable.getObjId());
					List<TunnelTechnicalStatusRow> tunnelTechnicalStatusRowList = this.tunnelTechnicalStatusRowService.findByRecordReviewIdAndRowParentId(recordReviewTable.getRecordReviewId(), recordReviewTable.getObjId());
					for (TunnelTechnicalStatusRow tunnelTechnicalStatusRow : tunnelTechnicalStatusRowList)
					{
						this.tunnelTechnicalStatusRowService.remove(tunnelTechnicalStatusRow);
					}
					break;
				// 涵洞
				case "CulvertTechnicalStatus":
					this.culvertTechnicalStatusService.remove(recordReviewTable.getObjId());
					List<CulvertTechnicalStatusRow> culvertTechnicalStatusRowList = this.culvertTechnicalStatusRowService.findByRecordReviewIdAndRowParentId(recordReviewTable.getRecordReviewId(), recordReviewTable.getObjId());
					for (CulvertTechnicalStatusRow culvertTechnicalStatusRow : culvertTechnicalStatusRowList)
					{
						this.culvertTechnicalStatusRowService.remove(culvertTechnicalStatusRow);
					}
					break;
				default:
					break;
			}
		}
	}

	/**
	  * 保存BridgeTechnicalCondition
	  * @author: yekuncai
	  * @date: 2023/2/20 15:35
	  * @param recordReviewId 检测记录id
	  * @param lineList excel数据
	  * @param deptName
	  * @return:
	  */
	private BridgeTechnicalCondition saveBridgeTechnicalCondition(String recordReviewId, Integer rowTotal, List<List<Object>> lineList, String deptName)
	{
		BridgeTechnicalCondition bridgeTechnicalCondition = new BridgeTechnicalCondition();
		bridgeTechnicalCondition.setRecordReviewId(recordReviewId);
		// 检测单位名称
		bridgeTechnicalCondition.setDeptName(deptName);
		// 桥梁名称
		if(lineList.get(1).size() >= 2)
		{
			bridgeTechnicalCondition.setBridgeName(this.parseObjectToString(lineList.get(1).get(1)));
		}
		// 线路名称
		if(lineList.get(2).size() >= 2)
		{
			bridgeTechnicalCondition.setRouteName(this.parseObjectToString(lineList.get(2).get(1)));
		}
		// 委托/任务编号
		if(lineList.get(3).size() >= 2)
		{
			bridgeTechnicalCondition.setTaskNumber(this.parseObjectToString(lineList.get(3).get(1)));
		}
		// 仪器编号会存在多个
		List<Object> instrumentNameList = lineList.get(4);
		String instrumentName = "";
		String instrumentNameTmp = "";
		for(int len=1; len < instrumentNameList.size(); len++)
		{
			instrumentNameTmp = this.parseObjectToString(instrumentNameList.get(len));
			if(BaseUtils.blank.isNotBlank(instrumentNameTmp))
			{
				instrumentName += instrumentNameTmp + ",";
			}
		}
		// 仪器名称及编号
		if(Util.blank.isNotBlank(instrumentName))
		{
			bridgeTechnicalCondition.setInstrumentName(instrumentName.substring(0, instrumentName.length() - 1));
		}
		// 检测环境
		if(lineList.get(5).size() >= 2)
		{
			bridgeTechnicalCondition.setDetectEnvironment(this.parseObjectToString(lineList.get(5).get(1)));
		}
		// 检测日期
		if(lineList.get(6).size() >= 2)
		{
			bridgeTechnicalCondition.setDetectDate(this.parseDate(String.valueOf(lineList.get(6).get(1))));
		}
		bridgeTechnicalCondition = this.bridgeTechnicalConditionService.saveOrUpdate(bridgeTechnicalCondition);

		// 列表头
		List<Object> columnHeadLine = lineList.get(7);
		Map<Integer, String> numAndcolumnHeadMap = new HashMap<>();
		for(int len=0; len < columnHeadLine.size(); len++)
		{
			numAndcolumnHeadMap.put(len, String.valueOf(columnHeadLine.get(len)));
		}
		Integer pageNo = 1;
		Integer rowNo = 1;
		Long sortOrder = 1L;
		// 遍历数据行
		for(int len=8; len < lineList.size(); len++)
		{
			List<Object> columnList = lineList.get(len);
			if(BaseUtils.blank.isBlank(columnList))
			{
				continue;
			}
			BridgeTechnicalConditionRow bridgeTechnicalConditionRow = new BridgeTechnicalConditionRow();
			bridgeTechnicalConditionRow.setRecordReviewId(recordReviewId);
			bridgeTechnicalConditionRow.setRowParentId(bridgeTechnicalCondition.getId());
			// 构件名称
			if(columnList.size() >= 2)
			{
				bridgeTechnicalConditionRow.setComponentName(this.parseObjectToString(columnList.get(1)));
			}
			// 构件编号
			if(columnList.size() >= 3)
			{
				bridgeTechnicalConditionRow.setComponentNo(this.parseObjectToString(columnList.get(2)));
			}
			// 病害类型
			if(columnList.size() >= 4)
			{
				bridgeTechnicalConditionRow.setDiseaseType(this.parseObjectToString(columnList.get(3)));
			}
			// 位置及描述
			if(columnList.size() >= 5)
			{
				bridgeTechnicalConditionRow.setPosition(this.parseObjectToString(columnList.get(4)));
			}
			// 从第6-12行，选择有值的两个设置特征参数1,2；面积、长度、宽度、高差、角度、厚度、深度、重要性，如果它值为"/"，忽略
			for(int columnLen=5; columnLen < 12; columnLen++)
			{
				if(columnList.size() >= (columnLen+1))
				{
					String columnValue = this.parseObjectToString(columnList.get(columnLen));
					if(BaseUtils.blank.isNotBlank(columnValue) && BaseUtils.blank.isBlank(bridgeTechnicalConditionRow.getFeatureOne()))
					{
						// 特征参数1
						bridgeTechnicalConditionRow.setFeatureOne(numAndcolumnHeadMap.get(columnLen));
						// 值1
						bridgeTechnicalConditionRow.setValueOne(columnValue);
					}
					else if(BaseUtils.blank.isNotBlank(columnValue) && BaseUtils.blank.isBlank(bridgeTechnicalConditionRow.getFeatureTwo()))
					{
						// 特征参数2
						bridgeTechnicalConditionRow.setFeatureTwo(numAndcolumnHeadMap.get(columnLen));
						// 值2
						bridgeTechnicalConditionRow.setValueTwo(columnValue);
					}
				}
			}
			// 重要性
			if(columnList.size() >= 13)
			{
				bridgeTechnicalConditionRow.setImportance(this.parseObjectToString(columnList.get(12)));
			}
			// 标度
			if(columnList.size() >= 14)
			{
				bridgeTechnicalConditionRow.setScale(this.parseObjectToString(columnList.get(13)));
			}
			// 趋势
			if(columnList.size() >= 15)
			{
				bridgeTechnicalConditionRow.setTrend(this.parseObjectToString(columnList.get(14)));
			}
			// 是否新增
			if(columnList.size() >= 16)
			{
				bridgeTechnicalConditionRow.setIsAdd(this.parseObjectToString(columnList.get(15)));
			}
			// 照片编号，不导入
			if(columnList.size() >= 17)
			{
				bridgeTechnicalConditionRow.setPhotoNo(this.parseObjectToString(columnList.get(16)));
			}
			// 图片编号，不导入
			if(columnList.size() >= 18)
			{
				bridgeTechnicalConditionRow.setPictureNo(this.parseObjectToString(columnList.get(17)));
			}
			bridgeTechnicalConditionRow.setPageNo(pageNo);
			bridgeTechnicalConditionRow.setRowNo(rowNo);
			// 满一页要换行
			if(rowNo == rowTotal)
			{
				pageNo++;
				rowNo = 1;
			}
			else
			{
				rowNo++;
			}
			bridgeTechnicalConditionRow.setSortOrder(sortOrder++);
			this.bridgeTechnicalConditionRowService.saveOrUpdate(bridgeTechnicalConditionRow);
		}
		bridgeTechnicalCondition.setTotalPage(pageNo);
		bridgeTechnicalCondition = this.bridgeTechnicalConditionService.saveOrUpdate(bridgeTechnicalCondition);
		return bridgeTechnicalCondition;
	}

	/**
	  * 保存TunnelTechnicalStatus
	  * @author: yekuncai
	  * @date: 2023/2/20 15:35
	  * @param recordReviewId 检测记录id
	  * @param lineList excel数据
	  * @param deptName
	  * @return:
	  */
	private TunnelTechnicalStatus saveTunnelTechnicalStatus(String recordReviewId, Integer rowTotal, List<List<Object>> lineList, String deptName)
	{
		TunnelTechnicalStatus tunnelTechnicalStatus = new TunnelTechnicalStatus();
		tunnelTechnicalStatus.setRecordReviewId(recordReviewId);
		// 检测单位名称
		tunnelTechnicalStatus.setDeptName(deptName);
		// 桥梁名称
		if(lineList.get(1).size() >= 2)
		{
			tunnelTechnicalStatus.setTunnelName(this.parseObjectToString(lineList.get(1).get(1)));
		}
		// 线路名称
		if(lineList.get(2).size() >= 2)
		{
			tunnelTechnicalStatus.setLineName(this.parseObjectToString(lineList.get(2).get(1)));
		}
		// 委托/任务编号
		if(lineList.get(3).size() >= 2)
		{
			tunnelTechnicalStatus.setTaskCode(this.parseObjectToString(lineList.get(3).get(1)));
		}
		// 仪器编号会存在多个
		List<Object> instrumentCodeList = lineList.get(4);
		String instrumentCode = "";
		String instrumentCodeTmp = "";
		for(int len=1; len < instrumentCodeList.size(); len++)
		{
			instrumentCodeTmp = this.parseObjectToString(instrumentCodeList.get(len));
			if(BaseUtils.blank.isNotBlank(instrumentCodeTmp))
			{
				instrumentCode += instrumentCodeTmp + ",";
			}
		}
		// 仪器名称及编号
		if(Util.blank.isNotBlank(instrumentCode))
		{
			tunnelTechnicalStatus.setInstrumentCode(instrumentCode.substring(0, instrumentCode.length() - 1));
		}
		// 检测环境
		if(lineList.get(5).size() >= 2)
		{
			tunnelTechnicalStatus.setDetectInstrument(this.parseObjectToString(lineList.get(5).get(1)));
		}
		// 检测日期
		if(lineList.get(6).size() >= 2)
		{
			tunnelTechnicalStatus.setDetectDate(this.parseDate(String.valueOf(lineList.get(6).get(1))));
		}
		tunnelTechnicalStatus = this.tunnelTechnicalStatusService.saveOrUpdate(tunnelTechnicalStatus);

		// 列表头
		List<Object> columnHeadLine = lineList.get(7);
		Map<Integer, String> numAndcolumnHeadMap = new HashMap<>();
		for(int len=0; len < columnHeadLine.size(); len++)
		{
			numAndcolumnHeadMap.put(len, String.valueOf(columnHeadLine.get(len)));
		}
		Integer pageNo = 1;
		Integer rowNo = 1;
		// 遍历数据行
		Long sortOrder = 1L;
		for(int len=8; len < lineList.size(); len++)
		{
			List<Object> columnList = lineList.get(len);
			if(BaseUtils.blank.isBlank(columnList))
			{
				continue;
			}
			TunnelTechnicalStatusRow tunnelTechnicalStatusRow = new TunnelTechnicalStatusRow();
			tunnelTechnicalStatusRow.setRecordReviewId(recordReviewId);
			tunnelTechnicalStatusRow.setRowParentId(tunnelTechnicalStatus.getId());
			// 部件名称
			if(columnList.size() >= 2)
			{
				tunnelTechnicalStatusRow.setPartName(this.parseObjectToString(columnList.get(1)));
			}
			// 里程桩号
			if(columnList.size() >= 3)
			{
				tunnelTechnicalStatusRow.setMileage(this.parseObjectToString(columnList.get(2)));
			}
			// 病害类型
			if(columnList.size() >= 4)
			{
				tunnelTechnicalStatusRow.setDiseaseType(this.parseObjectToString(columnList.get(3)));
			}
			// 位置及描述
			if(columnList.size() >= 5)
			{
				tunnelTechnicalStatusRow.setPosition(this.parseObjectToString(columnList.get(4)));
			}
			// 从第6-12行，选择有值的两个设置特征参数1,2；面积、长度、宽度、高差、角度、厚度、深度、重要性，如果它值为"/"，忽略
			for(int columnLen=5; columnLen < 12; columnLen++)
			{
				if(columnList.size() >= (columnLen+1))
				{
					String columnValue = this.parseObjectToString(columnList.get(columnLen));
					if(BaseUtils.blank.isNotBlank(columnValue) && BaseUtils.blank.isBlank(tunnelTechnicalStatusRow.getFeatureOne()))
					{
						// 特征参数1
						tunnelTechnicalStatusRow.setFeatureOne(numAndcolumnHeadMap.get(columnLen));
						// 值1
						tunnelTechnicalStatusRow.setValueOne(columnValue);
					}
					else if(BaseUtils.blank.isNotBlank(columnValue) && BaseUtils.blank.isBlank(tunnelTechnicalStatusRow.getFeatureTwo()))
					{
						// 特征参数2
						tunnelTechnicalStatusRow.setFeatureTwo(numAndcolumnHeadMap.get(columnLen));
						// 值2
						tunnelTechnicalStatusRow.setValueTwo(columnValue);
					}
				}
			}
			// 重要性
			if(columnList.size() >= 13)
			{
				tunnelTechnicalStatusRow.setImportance(this.parseObjectToString(columnList.get(12)));
			}
			// 标度
			if(columnList.size() >= 14)
			{
				tunnelTechnicalStatusRow.setScale(this.parseObjectToString(columnList.get(13)));
			}
			// 趋势
			if(columnList.size() >= 15)
			{
				tunnelTechnicalStatusRow.setTrend(this.parseObjectToString(columnList.get(14)));
			}
			// 是否新增
			if(columnList.size() >= 16)
			{
				tunnelTechnicalStatusRow.setIsAdd(this.parseObjectToString(columnList.get(15)));
			}
			// 照片编号，不导入
			if(columnList.size() >= 17)
			{
				tunnelTechnicalStatusRow.setPhotoCode(this.parseObjectToString(columnList.get(16)));
			}
			// 图片编号，不导入
			if(columnList.size() >= 18)
			{
				tunnelTechnicalStatusRow.setImgCode(this.parseObjectToString(columnList.get(17)));
			}
			// 页数和行号
			tunnelTechnicalStatusRow.setPageNo(pageNo);
			tunnelTechnicalStatusRow.setRowNo(rowNo);
			// 满一页要换行
			if(rowNo == rowTotal)
			{
				pageNo++;
				rowNo = 1;
			}
			else
			{
				rowNo++;
			}
			tunnelTechnicalStatusRow.setSortOrder(sortOrder++);
			this.tunnelTechnicalStatusRowService.saveOrUpdate(tunnelTechnicalStatusRow);
		}
		tunnelTechnicalStatus.setTotalPage(pageNo);
		tunnelTechnicalStatus = this.tunnelTechnicalStatusService.saveOrUpdate(tunnelTechnicalStatus);
		return tunnelTechnicalStatus;
	}

	/**
	  * 保存saveCulvertTechnicalStatus
	  * @author: yekuncai
	  * @date: 2023/2/20 15:35
	  * @param recordReviewId 检测记录id
	  * @param lineList excel数据
	  * @param deptName
	  * @return:
	  */
	private CulvertTechnicalStatus saveCulvertTechnicalStatus(String recordReviewId, Integer rowTotal, List<List<Object>> lineList, String deptName)
	{
		CulvertTechnicalStatus culvertTechnicalStatus = new CulvertTechnicalStatus();
		culvertTechnicalStatus.setRecordReviewId(recordReviewId);
		// 检测单位名称
		culvertTechnicalStatus.setDeptName(deptName);
		// 涵洞名称
		if(lineList.get(1).size() >= 2)
		{
			culvertTechnicalStatus.setCulvertName(this.parseObjectToString(lineList.get(1).get(1)));
		}
		// 线路名称
		if(lineList.get(2).size() >= 2)
		{
			culvertTechnicalStatus.setLineName(this.parseObjectToString(lineList.get(2).get(1)));
		}
		// 委托/任务编号
		if(lineList.get(3).size() >= 2)
		{
			culvertTechnicalStatus.setTaskCode(this.parseObjectToString(lineList.get(3).get(1)));
		}
		// 仪器编号会存在多个
		List<Object> instrumentCodeList = lineList.get(4);
		String instrumentCode = "";
		String instrumentCodeTmp = "";
		for(int len=1; len < instrumentCodeList.size(); len++)
		{
			instrumentCodeTmp = this.parseObjectToString(instrumentCodeList.get(len));
			if(BaseUtils.blank.isNotBlank(instrumentCodeTmp))
			{
				instrumentCode += instrumentCodeTmp + ",";
			}
		}
		// 仪器名称及编号
		culvertTechnicalStatus.setInstrumentCode(instrumentCode.substring(0, instrumentCode.length() - 1));
		// 检测环境
		if(lineList.get(5).size() >= 2)
		{
			culvertTechnicalStatus.setDetectInstrument(this.parseObjectToString(lineList.get(5).get(1)));
		}
		// 检测日期
		if(lineList.get(6).size() >= 2)
		{
			culvertTechnicalStatus.setDetectDate(this.parseDate(String.valueOf(lineList.get(6).get(1))));
		}
		culvertTechnicalStatus = this.culvertTechnicalStatusService.saveOrUpdate(culvertTechnicalStatus);

		// 列表头
		List<Object> columnHeadLine = lineList.get(7);
		Map<Integer, String> numAndcolumnHeadMap = new HashMap<>();
		for(int len=0; len < columnHeadLine.size(); len++)
		{
			numAndcolumnHeadMap.put(len, String.valueOf(columnHeadLine.get(len)));
		}
		Integer pageNo = 1;
		Integer rowNo = 1;
		Long sortOrder = 1L;
		// 遍历数据行
		for(int len=8; len < lineList.size(); len++)
		{
			List<Object> columnList = lineList.get(len);
			if(BaseUtils.blank.isBlank(columnList))
			{
				continue;
			}
			CulvertTechnicalStatusRow culvertTechnicalStatusRow = new CulvertTechnicalStatusRow();
			culvertTechnicalStatusRow.setRecordReviewId(recordReviewId);
			culvertTechnicalStatusRow.setRowParentId(culvertTechnicalStatus.getId());
			// 构件名称
			if(columnList.size() >= 2)
			{
				culvertTechnicalStatusRow.setComponentName(this.parseObjectToString(columnList.get(1)));
			}
			// 构件编号
			if(columnList.size() >= 3)
			{
				culvertTechnicalStatusRow.setComponentCode(this.parseObjectToString(columnList.get(2)));
			}
			// 病害类型
			if(columnList.size() >= 4)
			{
				culvertTechnicalStatusRow.setDiseaseType(this.parseObjectToString(columnList.get(3)));
			}
			// 病害位置及描述
			if(columnList.size() >= 5)
			{
				culvertTechnicalStatusRow.setPosition(this.parseObjectToString(columnList.get(4)));
			}
			// 从第6-12行，选择有值的两个设置特征参数1,2；面积、长度、宽度、高差、角度、厚度、深度、重要性，如果它值为"/"，忽略
			for(int columnLen=5; columnLen < 12; columnLen++)
			{
				if(columnList.size() >= (columnLen+1))
				{
					String columnValue = this.parseObjectToString(columnList.get(columnLen));
					if(BaseUtils.blank.isNotBlank(columnValue) && BaseUtils.blank.isBlank(culvertTechnicalStatusRow.getFeatureOne()))
					{
						// 特征参数1
						culvertTechnicalStatusRow.setFeatureOne(numAndcolumnHeadMap.get(columnLen));
						// 值1
						culvertTechnicalStatusRow.setValueOne(columnValue);
					}
					else if(BaseUtils.blank.isNotBlank(columnValue) && BaseUtils.blank.isBlank(culvertTechnicalStatusRow.getFeatureTwo()))
					{
						// 特征参数2
						culvertTechnicalStatusRow.setFeatureTwo(numAndcolumnHeadMap.get(columnLen));
						// 值2
						culvertTechnicalStatusRow.setValueTwo(columnValue);
					}
				}
			}
			// 重要性
			if(columnList.size() >= 13)
			{
				culvertTechnicalStatusRow.setImportance(this.parseObjectToString(columnList.get(12)));
			}
			// 标度
			if(columnList.size() >= 14)
			{
				culvertTechnicalStatusRow.setScale(this.parseObjectToString(columnList.get(13)));
			}
			// 趋势
			if(columnList.size() >= 15)
			{
				culvertTechnicalStatusRow.setTrend(this.parseObjectToString(columnList.get(14)));
			}
			// 是否新增
			if(columnList.size() >= 16)
			{
				culvertTechnicalStatusRow.setIsAdd(this.parseObjectToString(columnList.get(15)));
			}
			// 照片编号，不导入
			if(columnList.size() >= 17)
			{
				culvertTechnicalStatusRow.setPhotoCode(this.parseObjectToString(columnList.get(16)));
			}
			// 图片编号，不导入
			if(columnList.size() >= 18)
			{
				culvertTechnicalStatusRow.setImgCode(this.parseObjectToString(columnList.get(17)));
			}
			// 页数和行号
			culvertTechnicalStatusRow.setPageNo(pageNo);
			culvertTechnicalStatusRow.setRowNo(rowNo);
			// 满一页要换行
			if(rowNo == rowTotal)
			{
				pageNo++;
				rowNo = 1;
			}
			else
			{
				rowNo++;
			}
			culvertTechnicalStatusRow.setSortOrder(sortOrder++);
			this.culvertTechnicalStatusRowService.saveOrUpdate(culvertTechnicalStatusRow);
		}
		culvertTechnicalStatus.setTotalPage(pageNo);
		culvertTechnicalStatus = this.culvertTechnicalStatusService.saveOrUpdate(culvertTechnicalStatus);
		return culvertTechnicalStatus;
	}

	/**
	  * string转date
	  * @author: yekuncai
	  * @date: 2023/2/20 15:55
	  * @param dateStr
	  * @return:
	  */
	private Date parseDate(String dateStr)
	{
		try
		{
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			if(dateStr.contains("-"))
			{
				return sdf.parse(dateStr);
			}
			else if(dateStr.contains("."))
			{
				sdf = new SimpleDateFormat("yyyy.MM.dd");
				return sdf.parse(dateStr);
			}
		}
		catch (ParseException e)
		{
			e.printStackTrace();
		}
		return null;
	}

	/**
	  * 将object转为string
	  * 如果是/、空字符串、null，则返回""
	  * @author: yekuncai
	  * @date: 2023/2/21 9:14
	  * @param object
	  * @return:
	  */
	private String parseObjectToString(Object object)
	{
		String str = String.valueOf(object);
		if("/".equals(str) || BaseUtils.blank.isBlank(str) || "null".equals(str))
		{
			return "";
		}
		else
		{
			return str;
		}
	}

	/**
	  * 导入前把旧关联数据删除
	  * @author: yekuncai
	  * @date: 2023/2/22 11:42
	  * @param recordReviewId
	  * @return:
	  */
	private void removeRecordReviewTable(String recordReviewId)
	{
		// 导入前把旧关联数据删除
		List<RecordReviewTable> recordReviewTableList = this.recordReviewTableService.findByRecordReviewId(recordReviewId);
		List<String> objIdList = new ArrayList<>();
		for (RecordReviewTable recordReviewTable : recordReviewTableList)
		{
			objIdList.add(recordReviewTable.getId());
			this.recordReviewTableService.remove(recordReviewTable);
		}
		// 删除历史修改痕迹
		List<ReviseRecord> reviseRecordList = this.reviseRecordService.findByObjIdIn(objIdList);
		for (ReviseRecord reviseRecord : reviseRecordList)
		{
			this.reviseRecordService.remove(reviseRecord);
		}
	}
}
