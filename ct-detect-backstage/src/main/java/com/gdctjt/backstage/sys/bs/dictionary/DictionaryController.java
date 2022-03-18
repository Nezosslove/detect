package com.gdctjt.backstage.sys.bs.dictionary;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.core.model.RestResult;

/**
 * 数据字典controller
 * @author chenguang </p>
 * @date 2020年9月23日上午10:44:43</p>
 */
@RestController
@RequestMapping("/sys/bs/dictionary")
@Api(tags = {"数据字典信息模块"})
public class DictionaryController extends BackController<Dictionary>
{
	@Autowired
	private IDictionaryService dictionaryService;

	@PostMapping(value = "getTree")
	@ApiOperation(value = "获取数据字典树形信息.")
	public RestResult<Map<String, Object>> getTree()
	{
		return RestResult.ok(dictionaryService.getTree());
	}

	@PostMapping(value = "list")
	@ApiOperation(value = "获取数据字典列表数据.")
	public RestResult<Map<String, Object>> listJson(String value)
	{
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("list", dictionaryService.findAllByValue(value));
		return RestResult.ok(map);
	}

	@PostMapping(value = "save")
	@ApiOperation(value = "保存或更新数据字典信息.")
	public RestResult<Map<String, Object>> save(@RequestBody Dictionary dictionary) throws Exception
	{
		Map<String, Object> map = new HashMap<String, Object>();
		dictionary = dictionaryService.save(dictionary);
		map.put("treeNode", dictionary.toZtree());
		if (dictionary.getType().equals("0"))
		{
			map.put("entity", dictionary);
		}
		return RestResult.ok(map);
	}

	@PostMapping(value = "show")
	@ApiOperation(value = "查看数据字典信息.")
	public RestResult<Map<String, Object>> show(String id) throws Exception
	{
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("entity", dictionaryService.getOne(id));
		return RestResult.ok(map);
	}

	@PostMapping(value = "edit")
	@ApiOperation(value = "编辑数据字典信息.")
	public RestResult<Map<String, Object>> edit(String id) throws Exception
	{
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("entity", dictionaryService.getOne(id));
		return RestResult.ok(map);
	}

	@SuppressWarnings("static-access")
	@PostMapping(value = "remove")
	@ApiOperation(value = "删除数据字典信息.")
	public RestResult<String> remove(@RequestBody Map<String, Object> map)
	{
		String type = (String) map.get("type");
		List<String> ids = JSON.parseArray(new JSONObject().toJSONString(map.get("list")), String.class);
		if (type.equals("tree"))
		{// 树节点删除需要判断是否为内容节点
			String nodeType = (String) map.get("nodeType");
			if (nodeType.equals("0"))
			{ // 内容节点需要特殊处理
				dictionaryService.removeDictionary(nodeType, ids);
			}
			else
			{
				dictionaryService.removeDictionary(null, ids);
			}
		}
		else
		{
			dictionaryService.removeDictionary(null, ids);
		}
		return RestResult.ok();
	}

	@PostMapping(value = "dragDrop")
	@ApiOperation(value = "拖拽字典信息.")
	public RestResult<String> dragDrop(String sourceId, String targetId, String moveType)
	{
		dragDropTreeTable(sourceId, targetId, moveType);
		dictionaryService.refreshDataToRedis(sourceId);
		return RestResult.ok();
	}

	@PostMapping(value = "validate/name")
	@ApiOperation(value = "验证目录节点名称唯一性.")
	public RestResult<Boolean> validateName(String name, String id)
	{
		return RestResult.ok(dictionaryService.validateName(name,id));
	}

	@PostMapping(value = "validate/value")
	@ApiOperation(value = "验证目录节点编码唯一性.")
	public RestResult<Boolean> validateValue(String value, String id)
	{
		return RestResult.ok(dictionaryService.validateValue(value,id));
	}

	@PostMapping(value = "validate/displayName")
	@ApiOperation(value = "验证显示值唯一性.")
	public RestResult<Boolean> validateDisplayName(String displayName, String value, String id)
	{
		return RestResult.ok(dictionaryService.validateDisplayName(displayName,value,id));
	}

	@PostMapping(value = "validate/displayValue")
	@ApiOperation(value = "验证隐藏值唯一性.")
	public RestResult<Boolean> validateDisplayValue(String displayValue, String value, String id)
	{
		return RestResult.ok(dictionaryService.validateDisplayValue(displayValue,value,id));
	}
}
