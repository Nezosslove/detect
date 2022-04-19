package com.gdctjt.backstage.sys.bs.dictionary;

import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.GridPageInfo;
import com.gdctjt.core.model.RestPageResult;
import com.gdctjt.core.utils.Util;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.core.model.RestResult;

import javax.validation.constraints.NotBlank;

/**
 * 数据字典controller
 * @author chenguang </p>
 * @date 2020年9月23日上午10:44:43</p>
 */
@RestController
@RequestMapping("/sys/bs/dictionary")
@Api(tags = {"数据字典信息模块"})
@Validated
public class DictionaryController extends BackController<Dictionary>
{
	@Autowired
	private IDictionaryService dictionaryService;

	@GetMapping(value = "/getTree")
	@ApiOperation(value = "获取数据字典树形信息.")
	public RestResult<Map<String, Object>> getTree()
	{
		return toOpExt(dictionaryService.getTree());
	}

	@PostMapping(value = "/list")
	@ApiOperation(value = "获取数据字典列表数据.")
	public RestPageResult listJson(@NotBlank String value, String search, GridPageInfo gridPageInfo)
	{
		if(Util.blank.isBlank(gridPageInfo.getSort()))
		{
			gridPageInfo.setSort("sortOrder");
			gridPageInfo.setDirection(Constant.sortDirection.ASC);
		}
		Page<Dictionary> page = dictionaryService.listJson(value, search, buildPageRequest(gridPageInfo));
		return toList(page);
	}

	@PostMapping(value = "/save")
	@ApiOperation(value = "保存或更新数据字典信息.")
	public RestResult<Map<String, Object>> save(@RequestBody Dictionary dictionary) throws Exception
	{
		Map<String, Object> map = new HashMap<String, Object>();
		dictionary = dictionaryService.save(dictionary);
		map.put("treeNode", dictionary.toZtree());
		if (dictionary.getType().equals("0"))
		{
			return toOpExt(dictionary, map);
		}
		return toOpExt(map);
	}

	@GetMapping(value = "/show")
	@ApiOperation(value = "查看数据字典信息.")
	public RestResult<Map<String, Object>> show(@NotBlank String id)
	{
		return toOp(dictionaryService.getOne(id));
	}

	@GetMapping(value = "/add")
	@ApiOperation(value = "添加数据字典信息")
	public RestResult<?> add(Dictionary dictionary)
	{
		dictionary.setParentIds(dictionary.getParentId());
		return toOp(dictionary);
	}

	@GetMapping(value = "/edit")
	@ApiOperation(value = "编辑数据字典信息.")
	public RestResult<Map<String, Object>> edit(@NotBlank String id)
	{
		return toOp(dictionaryService.getOne(id));
	}

	@SuppressWarnings("static-access")
	@PostMapping(value = "/remove")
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
		return toOpSuccess();
	}

	@PostMapping(value = "/dragDrop")
	@ApiOperation(value = "拖拽字典信息.")
	public RestResult<String> dragDrop(String sourceId, String targetId, String moveType)
	{
		dragDropTreeTable(sourceId, targetId, moveType);
		dictionaryService.refreshDataToRedis(sourceId);
		return toOpSuccess();
	}

	@PostMapping(value = "/validate/name")
	@ApiOperation(value = "验证目录节点名称唯一性.")
	public RestResult<Boolean> validateName(String name, String id)
	{
		return RestResult.ok(dictionaryService.validateName(name,id));
	}

	@PostMapping(value = "/validate/value")
	@ApiOperation(value = "验证目录节点编码唯一性.")
	public RestResult<Boolean> validateValue(String value, String id)
	{
		return RestResult.ok(dictionaryService.validateValue(value,id));
	}

	@PostMapping(value = "/validate/displayName")
	@ApiOperation(value = "验证显示值唯一性.")
	public RestResult<Boolean> validateDisplayName(String displayName, String value, String id)
	{
		return RestResult.ok(dictionaryService.validateDisplayName(displayName,value,id));
	}

	@PostMapping(value = "/validate/displayValue")
	@ApiOperation(value = "验证隐藏值唯一性.")
	public RestResult<Boolean> validateDisplayValue(String displayValue, String value, String id)
	{
		return RestResult.ok(dictionaryService.validateDisplayValue(displayValue,value,id));
	}
}
