package com.gdctjt.backstage.sys.mobile.appdeskshow;

import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.sys.mobile.appdesk.AppDesk;
import com.gdctjt.backstage.sys.mobile.appdesk.IAppDeskService;
import com.gdctjt.core.annotation.Ignore;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.springframework.util.StringUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.constraints.NotBlank;
import java.util.ArrayList;
import java.util.List;

/**
 * appapp工作台首页保存 视图层
 * 
 * @author yefengfan
 * @date 2020/9/11
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/sys/bs/mobile/appDeskShow")
@Api(tags = { "app工作台首页保存模块" })
@Validated
public class AppDeskShowController extends BackController<AppDeskShow>
{

	private final IAppDeskShowService appDeskShowService;

	private final IAppDeskService appDeskService;

	@PostMapping(value = "/save")
	@Ignore
	@ApiOperation(value = "保存或者更新app工作台信息")
	@ApiImplicitParams({ @ApiImplicitParam(name = "codes", value = "codes", required = false, paramType = "query") })
	public RestResult<?> save(@NotBlank @RequestParam("codes") String codes)
	{
		String userId = getUserId();
		//将该用户的所有数据硬删除
		this.appDeskShowService.delete(userId);
		List<String> codeList = getListId(codes);
		List<AppDeskShow> appDeskShowList = new ArrayList<AppDeskShow>();
		List<AppDeskShow> newAppDeskShowList = new ArrayList<AppDeskShow>();
		for (int i = 0; i < codeList.size(); i++)
		{
			AppDesk appDesk = this.appDeskService.findByCode(codeList.get(i));
			if (!StringUtils.isEmpty(appDesk.getId()))
			{
				AppDeskShow appDeskShow = this.appDeskShowService.findByChildrenMenuIdAndUserIds(appDesk.getId(), userId);
				if (Util.blank.isNotBlank(appDeskShow))
				{
					appDeskShow.setSortOrder((long) i);
					appDeskShow.setIsShow(Constant.operate.No);
					appDeskShowList.add(appDeskShow);
				}
				else
				{
					AppDeskShow newAppDeskShow = new AppDeskShow();
					newAppDeskShow.setSortOrder((long) i);
					newAppDeskShow.setChildrenMenuId(appDesk.getId());
					newAppDeskShow.setIsShow(Constant.operate.No);
					newAppDeskShow.setUserIds(userId);
					newAppDeskShowList.add(newAppDeskShow);
				}
			}
		}
		appDeskShowService.batchInsert(newAppDeskShowList);
		appDeskShowService.batchUpdate(appDeskShowList);
		return toOpSuccess();
	}

}
