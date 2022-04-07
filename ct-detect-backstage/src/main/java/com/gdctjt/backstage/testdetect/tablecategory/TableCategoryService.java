package com.gdctjt.backstage.testdetect.tablecategory;

import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.ZtreeEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * app任务登记接口
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class TableCategoryService extends BackService<TableCategory> implements ITableCategoryService
{

	private final UseRecordRepository useRecordRepository;

	@Override
	public List<ZtreeEntity> getTree(String userId)
	{
		List<TableCategory> list = list();
		Map<String, TableCategory> categoryMap = list.stream().collect(Collectors.toMap(TableCategory::getId, c -> c));
		List<ZtreeEntity> tree = list.stream().map(TableCategory::toZtree).collect(Collectors.toList());
		if (StrUtil.isNotBlank(userId))
		{
			// 构造虚拟根节点
			String rooId = IdUtil.simpleUUID();
			ZtreeEntity offRoot = ZtreeEntity.builder().text("常用表").id(rooId).parentId(Constant.entity.ROOT).parentIds(Constant.entity.ROOT).build();
			String countId = IdUtil.simpleUUID();
			ZtreeEntity countRoot = ZtreeEntity.builder().text("按使用次数").id(countId).parentId(rooId).parentIds(Constant.entity.ROOT + "," + rooId).build();
			String timeId = IdUtil.simpleUUID();
			ZtreeEntity timeRoot = ZtreeEntity.builder().text("按使用时间").id(timeId).parentId(rooId).parentIds(Constant.entity.ROOT + "," + rooId).build();
			tree.add(0,timeRoot);
			tree.add(0,countRoot);
			tree.add(0,offRoot);
			List<UseRecord> records = useRecordRepository.findByUserId(userId);
			// 按时间降序排序
			Set<String> dateDescRecords = records.stream().sorted(Comparator.comparing(UseRecord::getCreateDate).reversed()).map(UseRecord::getTableCategoryId).collect(Collectors.toSet());
		  	for (String categoryId : dateDescRecords)
		  	{
				TableCategory taleCategory = categoryMap.get(categoryId);
				if(ObjectUtil.isNull(taleCategory))
				{
					continue;
				}
				ZtreeEntity entity = taleCategory.toZtree();
				entity.setParentId(timeId);
				entity.setParentId(timeRoot.getParentIds() + "," + timeRoot.getId());
				tree.add(entity);
			}
		  	// 统计各个表使用次数
			Map<String, Long> countMap = records.stream().collect(Collectors.groupingBy(UseRecord::getTableCategoryId, Collectors.counting()));
			List<Map.Entry<String,Long>> countList =new ArrayList<>(countMap.entrySet());
			countList.sort((Comparator<Map.Entry>) (e1, e2) ->
			{
				long v1 = (long) e1.getValue();
				long v2 = (long) e2.getValue();
				if (v1 == v2)
				{
					return 0;
				}
				return v1 > v2 ? 1 : 1;
			});
		  	for (Map.Entry<String, Long> entry : countList) {
				TableCategory taleCategory = categoryMap.get(entry.getKey());
				if(ObjectUtil.isNull(taleCategory))
				{
					continue;
				}
				ZtreeEntity entity = taleCategory.toZtree();
				entity.setParentId(countId);
				entity.setParentId(countRoot.getParentIds() + "," + countRoot.getId());
				tree.add(entity);
		  	}
		}
		return tree;
	}
}
