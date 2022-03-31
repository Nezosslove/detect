package com.gdctjt.backstage.sys.bs.deptauthority;

import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.sys.bs.dept.IDeptService;
import com.gdctjt.core.model.RestResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.constraints.NotBlank;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author houxiaohui
 * @date 2022/3/31 8:56
 */
@Api(value = "机构权限",tags = "机构权限")
@RestController
@RequestMapping("/sys/bs/dept/authority")
@AllArgsConstructor
@Slf4j
@Validated
public class DeptAuthorityController extends BackController<DeptAuthority>
{
    private final IDeptAuthorityService deptAuthorityService;
    private final IDeptService deptService;

    @GetMapping(value = "/getTree")
    @ApiOperation(value = "获取部门树")
    public RestResult<Map<String, Object>> getTree()
    {
        Map<String, Object> map = deptService.getTree(null);
        return toShow(map);
    }

    @GetMapping(value = "/getSubTree")
    @ApiOperation(value = "获取子部门树")
    public RestResult<Map<String, Object>> getSubTree(@NotBlank String parentDeptId)
    {
        List<String> subDeptIdList = deptAuthorityService.findByParentDeptId(parentDeptId);
        String subDeptIds = subDeptIdList.stream().collect(Collectors.joining(","));
        Map<String, Object> map = deptService.getTree(subDeptIds);
        return toShow(map);
    }

    @PostMapping("/save")
    @ApiOperation(value = "保存")
    public RestResult save(String parentDeptId, String deptIds)
    {
        deptAuthorityService.batchSave(parentDeptId, deptIds);
        return toOpSuccess();
    }
}
