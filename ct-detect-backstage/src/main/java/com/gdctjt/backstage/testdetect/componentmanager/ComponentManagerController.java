package com.gdctjt.backstage.testdetect.componentmanager;

import cn.hutool.core.util.IdUtil;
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
 * 构件管理controller
 * @author leiyunhong
 * @date 2022-09-07 09:16:06
 */
@Validated
@RestController
@RequestMapping("/testdetect/componentmanager")
@AllArgsConstructor
@Api(value = "构件管理模块",tags = "构件管理模块")
public class ComponentManagerController extends BackController<ComponentManager>
{
    private final IComponentManagerService componentManagerService;

    @GetMapping(value = "/getTree")
    @ApiOperation(value = "获取构件管理树.")
    public RestResult<Map<String, Object>> getTree()
    {
        List tree = componentManagerService.getTree(null);
        return toTree(tree);
    }

    @GetMapping(value = "/add")
    @ApiOperation(value = "新增")
    public RestResult<Map<String, Object>> add()
    {
        ComponentManager componentManager = new ComponentManager();
        Map<String, Object> extMap = new HashMap<>();
        extMap.put("list", componentManagerService.getTree(null));
        return toAddEditExt(componentManager, extMap);
    }

    @PostMapping(value = "/save")
    @ApiOperation(value = "保存")
    public RestResult save(@Validated @RequestBody ComponentManager componentManager)
    {
        // 当未选中节点，点击新增，新增的是一级节点
        if (BaseUtils.blank.isBlank(componentManager.getParentId()))
        {
            componentManager.setParentId(Constant.operate.ROOT);
            componentManager.setParentIds(Constant.operate.ROOT);
        }
        componentManagerService.saveOrUpdate(componentManager);
        return toOpSuccess();
    }

    @PostMapping(value = "/import")
    @ApiOperation(value = "导入")
    public RestResult importFile(MultipartFile file)
    {
        ImportResultVo importResultVo = componentManagerService.importFile(file);
        if(Util.blank.isBlank(importResultVo))
        {
            return toOpFailure("模板错误");
        }
        return toOp(importResultVo);
    }

    @GetMapping(value = "/edit")
    @ApiOperation(value = "编辑")
    @ApiImplicitParams({@ApiImplicitParam(name = "id", value = "构件管理id", required = true)})
    public RestResult<Map<String, Object>> edit(@NotBlank @RequestParam(value = "id") String id)
    {
        ComponentManager componentManager = componentManagerService.getOne(id);
        Map<String, Object> extMap = new HashMap<>();
        // 在根节点下面的一级选项
        if (Constant.operate.ROOT.equals(componentManager.getParentId()))
        {
            extMap.put("list", componentManagerService.getTree(null));
        }
        else
        {
            extMap.put("list", componentManagerService.getTree(componentManager.getParentId()));
        }
        return toAddEditExt(componentManager, extMap);
    }

    @PostMapping(value = "/remove")
    @ApiOperation(value = "删除")
    @ApiImplicitParams({@ApiImplicitParam(name = "ids", value = "构件管理id", required = true)})
    public RestResult remove(@NotBlank @RequestParam(value = "id") String id)
    {
        componentManagerService.remove(id);
        return toOpSuccess();
    }

    @PostMapping(value = "/dragDrop")
    @ApiOperation(value = "拖拽构件管理信息")
    public RestResult<Map<String, Object>> dragDrop(@RequestBody ZtreeEntity ztreeEntity)
    {
        return RestResult.moveTreeNode(dragDropTree(ztreeEntity));
    }
}
