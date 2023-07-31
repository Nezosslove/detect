package com.gdctjt.backstage.sys.bs.dictionary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.gdctjt.backstage.core.commandLinerunner.init.DictionaryResourceInit;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.ZtreeEntity;
import com.gdctjt.core.service.BaseService;
import com.gdctjt.core.utils.TreeUtil;
import com.gdctjt.core.utils.Util;

import cn.hutool.core.util.StrUtil;


/**
 * 数据字典Service.
 * @author chenguang
 * @date 2019-08-03 12:10:31
 */
@Service
@Transactional
public class DictionaryService extends BaseService<Dictionary> implements IDictionaryService
{
	@Autowired
	private DictionaryRepository dictionaryRepository;
	@Autowired
	private DictionaryResourceInit dictionaryResourceInit;

	@Override
	public List<Dictionary> listByValue(String value)
	{
		String delFlag = Constant.operate.YES;
		String effectiveFlag = Constant.operate.YES;
		return this.dictionaryRepository.findByValueAndDelFlagAndEffectiveFlagOrderBySortOrderAsc(value, delFlag, effectiveFlag);
	}

	
	public Map<String, Object> getTree()
	{
		Map<String, Object> map = new HashMap<String, Object>();
		List<ZtreeEntity> list = new ArrayList<>();
		String delFlag = Constant.operate.YES;
		String effectiveFlag = Constant.operate.YES;
		List<Dictionary> listDictionary = dictionaryRepository.findByDelFlagAndEffectiveFlagOrderBySortOrderAsc(delFlag, effectiveFlag);
		if (Util.blank.isNotBlank(listDictionary))
		{
			// 编码值集合用于判断数据字典是否已经加入到返回的树集合中.
			Set<String> valueSet = new HashSet<>();
			for (Dictionary dictionary : listDictionary)
			{
				if (!valueSet.contains(dictionary.getValue()))
				{
					valueSet.add(dictionary.getValue());
					list.add(dictionary.toZtree());
				}
			}
		}
		list.add(ZtreeEntity.getRoot("数据字典"));
		map.put("list", TreeUtil.toTree(list));
		return map;
	}

	@Override
	public List<Dictionary> findAllByValue(String value)
	{
		String delFlag = Constant.operate.YES;
		return this.dictionaryRepository.findByValueAndDelFlagOrderBySortOrderAsc(value, delFlag);
	}

	@Override
	public List<Dictionary> findAllByValueOrderByDisplayNameAsc(String value)
	{
		return this.dictionaryRepository.findByValueAndDelFlagOrderByDisplayNameAsc(value, Constant.operate.YES);
	}

	@Override
	public int getCountByParentId(String parentId)
	{
		String delFlag = Constant.operate.YES;
		return this.dictionaryRepository.getCountByParentId(parentId, delFlag);
	}

	
	@Override
	public List<ZtreeEntity> getTreeByValue(String value)
	{
		List<ZtreeEntity> listZtreeEntity = new ArrayList<>();
		String delFlag = Constant.operate.YES;
		String effectiveFlag = Constant.operate.YES;
		List<Dictionary> listDictionary = dictionaryRepository.findByValueAndDelFlagAndEffectiveFlagOrderBySortOrderAsc(value, delFlag, effectiveFlag);
		if (Util.blank.isNotBlank(listDictionary))
		{

			for (Dictionary dictionary : listDictionary)
			{
				ZtreeEntity ztree = new ZtreeEntity();
				ztree.setId(dictionary.getId());
				ztree.setParentId(dictionary.getParentId());
				ztree.setText(dictionary.getDisplayName());
				ztree.setType(dictionary.getType());
				ztree.setCode(dictionary.getDisplayValue());
				listZtreeEntity.add(ztree);
			}
		}
		return listZtreeEntity;
	}

	@Override
	public List<Dictionary> getByDisplayName(String displayName)
	{
		List<Dictionary> list = new ArrayList<>();
		String delFlag = Constant.operate.YES;
		String[] strs = displayName.split(",");
		for(String str : strs)
		{
			Dictionary dictionary = this.dictionaryRepository.findByDisplayNameAndDelFlag(str, delFlag);
			list.add(dictionary);
		}
		return list;
	}

	@Override
	public List<ZtreeEntity> getPartTree(String value, boolean isContainItself)
	{
		List<ZtreeEntity> ztreeList = new ArrayList<>();
		List<Dictionary> list = this.listByValue(value);
		if(isContainItself)
		{
			ZtreeEntity root = list.get(0).toZtree();
			root.setIconSkin("ct-icon-home-blue");
			ztreeList.add(root);
		}
		List<Dictionary> listSub = this.listSub(list.get(0).getId());
		for(Dictionary dictionary : listSub)
		{
			ZtreeEntity ztree = dictionary.toZtree();
			ztree.setText(dictionary.getDisplayName());
			ztree.setCode(dictionary.getDisplayValue());
			ztreeList.add(ztree);
		}
		return ztreeList;
	}

	@Override
	public List<String> findAllDistinctValue() {
		return dictionaryRepository.findAllDistinctValue(Constant.operate.YES, "0");
	}

	
	@Override
	public Map<String, List<Dictionary>> findByIdsIncludingDel(List<String> idList) {
		List<String> allIds = new ArrayList<String>();
		for (String id : idList)
		{
			List<String> listIdTemp = this.getListIdIncludingDel(id);
			if(Util.blank.isNotBlank(listIdTemp))
			{
				allIds.addAll(listIdTemp);
			}
		}
		List<Dictionary> dictionaryList = dictionaryRepository.findByIdIn(allIds);
		Map<String, List<Dictionary>> map = dictionaryList.stream().collect(Collectors.groupingBy(Dictionary::getType,Collectors.toList()));
		return map;
	}

	@Override
	public List<Dictionary> findAllIndex() {
		return dictionaryRepository.findByDelFlagAndType(Constant.operate.YES, "1");
	}

	@Override
	public List<String> findAllDistinctValueByParentIdsContaining(String parentId) {
		return dictionaryRepository.findAllDistinctValueByParentIdsContaining(Constant.operate.YES,parentId);
	}

	@Override
	public List<Dictionary> findByParentIdsContainingAndTypeNot(String parentId) {
		return dictionaryRepository.findByDelFlagAndParentIdsContainingAndTypeNot(Constant.operate.YES,parentId,"1");
	}

	@Override
	public Dictionary save(Dictionary dictionary) throws Exception {
		dictionary = this.saveOrUpdate(dictionary);
		dictionaryResourceInit.updateDictionary(dictionary);
		dictionaryResourceInit.refreshDictionaryIndex(dictionary);
		if (dictionary.getParentIds().indexOf(Constant.dictionary.DATABASE_DICTIONARY_OPERATEBTN_ID) != -1)
		{ // 保存的数据字典对象是在操作按钮下面的数据，需要对redis中的操作按钮数据进行特定的更新操作（与权限相关）
			dictionaryResourceInit.refreshPermitBtn();
		}
		else if (dictionary.getValue().equals(Constant.authority.PUBLIC_RESOURCES))
		{ // 保存的数据字典对象是在公共模块请求下面的数据，需要对redis中的公共模块数据进行特定的更新操作（与权限相关）
			dictionaryResourceInit.refreshPublicPrefixUri();
		}
		else if(dictionary.getValue().equals(Constant.authority.PERMIT_ALL_URL)) 
		{ // 保存的数据字典对象是在公共模块请求下面的数据，需要对redis中的公共模块数据进行特定的更新操作（与权限相关）
			dictionaryResourceInit.refreshPermitAllResources();
		}
		return dictionary;
	}

	@Override
	public void removeDictionary(String nodeType, List<String> ids) {
		if (StrUtil.isNotBlank(nodeType) && nodeType.equals("0"))
		{
			Dictionary dictionary = dictionaryRepository.findById(ids.get(0)).get();
			List<Dictionary> list = this.findAllByValue(dictionary.getValue());
			ids = list.stream().map(Dictionary::getId).collect(Collectors.toList());
		}
		this.removeByIds(ids); // 包括所有下级的子节点也一并删除
		dictionaryResourceInit.deleteDictionary(ids);
	}

	@Override
	public boolean validateName(String name, String id) {
		Integer count = 0;
		if(StrUtil.isBlank(id))
		{ // 新增
			count= dictionaryRepository.countByNameAndDelFlag(name,Constant.operate.YES);
		}
		else
		{ // 更新
			count= dictionaryRepository.countByNameAndIdNotAndDelFlag(name,id,Constant.operate.YES);
		}
		return count == 0;
	}

	@Override
	public boolean validateValue(String value, String id) {
		Integer count = 0;
		if(StrUtil.isBlank(id))
		{ // 新增
			count= dictionaryRepository.countByValueAndDelFlag(value,Constant.operate.YES);
		}
		else
		{ // 更新
			count= dictionaryRepository.countByValueAndIdNotAndDelFlag(value,id,Constant.operate.YES);
		}
		return count == 0;
	}

	@Override
	public boolean validateDisplayName(String displayName,String value, String id) {
		boolean flag = false;
		if(StrUtil.isBlank(id))
		{ // 新增
			flag = dictionaryRepository.existsByDisplayNameAndValueAndDelFlag(displayName,value,Constant.operate.YES);
		}
		else
		{ // 更新
			flag = dictionaryRepository.existsByDisplayNameAndValueAndIdNotAndDelFlag(displayName,value,id,Constant.operate.YES);
		}
		return !flag;
	}

	@Override
	public boolean validateDisplayValue(String displayValue, String value, String id) {
		boolean flag = false;
		if(StrUtil.isBlank(id))
		{ // 新增
			flag = dictionaryRepository.existsByDisplayValueAndValueAndDelFlag(displayValue,value,Constant.operate.YES);
		}
		else
		{ // 更新
			flag = dictionaryRepository.existsByDisplayValueAndValueAndIdNotAndDelFlag(displayValue,value,id,Constant.operate.YES);
		}
		return !flag;
	}

	@Override
	public void refreshDataToRedis(String id) {
		Dictionary dictionary = dictionaryRepository.getOne(id);
		dictionaryResourceInit.refreshDictionaryByValue(dictionary.getValue());
	}

	@Override
	public Map<String, List<Dictionary>> getMapByValues(List<String> values)
	{
		List<Dictionary> list = dictionaryRepository.findByValueInAndDelFlagOrderBySortOrderAsc(values, Constant.operate.YES);
		return list.stream().collect(Collectors.groupingBy(Dictionary::getValue));
    }


	@Override
	public Page<Dictionary> listJson(String value, String search, Pageable pageable)
	{
		String condition = "value = '" + value + "' AND ";
		return fuzzySearch(search, pageable, condition, null, null);
	}

	@Override
	public Map<String, String> getMapByValue(String value) {
		List<Dictionary> dictionaryList = this.dictionaryRepository.findByValueAndDelFlagOrderBySortOrderAsc(value, Constant.operate.YES);
		return dictionaryList.stream().collect(Collectors.toMap(Dictionary::getDisplayValue,Dictionary::getDisplayName));
	}


	@Override
	public List<Dictionary> findByValues(List<String> values)
	{
		return this.dictionaryRepository.findByValueInAndDelFlagOrderBySortOrderAsc(values, Constant.operate.YES);
	}
}
