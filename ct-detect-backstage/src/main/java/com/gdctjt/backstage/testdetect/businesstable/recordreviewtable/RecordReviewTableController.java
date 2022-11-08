package com.gdctjt.backstage.testdetect.businesstable.recordreviewtable;

import com.gdctjt.backstage.core.constant.DetectConstant;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.sys.bs.userrole.UserRole;
import com.gdctjt.backstage.testdetect.document.Document;
import com.gdctjt.backstage.testdetect.document.IDocumentService;
import com.gdctjt.core.annotation.Ignore;
import com.gdctjt.core.model.GridPageInfo;
import com.gdctjt.core.model.RestPageResult;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import com.gdctjt.feign.upload.file.IFileFeign;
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
import java.util.stream.Collectors;

/**
 * 业务表Id的中间表模块Controller
 * @author qianxinghui
 * @date 2022/6/29 14:06
 */
@Validated
@RestController
@RequestMapping("/businesstable/recordreviewtable")
@AllArgsConstructor
@Api(value = "业务表Id的中间表模块",tags = "业务表Id的中间表模块")
public class RecordReviewTableController extends BackController<RecordReviewTable>
{
	private final IRecordReviewTableService recordReviewTableService;

	@GetMapping(value = "/getUrl")
	@ApiOperation(value = "获取路径")
	@ApiImplicitParams({@ApiImplicitParam(name = "recordReviewId", value = "试验检测id")})
	public RestResult getUrl(String recordReviewId)
	{
		List<RecordReviewTable> recordReviewTableList =this.recordReviewTableService.findByRecordReviewIdAndStatus(recordReviewId,"正常");
		String type = "";
		if(Util.blank.isNotBlank(recordReviewTableList))
		{
			RecordReviewTable recordReviewTable = recordReviewTableList.get(0);
			type = recordReviewTable.getType().toLowerCase();
		}
		return RestResult.ok(type);
	}

	@GetMapping(value = "/listJson")
	@ApiOperation(value = "列表")
	@ApiImplicitParams({@ApiImplicitParam(name = "status", value = "状态"),
			@ApiImplicitParam(name = "recordReviewId", value = "试验检测id")})
	public RestResult listJson(String status,String recordReviewId)
	{
		List<Object> objectList = this.recordReviewTableService.findObjList(recordReviewId,status);
		return RestResult.ok(objectList);
	}

}
