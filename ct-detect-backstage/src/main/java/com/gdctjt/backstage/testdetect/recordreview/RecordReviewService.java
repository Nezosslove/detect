package com.gdctjt.backstage.testdetect.recordreview;

import cn.hutool.core.util.StrUtil;
import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartclassify.RecordChartClassify;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartclassify.RecordChartClassifyRepository;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig.IRecordChartConfigService;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig.RecordChartConfig;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig.tablecode.TableCode;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig.tablecode.TableCodeRepository;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.ZtreeEntity;
import com.gdctjt.core.utils.Util;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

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

	@Override
	public Page<RecordReview> listJson(String search, String taskRegisterId, String recordCode, String status, String tableName, String userNames,
									   String recordDateStart, String recordDateEnd, Pageable pageable)
	{
		StringBuilder condition = new StringBuilder();
		//只显示指定任务登记（工程名称）的试验检测数据
		condition.append("taskRegisterId = '").append(taskRegisterId.trim()).append("' and ");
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
		//只显示指定任务登记（工程名称）的试验检测数据
		condition.append("taskRegisterId = '").append(taskRegisterId.trim()).append("' and ");
		//只显示检测人为用户的数据
		condition.append("userIds like '%").append(userId.trim()).append("%' and ");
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
	public List<RecordReview> findByTaskRegisterIdAndStatusOrderByRecordCode(String taskRegisterId,String status)
	{
		return recordReviewRepository.findByTaskRegisterIdAndStatusOrderByRecordCode(taskRegisterId,status,Constant.operate.YES);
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
}
