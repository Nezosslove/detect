package com.gdctjt.backstage.testdetect.diseasetype;

import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.core.util.BaseUtils;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.model.ZtreeEntity;
import com.gdctjt.core.utils.Util;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.NotBlank;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 病害类型controller
 * @author yeguanhong
 * @date 2022-09-09 10:51:16
 */
@Validated
@RestController
@RequestMapping("/testdetect/diseasetype")
@AllArgsConstructor
@Api(value = "病害类型模块",tags = "病害类型模块")
public class DiseaseTypeController extends BackController<DiseaseType>
{
    private final IDiseaseTypeService diseaseTypeService;

    @GetMapping(value = "/getTree")
    @ApiOperation(value = "获取病害类型树.")
    public RestResult<Map<String, Object>> getTree()
    {
        List tree = diseaseTypeService.getTree(null);
        return toTree(tree);
    }

    @GetMapping(value = "/add")
    @ApiOperation(value = "新增")
    public RestResult<Map<String, Object>> add()
    {
        DiseaseType diseaseType = new DiseaseType();
        Map<String, Object> extMap = new HashMap<>();
        extMap.put("list", diseaseTypeService.getTree(null));
        return toAddEditExt(diseaseType, extMap);
    }

    @PostMapping(value = "/save")
    @ApiOperation(value = "保存")
    public RestResult save(@Validated @RequestBody DiseaseType diseaseType)
    {
        // 当未选中节点，点击新增，新增的是一级节点
        if (BaseUtils.blank.isBlank(diseaseType.getParentId()))
        {
            diseaseType.setParentId(Constant.operate.ROOT);
            diseaseType.setParentIds(Constant.operate.ROOT);
        }
        diseaseTypeService.saveOrUpdate(diseaseType);
        return toOpSuccess();
    }

    @PostMapping(value = "/import")
    @ApiOperation(value = "导入")
    public RestResult importFile(MultipartFile file)
    {
        ImportResultVO importResultVo = diseaseTypeService.importFile(file);
        if(Util.blank.isBlank(importResultVo))
        {
            return toOpFailure("模板错误");
        }
        return toOp(importResultVo);
    }

    @GetMapping(value = "/edit")
    @ApiOperation(value = "编辑")
    @ApiImplicitParams({@ApiImplicitParam(name = "id", value = "病害类型id", required = true)})
    public RestResult<Map<String, Object>> edit(@NotBlank @RequestParam(value = "id") String id)
    {
        DiseaseType diseaseType = diseaseTypeService.getOne(id);
        Map<String, Object> extMap = new HashMap<>();
        // 在根节点下面的一级选项
        if (Constant.operate.ROOT.equals(diseaseType.getParentId()))
        {
            extMap.put("list", diseaseTypeService.getTree(null));
        }
        else
        {
            extMap.put("list", diseaseTypeService.getTree(diseaseType.getParentId()));
        }
        return toAddEditExt(diseaseType, extMap);
    }

    @PostMapping(value = "/remove")
    @ApiOperation(value = "删除")
    @ApiImplicitParams({@ApiImplicitParam(name = "ids", value = "病害类型id", required = true)})
    public RestResult remove(@NotBlank @RequestParam(value = "id") String id)
    {
        diseaseTypeService.remove(id);
        return toOpSuccess();
    }

    @PostMapping(value = "/dragDrop")
    @ApiOperation(value = "拖拽病害类型信息")
    public RestResult<Map<String, Object>> dragDrop(@RequestBody ZtreeEntity ztreeEntity)
    {
        return RestResult.moveTreeNode(dragDropTree(ztreeEntity));
    }
}
