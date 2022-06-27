package com.gdctjt.backstage.testdetect.originalrecordexport;

import cn.hutool.core.bean.BeanUtil;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.reviseconfig.fieldmetadata.FieldMetadata;
import com.gdctjt.backstage.reviseconfig.fieldmetadata.IFieldMetadataService;
import com.gdctjt.backstage.reviseconfig.reviserecord.IReviseRecordService;
import com.gdctjt.backstage.reviseconfig.reviserecord.ReviseRecord;
import com.gdctjt.backstage.sys.bs.user.IUserService;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.IRecordReviewTableService;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.RecordReviewTable;
import com.gdctjt.backstage.testdetect.recordreview.IRecordReviewService;
import com.gdctjt.backstage.testdetect.recordreview.RecordReview;
import com.gdctjt.backstage.testdetect.taskregister.TaskRegisterService;
import com.gdctjt.core.model.GridPageInfo;
import com.gdctjt.core.model.RestPageResult;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import com.gdctjt.feign.backstage.originalrecordexport.OriginalRecordExportVO;
import com.gdctjt.feign.upload.minio.IMinioFeign;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import springfox.documentation.annotations.ApiIgnore;

import javax.validation.constraints.NotBlank;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 原始记录导出Controller
 * @author zhangke
 * @date 2022/4/1 14:06
 */
@Validated
@RestController
@RequestMapping("/testdetect/originalrecordexport")
@AllArgsConstructor
@Api(value = "原始记录导出模块",tags = "原始记录导出模块")
public class OriginalRecordExportController extends BackController<OriginalRecordExport>
{
	private final IOriginalRecordExportService originalRecordExportService;
	private final TaskRegisterService taskRegisterService;
	private final IRecordReviewService recordReviewService;
	private final IRecordReviewTableService recordReviewTableService;
	private final IReviseRecordService reviseRecordService;
	private final IFieldMetadataService fieldMetadataService;
	private final IUserService userService;
	private final IMinioFeign minioFeign;

	/**
	 * @author zhangke
	 * @date 2022/4/1 14:17
	 */
	@GetMapping(value = "listJson")
	@ApiOperation(value = "列表")
	@ApiImplicitParams({@ApiImplicitParam(name = "projectName", value = "工程名称", required = true),
			@ApiImplicitParam(name = "trustDept", value = "委托单位", required = true),
			@ApiImplicitParam(name = "trustDate", value = "委托日期", required = true)})
	public RestPageResult listJson(String projectName, String trustDept, String trustDate, GridPageInfo gridPageInfo)
	{
		return toList(taskRegisterService.listJson(projectName, trustDept, trustDate, buildPageRequest(gridPageInfo)));
	}

	/**
	 * @author zhangke
	 * @date 2022/4/1 14:17
	 */
	@GetMapping(value = "add")
	@ApiOperation(value = "新增")
	public RestResult<?> add()
	{
		OriginalRecordExport export = new OriginalRecordExport();
		return toAddEdit(export);
	}

	/**
	 * @author zhangke
	 * @date 2022/4/1 14:17
	 */
	@PostMapping(value = "save")
	@ApiOperation(value = "保存")
	public RestResult<?> save(@RequestBody OriginalRecordExport export)
	{
		return toAddEdit(originalRecordExportService.saveOrUpdate(export));
	}

	/**
	 * @author zhangke
	 * @date 2022/4/1 14:18
	 */
	@GetMapping(value = "show")
	@ApiOperation(value = "查看")
	@ApiImplicitParams({@ApiImplicitParam(name = "id", value = "id", required = true)})
	public RestResult<?> show(@NotBlank String id)
	{
		return edit(id);
	}

	/**
	 * @author zhangke
	 * @date 2022/4/1 14:18
	 */
	@GetMapping(value = "edit")
	@ApiOperation(value = "编辑")
	@ApiImplicitParams({@ApiImplicitParam(name = "id", value = "id", required = true)})
	public RestResult<?> edit(@NotBlank String id)
	{
		return toAddEdit(originalRecordExportService.getOne(id));
	}

	/**
	 * @author zhangke
	 * @date 2022/4/1 14:18
	 */
	@PostMapping(value = "export")
	@ApiOperation(value = "导出")
	@ApiImplicitParams({@ApiImplicitParam(name = "id", value = "id", required = true)})
	public RestResult<?> export(@NotBlank String id)
	{

		return null;
	}

	@GetMapping(value = "showReviseRecord")
	@ApiOperation(value = "查看修改痕迹")
	@ApiImplicitParams({@ApiImplicitParam(name = "taskRegisterId", value = "任务登记id", required = true)})
	public RestResult<?> showReviseRecord(@NotBlank String taskRegisterId)
	{
		List<RecordReview> recordReviewList = recordReviewService.findByTaskRegisterId(taskRegisterId);
		// 试验检测数据
		List<String> recordReviewIdList = recordReviewList.stream().map(RecordReview::getId).collect(Collectors.toList());
		// 中间表数据
		List<RecordReviewTable> recordReviewTableList = recordReviewTableService.findByRecordReviewIdIn(recordReviewIdList);
		Map<String, List<RecordReviewTable>> recordReviewTableMap = recordReviewTableList.stream()
				.collect(Collectors.groupingBy(RecordReviewTable::getRecordReviewId));
		List<String> objIdList = recordReviewTableList.stream().map(RecordReviewTable::getObjId).collect(Collectors.toList());
		List<String> typeList = recordReviewTableList.stream().map(RecordReviewTable::getType).distinct().collect(Collectors.toList());
		// 修改痕迹数据
		List<ReviseRecord> reviseRecordList = reviseRecordService.findByObjIdIn(objIdList);
		List<String> reviseUserIdList = reviseRecordList.stream().map(ReviseRecord::getReviseUserId).collect(Collectors.toList());
		Map<String, ReviseRecord> reviseRecordMap = reviseRecordList.stream()
				.collect(Collectors.toMap(ReviseRecord::getObjId, ReviseRecord -> ReviseRecord));
		// 单元格位置数据
		List<FieldMetadata> fieldMetadataList = fieldMetadataService.findByFieldKeyAndTypeIn("单元格位置", typeList);
		Map<String, FieldMetadata> fieldMetadataMap = fieldMetadataList.stream()
				.collect(Collectors.toMap(FieldMetadata::getTypeFieldName, FieldMetadata -> FieldMetadata));
		// 签名数据
		Map<String, String> signatureMap = userService.getSignatureMap(reviseUserIdList);
		List<String> sessionIdList = new ArrayList<>(signatureMap.values());
		Map<String, List<String>> signatureUrlMap = new HashMap<>();
		RestResult<Map<String, List<String>>> restResult = minioFeign.getPreviewUrlMap(sessionIdList);
		if(restResult.getCode() == RestResult.ok().getCode())
		{
			signatureUrlMap = restResult.getData();
		}

		// 组装数据
		List<ReviseRecordDTO> dataList = new ArrayList<>();
		// 按记录编号升序
		List<RecordReview> sortedRecordReview = recordReviewList.stream().sorted(Comparator.comparing(RecordReview::getRecordCode)).collect(Collectors.toList());
		for(RecordReview recordReview : sortedRecordReview)
		{
			List<ReviseRecordDTO> subDataList = new ArrayList<>();
			if(recordReviewTableMap.containsKey(recordReview.getId()))
			{
				List<RecordReviewTable> recordReviewTableList1 = recordReviewTableMap.get(recordReview.getId());
				for(RecordReviewTable recordReviewTable : recordReviewTableList1)
				{
					ReviseRecordDTO reviseRecordDTO = new ReviseRecordDTO();
					reviseRecordDTO.setRecordCode(recordReview.getRecordCode());
					if(reviseRecordMap.containsKey(recordReviewTable.getObjId()))
					{
						ReviseRecord reviseRecord = reviseRecordMap.get(recordReviewTable.getObjId());
						reviseRecordDTO.setReviseDate(reviseRecord.getReviseDate());
						reviseRecordDTO.setFieldName(reviseRecord.getFieldName());
						reviseRecordDTO.setReviseBefore(reviseRecord.getReviseBefore());
						reviseRecordDTO.setReviseAfter(reviseRecord.getReviseAfter());
						reviseRecordDTO.setReviseUserName(reviseRecord.getReviseUserName());
						// 单元格位置
						if(fieldMetadataMap.containsKey(reviseRecord.getType() + "." + reviseRecord.getFieldName()))
						{
							FieldMetadata fieldMetadata = fieldMetadataMap.get(reviseRecord.getType() + "." + reviseRecord.getFieldName());
							reviseRecordDTO.setFieldValue(fieldMetadata.getFieldValue());
						}
						// 签名
						if(signatureMap.containsKey(reviseRecord.getReviseUserId())
								&& signatureUrlMap.containsKey(signatureMap.get(reviseRecord.getReviseUserId())))
						{
							List<String> urlList = signatureUrlMap.get(signatureMap.get(reviseRecord.getReviseUserId()));
							if(Util.blank.isNotBlank(urlList))
							{
								reviseRecordDTO.setSignUrl(urlList.get(0));
							}
						}
					}
					subDataList.add(reviseRecordDTO);
				}
				// 按修改时间排序升序
				subDataList = subDataList.stream().sorted(Comparator.comparing(ReviseRecordDTO::getReviseDate)).collect(Collectors.toList());
			}
			dataList.addAll(subDataList);
		}

		return toShow(dataList);
	}

	@PostMapping(value = "/feign/getOne")
	@ApiOperation(value = "报表获取数据")
	@ApiIgnore
	public RestResult<?> getOne(@NotBlank String id)
	{
		OriginalRecordExport originalRecordExport = originalRecordExportService.getOne(id);
		OriginalRecordExportVO originalRecordExportVO = new OriginalRecordExportVO();
		if(Util.blank.isNotBlank(originalRecordExport))
		{
			BeanUtil.copyProperties(originalRecordExport, originalRecordExportVO);
		}
		return RestResult.ok(originalRecordExportVO);
	}
}
