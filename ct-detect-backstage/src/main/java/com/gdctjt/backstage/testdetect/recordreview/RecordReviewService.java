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
			condition.append("recordDate >= '").append(recordDateStart).append("' and ");
		}
		//查询条件：记录日期-止
		if (Util.blank.isNotBlank(recordDateEnd))
		{
			condition.append("recordDate <= '").append(recordDateEnd).append("' and ");
		}
		return fuzzySearch(search, pageable, condition.toString(), null, null);
	}

	@Override
	public List<RecordReview> findByUserIdsLike(String userId)
	{
		return recordReviewRepository.findByUserIdsLike(userId);
	}

	@Override
	public List<ZtreeEntity> getTree()
	{
		//firstGradeList -> secondGradeList -> recordChartConfig -> TableCode
		List<ZtreeEntity> ztree = new ArrayList<>();
		//获取第一层记录表分类数据
		List<RecordChartClassify> firstGradeList = recordChartClassifyRepository.findByGrade(1L);
		//获取第二层记录表分类数据
		List<RecordChartClassify> secondGradeList = recordChartClassifyRepository.findByGrade(2L);
		//按编码排序
		firstGradeList = firstGradeList.stream().sorted(Comparator.comparing(RecordChartClassify::getCode, Comparator.nullsLast(String::compareTo))).collect(Collectors.toList());
		secondGradeList = secondGradeList.stream().sorted(Comparator.comparing(RecordChartClassify::getCode, Comparator.nullsLast(String::compareTo))).collect(Collectors.toList());
		//获取全部记录表配置实体数据
		List<RecordChartConfig> recordChartConfigList = recordChartConfigService.listByDelFlag(Constant.operate.YES);
		//记录表配置实体Id数据
		List<String> recordChartConfigIdList = recordChartConfigList.stream().map(RecordChartConfig::getId).collect(Collectors.toList());
		//获取表编号数据
		List<TableCode> tableCodeList = tableCodeRepository.findByRecordChartConfigIdIn(recordChartConfigIdList);
		//获取记录表配置实体Id和对应表编号数据列表数据
		Map<String, List<TableCode>> configIdTableCodeListMap = tableCodeList.stream().collect(Collectors.groupingBy(TableCode::getRecordChartConfigId));
		//获取第二层记录表分类数据Id和对应记录表配置实体列表数据
		Map<String, List<RecordChartConfig>> classifyIdEntityListMap = getClassifyIdEntityListMap(recordChartConfigList);
		//第一层记录表分类Id和对应的第二层记录表分类数据列表
		Map<String, List<ZtreeEntity>> secondGradeMap = new HashMap<>();
		for(RecordChartClassify recordChartClassify : secondGradeList)
		{
			//第二层记录表分类数据Id对应记录表配置实体列表
			List<RecordChartConfig> chartConfigList = classifyIdEntityListMap.get(recordChartClassify.getId());
			ZtreeEntity ztreeEntity = recordChartClassify.toZtree();
			if(Util.blank.isNotBlank(chartConfigList))
			{
				List<ZtreeEntity> secondRecordChartClassifyChildrenList = getSecondRecordChartClassifyChildren(recordChartClassify, chartConfigList,
						configIdTableCodeListMap);
				ztreeEntity.setChildren(secondRecordChartClassifyChildrenList);
			}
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

	//获取第二层记录表分类数据Id和对应记录表配置实体列表数据
	private Map<String, List<RecordChartConfig>> getClassifyIdEntityListMap(List<RecordChartConfig> recordChartConfigList)
	{
		Map<String, List<RecordChartConfig>> classifyIdEntityListMap = new HashMap<>();
		for(RecordChartConfig recordChartConfig : recordChartConfigList)
		{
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

	private List<ZtreeEntity> getSecondRecordChartClassifyChildren(RecordChartClassify recordChartClassify, List<RecordChartConfig> recordChartConfigList,
																   Map<String, List<TableCode>> configIdTableCodeListMap)
	{
		List<ZtreeEntity> ztreeEntityList = new ArrayList<>();
		for(RecordChartConfig recordChartConfig : recordChartConfigList)
		{
			ZtreeEntity ztreeEntity = recordChartConfig.toZtree();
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

	private ZtreeEntity generateCommonlyUsedTableZtreeEntity(String createUserId)
	{
		List<RecordReview> recordReviewList = recordReviewRepository.findByCreateUserIdOrderByUpdateDateDesc(createUserId);
		Set<String> timeCommonlyUsedSet = new LinkedHashSet<>();
		Map<String, Integer> countCommonlyUsedMap = new LinkedHashMap<>();
		Map<String, RecordReview> recordChartConfigIdEntityMap = new HashMap<>();
		for(RecordReview recordReview : recordReviewList)
		{
			String recordChartConfigId = recordReview.getRecordChartConfigId();
			timeCommonlyUsedSet.add(recordChartConfigId);
			recordChartConfigIdEntityMap.put(recordChartConfigId, recordReview);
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

		//第二层节点：按使用次数
		ZtreeEntity countTwoGradeZtreeEntity = new ZtreeEntity();
		countTwoGradeZtreeEntity.setId(Util.uuid.uuid());
		countTwoGradeZtreeEntity.setText("按使用次数");
		countTwoGradeZtreeEntity.setParentId(oneGradeZtreeEntity.getId());
		countTwoGradeZtreeEntity.setParentIds(oneGradeZtreeEntity.getParentIds() + "," + oneGradeZtreeEntity.getId());
		countTwoGradeZtreeEntity.setGrade(2L);

		//设置第一层子节点（即第二层）
		List<ZtreeEntity> oneGradeChildrenList = new ArrayList<>();
		oneGradeChildrenList.add(timeTwoGradeZtreeEntity);
		oneGradeChildrenList.add(countTwoGradeZtreeEntity);
		oneGradeZtreeEntity.setChildren(oneGradeChildrenList);

		return oneGradeZtreeEntity;
	}
}
