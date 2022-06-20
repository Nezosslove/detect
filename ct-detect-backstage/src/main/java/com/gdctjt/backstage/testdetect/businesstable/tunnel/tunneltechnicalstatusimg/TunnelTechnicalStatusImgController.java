package com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatusimg;

import com.gdctjt.backstage.core.controller.BackController;
import io.swagger.annotations.Api;
import lombok.AllArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author houxiaohui
 * @date 2022/6/20 10:07
 */
@Validated
@RestController
@RequestMapping("/businesstable/tunneltechnicalstatusimg")
@AllArgsConstructor
@Api(value = "业务-隧道技术状况试验检测记录表（附图）", tags = "业务-隧道技术状况试验检测记录表（附图）")
public class TunnelTechnicalStatusImgController extends BackController<TunnelTechnicalStatusImg>
{
}
