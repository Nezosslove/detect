package com.gdctjt.backstage.testdetect.document;

import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.core.annotation.Ignore;
import com.gdctjt.core.model.GridPageInfo;
import com.gdctjt.core.model.RestPageResult;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import com.gdctjt.feign.upload.file.AttachmentVO;
import com.gdctjt.feign.upload.file.IFileFeign;
import com.gdctjt.feign.upload.minio.IMinioFeign;
import com.gdctjt.feign.upload.minio.MinioVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 文件管理模块Controller
 * @author qianxinghui
 * @date 2022/6/29 14:06
 */
@Validated
@RestController
@RequestMapping("/testdetect/document")
@AllArgsConstructor
@Api(value = "文件管理模块",tags = "文件管理模块")
public class DocumentController extends BackController<Document>
{
	private final IDocumentService documentService;
	private final IFileFeign fileFeign;
	@GetMapping(value = "/listJson")
	@ApiOperation(value = "列表")
	@ApiImplicitParams({@ApiImplicitParam(name = "search", value = "模糊查询"),
			@ApiImplicitParam(name = "modular", value = "模块"),
			@ApiImplicitParam(name = "fileName", value = "文件名称")})
	public RestPageResult listJson(String search, String modular, String fileName,GridPageInfo gridPageInfo)
	{
		if(Util.blank.isBlank(gridPageInfo.getSort()))
		{
			gridPageInfo.setSort("sortOrder");
		}
		Page<Document> page = documentService.listJson(search, modular, fileName,buildPageRequest(gridPageInfo));
		//试验检测数据状态数据字典
		Map<String, String> fieldNameAndDictValueMap = new HashMap<>();
		fieldNameAndDictValueMap.put("modular", "modular");
		return toList(page, fieldNameAndDictValueMap);
	}

	@GetMapping(value = "/listJsonByModular")
	@Ignore
	@ApiOperation(value = "列表")
	@ApiImplicitParams({@ApiImplicitParam(name = "modular", value = "模块")})
	public RestResult listJsonByModular(String modular)
	{
		Document document = documentService.findByModular(modular);
		if(Util.blank.isBlank(document))
		{
			document = new Document();
			document.setSessionId(Util.uuid.uuid());
		}
		if(Util.blank.isBlank(document.getSessionId()))
		{
			document.setSessionId(Util.uuid.uuid());
		}
		return toAddEdit(document);
	}
	
	
	@GetMapping(value = "/listJsonBackByModular")
	@Ignore
	@ApiOperation(value = "后台管理列表")
	@ApiImplicitParams({@ApiImplicitParam(name = "modular", value = "模块")})
	public RestResult listJsonBackByModular(String modular)
	{
		return this.listJsonByModular(modular);
	}

	@GetMapping(value = "/add")
	@ApiOperation(value = "新增")
	public RestResult add()
	{
		Map<String,Object> map  = new HashMap<>();
		Document document = new Document();
		map.putAll(redisDictionaryUtil.getDictionaryMap(Arrays.asList("modular")));
		return toAddEditExt(document,map);
	}


	@PostMapping(value = "/save")
	@ApiOperation(value = "保存")
	public RestResult save(@Validated @RequestBody Document document)
	{
		documentService.saveOrUpdate(document);
		return toAddEdit(document);
	}

	@GetMapping(value = "/show")
	@ApiOperation(value = "查看")
	@Ignore
	@ApiImplicitParams({@ApiImplicitParam(name = "id", value = "文件管理id", required = true)})
	public RestResult show(@NotBlank @RequestParam(value = "id") String id)
	{
		Map<String,Object> map  = new HashMap<>();
		Document document = documentService.getOne(id);
		map.putAll(redisDictionaryUtil.getDictionaryMap(Arrays.asList("modular")));
		return toShowExt(document,map);
	}

	@GetMapping(value = "/edit")
	@ApiOperation(value = "编辑")
	@ApiImplicitParams({@ApiImplicitParam(name = "id", value = "文件管理id", required = true)})
	public RestResult edit(@NotBlank @RequestParam(value = "id") String id)
	{
		Map<String,Object> map  = new HashMap<>();
		Document document = documentService.getOne(id);
		map.putAll(redisDictionaryUtil.getDictionaryMap(Arrays.asList("modular")));
		return toAddEditExt(document,map);
	}

	@PostMapping(value = "remove")
	@ApiOperation(value = "删除")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "ids", value = "ids", required = true)
	})
	public RestResult remove(@RequestBody @NotNull List<String> ids)
	{
		documentService.removeByIds(ids);
		return  toOpSuccess();
	}

}
