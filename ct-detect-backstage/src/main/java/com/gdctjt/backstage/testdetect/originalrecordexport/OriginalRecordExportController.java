package com.gdctjt.backstage.testdetect.originalrecordexport;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ClassUtil;
import cn.hutool.core.util.ReflectUtil;
import com.gdctjt.backstage.core.constant.BusinessTableEnum;
import com.gdctjt.backstage.core.constant.DetectConstant;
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
import com.gdctjt.backstage.testdetect.taskregister.ITaskRegisterService;
import com.gdctjt.backstage.testdetect.taskregister.TaskRegister;
import com.gdctjt.core.model.GridPageInfo;
import com.gdctjt.core.model.RestPageResult;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import com.gdctjt.feign.backstage.originalrecordexport.OriginalRecordExportVO;
import com.gdctjt.feign.backstage.originalrecordexport.ReviseRecordVO;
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
	private final IRecordReviewService recordReviewService;
	private final IRecordReviewTableService recordReviewTableService;
	private final IReviseRecordService reviseRecordService;
	private final IFieldMetadataService fieldMetadataService;
	private final IUserService userService;
	private final ITaskRegisterService taskRegisterService;

	/**
	 * @author zhangke
	 * @date 2022/4/1 14:17
	 */
	@GetMapping(value = "listJson")
	@ApiOperation(value = "列表")
	@ApiImplicitParams({@ApiImplicitParam(name = "projectName", value = "工程名称"),
			@ApiImplicitParam(name = "trustDept", value = "委托单位"),
			@ApiImplicitParam(name = "trustDateStart", value = "委托日期开始"),
			@ApiImplicitParam(name = "trustDateEnd", value = "委托日期结束")
	})
	public RestPageResult listJson(String projectName, String trustDept, Date trustDateStart, Date trustDateEnd, GridPageInfo gridPageInfo)
	{
		return toList(originalRecordExportService.listJson(projectName, trustDept, trustDateStart, trustDateEnd, buildPageRequest(gridPageInfo)));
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

	@GetMapping(value = "findByTaskRegisterId")
	@ApiOperation(value = "根据任务id查询封面")
	@ApiImplicitParams({@ApiImplicitParam(name = "taskRegisterId", value = "taskRegisterId", required = true)})
	public RestResult<?> findByTaskRegisterId(@NotBlank String taskRegisterId)
	{
		OriginalRecordExport originalRecordExport = originalRecordExportService.getByTaskRegisterId(taskRegisterId);
		return toAddEdit(originalRecordExportService.getByTaskRegisterId(taskRegisterId));
	}

	/**
	 * @author zhangke
	 * @date 2022/4/1 14:18
	 */
	@GetMapping(value = "export")
	@ApiOperation(value = "导出")
	@ApiImplicitParams({@ApiImplicitParam(name = "taskRegisterId", value = "taskRegisterId", required = true)})
	public RestResult<?> export(@NotBlank String taskRegisterId)
	{
		// 导出前，查看是否存在封面记录
		OriginalRecordExport originalRecordExport = originalRecordExportService.initOriginalRecordExport(taskRegisterId);
        TaskRegister taskRegister = taskRegisterService.getOne(taskRegisterId);
		List<RecordReview> recordReviewList = this.recordReviewService.findByTaskRegisterIdOrderByRecordCode(taskRegister.getId());
		List<String> recordReviewIds = recordReviewList.stream().map(RecordReview::getId).collect(Collectors.toList());
		List<RecordReviewTable> recordReviewTableList = this.recordReviewTableService.findByRecordReviewIdIn(recordReviewIds);
		List<Map<String, Object>> mapList = new ArrayList<>();
		//封面
		Map<String, Object> mapOriginalRecordExport = new HashMap<>();
		mapOriginalRecordExport.put("object", taskRegister);
		mapOriginalRecordExport.put("description", "封面");
		mapList.add(mapOriginalRecordExport);
		//有没有多页数据
		boolean flag = false;
		for(int j=0;j<recordReviewTableList.size();j++)
		{
			Map<String, Object> map = new HashMap<>();
			Object object = recordReviewService.findByClassNameAndId(recordReviewTableList.get(j).getType(),recordReviewTableList.get(j).getObjId());
			if(Util.blank.isNotBlank(object))
			{
				Class<Object> aClass = ClassUtil.getClass(object);
				// 判断是否为行表
				if (Util.blank.isNotBlank(BusinessTableEnum.getRowTotal(recordReviewTableList.get(j).getType())) && ReflectUtil.hasField(aClass, "totalPage")&& ReflectUtil.hasField(aClass, "pageNo"))
				{
					Integer totalPage = (Integer) ReflectUtil.getFieldValue(object, "totalPage");
					if (Util.blank.isNotBlank(totalPage))
					{
						String description = BusinessTableEnum.getDescription(recordReviewTableList.get(j).getType());
						for (int i = 0; i < totalPage; i++)
						{
							Map<String, Object> mapObject = new HashMap<>();
							Object object1 = ReflectUtil.newInstance(aClass);
							BeanUtil.copyProperties(object,object1);
							ReflectUtil.setFieldValue(object1, "pageNo", i+1);
							mapObject.put("object", object1);
							mapObject.put("description", description);
							mapList.add(mapObject);
						}
						String id = ReflectUtil.getFieldValue(object, "id").toString();
						List<ReviseRecord>  reviseRecordList = this.reviseRecordService.listReviseRecord(recordReviewTableList.get(j).getType(),id);
						if(Util.blank.isNotBlank(reviseRecordList))
						{
							//修改痕迹
							Map<String, Object> mapReviseRecord = new HashMap<>();
							mapReviseRecord.put("object", object);
							mapReviseRecord.put("description", "修改痕迹");
							mapList.add(mapReviseRecord);
						}
					}

				}
				else
				{
					String id = ReflectUtil.getFieldValue(object, "id").toString();
					map.put("object", object);
					String description = BusinessTableEnum.getDescription(recordReviewTableList.get(j).getType());
					map.put("description", description);
					mapList.add(map);
					List<ReviseRecord>  reviseRecordList = this.reviseRecordService.listReviseRecord(recordReviewTableList.get(j).getType(),id);
					if(j<recordReviewTableList.size()-1)
					{
						String id1 =  recordReviewTableList.get(j).getRecordReviewId();
						String id2 =  recordReviewTableList.get(j+1).getRecordReviewId();
						if(!id1.equals(id2))
						{
							if(flag)
							{
								//修改痕迹
								Map<String, Object> mapReviseRecord = new HashMap<>();
								mapReviseRecord.put("object", object);
								mapReviseRecord.put("description", "修改痕迹");
								mapList.add(mapReviseRecord);
								flag = false;
							}
						}
						else
						{
							if(Util.blank.isNotBlank(reviseRecordList))
							{
								flag = true;
							}
						}
					}
				}
			}
			else
			{
				String id = ReflectUtil.getFieldValue(object, "id").toString();
				String description = BusinessTableEnum.getDescription(recordReviewTableList.get(j).getType());
				map.put("description", description);
				mapList.add(map);
				List<ReviseRecord>  reviseRecordList = this.reviseRecordService.listReviseRecord(recordReviewTableList.get(j).getType(),id);
				if(Util.blank.isNotBlank(reviseRecordList))
				{
					//修改痕迹
					Map<String, Object> mapReviseRecord = new HashMap<>();
					mapReviseRecord.put("object", object);
					mapReviseRecord.put("description", "修改痕迹");
					mapList.add(mapReviseRecord);
				}
			}
		}
//		//修改痕迹
//		Map<String, Object> mapReviseRecord = new HashMap<>();
//		mapReviseRecord.put("object", taskRegister);
//		mapReviseRecord.put("description", "修改痕迹");
//		mapList.add(mapReviseRecord);

		return RestResult.ok(mapList);
	}

	@PostMapping(value = "/feign/getReviseRecord")
	@ApiOperation(value = "获取修改痕迹")
	@ApiImplicitParams({@ApiImplicitParam(name = "taskRegisterId", value = "任务登记id或者试验检测id", required = true)})
    @ApiIgnore
	public RestResult<?> getReviseRecord(@NotBlank String id)
	{
		List<RecordReview> recordReviewList;
		TaskRegister taskRegister = taskRegisterService.findById(id);
		// id为任务登记id
		if(Util.blank.isNotBlank(taskRegister))
		{
			recordReviewList = recordReviewService.findByTaskRegisterId(id);
		}
		else
		{
			recordReviewList = new ArrayList<>();
			RecordReview recordReview = recordReviewService.getOne(id);
			if(Util.blank.isNotBlank(recordReview))
			{
				recordReviewList.add(recordReview);
			}
		}

//		List<RecordReview> recordReviewList = Collections.singletonList(recordReviewService.getOne("8a80cb8180f931b90180f93409bb0011"));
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
		Map<String, List<ReviseRecord>> reviseRecordMap = reviseRecordList.stream()
				.collect(Collectors.groupingBy(ReviseRecord::getObjId));
		// 单元格位置数据
		List<FieldMetadata> fieldMetadataList = fieldMetadataService.findByFieldKeyAndTypeIn("单元格位置", typeList);
		Map<String, FieldMetadata> fieldMetadataMap = fieldMetadataList.stream()
				.collect(Collectors.toMap(FieldMetadata::getTypeFieldName, FieldMetadata -> FieldMetadata));
		// 签名数据
		Map<String, String> signatureMap = userService.getSignatureMap(reviseUserIdList);
//		List<String> sessionIdList = new ArrayList<>(signatureMap.values());
//		Map<String, List<String>> signatureUrlMap = new HashMap<>();
//		RestResult<Map<String, List<String>>> restResult = minioFeign.getPreviewUrlMap(sessionIdList);
//		if(restResult.getCode() == RestResult.ok().getCode())
//		{
//			signatureUrlMap = restResult.getData();
//		}

		// 组装数据
		List<ReviseRecordVO> dataList = new ArrayList<>();
		// 按记录编号升序
		List<RecordReview> sortedRecordReview = recordReviewList.stream().sorted(Comparator.comparing(RecordReview::getRecordCode)).collect(Collectors.toList());
		int sort = 1;
		for(RecordReview recordReview : sortedRecordReview)
		{
			List<ReviseRecordVO> subDataList = new ArrayList<>();
			if(recordReviewTableMap.containsKey(recordReview.getId()))
			{
				List<RecordReviewTable> recordReviewTableList1 = recordReviewTableMap.get(recordReview.getId());
				for(RecordReviewTable recordReviewTable : recordReviewTableList1)
				{
					if(reviseRecordMap.containsKey(recordReviewTable.getObjId()))
					{
						List<ReviseRecord> reviseRecordList1 = reviseRecordMap.get(recordReviewTable.getObjId());
						for(ReviseRecord reviseRecord : reviseRecordList1)
						{
							ReviseRecordVO reviseRecordVO = new ReviseRecordVO();
                            reviseRecordVO.setSort(sort++ + "");
							reviseRecordVO.setPageNo(reviseRecord.getPageNo());
							reviseRecordVO.setRecordCode(recordReview.getRecordCode());
							reviseRecordVO.setReviseDate(reviseRecord.getReviseDate());
							reviseRecordVO.setFieldName(reviseRecord.getFieldName());
							reviseRecordVO.setFieldChineseName(reviseRecord.getFieldChineseName());
							reviseRecordVO.setFieldValue(reviseRecord.getCellLocation());
							reviseRecordVO.setReviseBefore(reviseRecord.getReviseBefore());
							reviseRecordVO.setReviseAfter(reviseRecord.getReviseAfter());
							reviseRecordVO.setReviseUserName(reviseRecord.getReviseUserName());
							// 单元格位置
							if(fieldMetadataMap.containsKey(reviseRecord.getType() + "." + reviseRecord.getFieldName()))
							{
								FieldMetadata fieldMetadata = fieldMetadataMap.get(reviseRecord.getType() + "." + reviseRecord.getFieldName());
								reviseRecordVO.setFieldValue(fieldMetadata.getFieldValue());
							}
							// 签名
							if(signatureMap.containsKey(reviseRecord.getReviseUserId()))
							{
								reviseRecordVO.setSignSessionId(signatureMap.get(reviseRecord.getReviseUserId()));
							}
//							if(signatureMap.containsKey(reviseRecord.getReviseUserId())
//									&& signatureUrlMap.containsKey(signatureMap.get(reviseRecord.getReviseUserId())))
//							{
//								List<String> urlList = signatureUrlMap.get(signatureMap.get(reviseRecord.getReviseUserId()));
//								if(Util.blank.isNotBlank(urlList))
//								{
//									reviseRecordVO.setSignUrl(urlList.get(0));
//								}
//							}
							subDataList.add(reviseRecordVO);
						}
					}
				}
				// 按修改时间排序升序
				subDataList = subDataList.stream().sorted(Comparator.comparing(ReviseRecordVO::getReviseDate)).collect(Collectors.toList());
			}
			dataList.addAll(subDataList);
		}

		return RestResult.ok(dataList);
	}

	@PostMapping(value = "/feign/getByTaskRegisterId")
	@ApiOperation(value = "报表获取数据")
	@ApiIgnore
	public RestResult<?> getByTaskRegisterId(@NotBlank String taskRegisterId)
	{
		OriginalRecordExport originalRecordExport = originalRecordExportService.getByTaskRegisterId(taskRegisterId);
		if(Util.blank.isBlank(originalRecordExport))
		{
			originalRecordExport = this.originalRecordExportService.initOriginalRecordExport(taskRegisterId);
		}
		OriginalRecordExportVO originalRecordExportVO = new OriginalRecordExportVO();
		if(Util.blank.isNotBlank(originalRecordExport))
		{
			BeanUtil.copyProperties(originalRecordExport, originalRecordExportVO);
		}
		return RestResult.ok(originalRecordExportVO);
	}
}
