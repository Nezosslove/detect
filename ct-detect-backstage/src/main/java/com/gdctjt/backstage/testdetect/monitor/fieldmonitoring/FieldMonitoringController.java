package com.gdctjt.backstage.testdetect.monitor.fieldmonitoring;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.testdetect.fieldplan.FieldPlan;
import com.gdctjt.backstage.testdetect.fieldplan.IFieldPlanService;
import com.gdctjt.core.model.RestResult;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * @ClassName: FieldMonitoringController
 * @Description: 外业监控一览
 * @author durenniu
 * @date 2023-05-18 11:55:15
 */
@SuppressWarnings("rawtypes")
@Validated
@RestController
@RequestMapping("/testdetect/fieldmonitoring")
@Api(value = "外业监控一览",tags = "外业监控一览")
public class FieldMonitoringController extends BackController<FieldPlan>
{
	@Autowired
	private IFieldPlanService fieldPlanService;

    @PostMapping(value = "/list")
    @ApiOperation(value = "外业计划和监控信息")
    public RestResult list(String name)
    {
        // 获取用户可以查看的（下属）机构Id
        List<String> rangDeptIdOriginList = getCurUserDeptAuthorityDeptId();
        // 外业计划（有使用监控的外业、未结束的项目、我有权限看到的项目）
//        List<FieldPlan> list = fieldPlanService.findByDeptIdInAndRealEndDateAndISChannel(rangDeptIdOriginList, name);
        List<FieldPlan> list = fieldPlanService.findByDeptIdInAndRealEndDateAndISChannel2(rangDeptIdOriginList, name);
        return toList(list);
    }

 
}
