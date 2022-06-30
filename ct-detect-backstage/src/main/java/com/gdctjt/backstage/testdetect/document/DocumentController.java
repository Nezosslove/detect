package com.gdctjt.backstage.testdetect.document;

import cn.hutool.core.date.DateUtil;
import com.gdctjt.backstage.core.constant.DetectConstant;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.sys.bs.user.IUserService;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.IRecordUserService;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.RecordUser;
import com.gdctjt.backstage.testdetect.businesstable.reviewUser.IReviewUserService;
import com.gdctjt.backstage.testdetect.businesstable.reviewUser.ReviewUser;
import com.gdctjt.backstage.testdetect.recordreview.IRecordReviewService;
import com.gdctjt.backstage.testdetect.recordreview.RecordReview;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.GridPageInfo;
import com.gdctjt.core.model.RestPageResult;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotBlank;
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
@RequestMapping("/document")
@AllArgsConstructor
@Api(value = "文件管理模块",tags = "文件管理模块")
public class DocumentController extends BackController<Document>
{
	private final IDocumentService documentService;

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

	@GetMapping(value = "/listJson")
	@ApiOperation(value = "列表")
	@ApiImplicitParams({@ApiImplicitParam(name = "modular", value = "模块")})
	public RestResult listJson(String modular)
	{
		List<Document> documentList = documentService.findByModular(modular);
		return toList(documentList);
	}

	@GetMapping(value = "/add")
	@ApiOperation(value = "新增")
	public RestResult add()
	{
		Document document = new Document();
		return toAddEdit(document);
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
	@ApiImplicitParams({@ApiImplicitParam(name = "id", value = "文件管理id", required = true)})
	public RestResult show(@NotBlank @RequestParam(value = "id") String id)
	{
		return edit(id);
	}

	@GetMapping(value = "/edit")
	@ApiOperation(value = "编辑")
	@ApiImplicitParams({@ApiImplicitParam(name = "id", value = "文件管理id", required = true)})
	public RestResult edit(@NotBlank @RequestParam(value = "id") String id)
	{
		Document document = documentService.getOne(id);
		return toAddEdit(document);
	}
}
