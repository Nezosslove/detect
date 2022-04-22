package com.gdctjt.backstage.sys.mobile.appdeskshow;

import com.gdctjt.backstage.sys.mobile.appdesk.AppDesk;
import com.gdctjt.backstage.sys.mobile.appdesk.AppDeskRepository;
import com.gdctjt.backstage.sys.mobile.appdesk.IAppDeskService;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.service.BaseService;
import com.gdctjt.core.utils.Util;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * app工作台
 * 
 * @author yefengfan
 * @date 2020年9月10日
 */

@Service
@RequiredArgsConstructor
public class AppDeskShowService extends BaseService<AppDeskShow> implements IAppDeskShowService
{
	private final AppDeskShowRepository appDeskShowRepository;
	private final IAppDeskService appDeskService;
	private final AppDeskRepository appRepository;

	@Override
	public List<AppDesk> findByIsShowAndUserIds(String userIds, List<String> roleUserList, Pageable pageable)
	{
		// 获取当前用户所拥有的parentId不为'root'的权限数据
		List<AppDesk> lists = this.appDeskService.searchNoParentId(userIds, roleUserList, pageable);
		//获取当前用户所拥有的parentId不为'root'的权限数据的name属性值
		List<String> names = new ArrayList<>();
		for (AppDesk desk : lists)
		{
			names.add(desk.getName());
		}
		// 比较相同的Name
		List<String> newNames = getXiangTong(getNameLists(userIds), names);
		// newNames去重
		List<String> nameLists = newNames.parallelStream().distinct().collect(Collectors.toList());
		List<AppDesk> appdesk = new ArrayList<>();
		for (String name : nameLists)
		{
			appdesk.add(this.appDeskService.findByName(name));
		}
		return appdesk;
	}

	@Override
	public AppDeskShow findByChildrenMenuIdAndUserIds(String childId, String userIds)
	{
		return this.appDeskShowRepository.findByChildrenMenuIdAndUserIds(childId, userIds);
	}

	@Override
	public void delete(String childId, String userId)
	{
		AppDeskShow appDeskShow = this.appDeskShowRepository.findByChildrenMenuIdAndUserIds(childId, userId);
		if (appDeskShow != null)
		{
			this.appDeskShowRepository.delete(appDeskShow);
		}
	}

	@Override
	public void delete(AppDeskShow appDeskShow)
	{
		this.appDeskShowRepository.delete(appDeskShow);
	}

	@Override
	public void delete(String userId)
	{
		List<AppDeskShow> appDeskShows = this.appDeskShowRepository.findByDelFlagAndUserIds(Constant.operate.YES, userId);
		this.appDeskShowRepository.deleteInBatch(appDeskShows);
	}

	@Override
	public void deleteByChildrenMenuIdIn(List<String> childerId)
	{
		this.appDeskShowRepository.deleteBatch(childerId);
	}

	/**
	 * 插入数据
	 */
	public void save(AppDeskShow show)
	{
		this.appDeskShowRepository.save(show);

	}

	/**
	 * 找出两个数组相同值
	 * @param listA showAppDesks 是的有 show = ‘0’
	 * @param listB AppDesk 是否有权限
	 */
	private static List<String> getXiangTong(List<String> listA, List<String> listB)
	{
		List<String> result = new ArrayList<>();
		for (String string : listA)
		{
			if (listB.contains(string))
			{
				result.add(string);
			}
		}
		return result;
	}

	/**
	 * 获取userIds所对应数据的Name属性的值
	 */
	private List<String> getNameLists(String userIds)
	{
		List<AppDeskShow> appDeskShowLists = this.appDeskShowRepository.findByIsShowAndUserIdsOrderBySortOrderAsc("0", userIds);
		// 获取设置为默认展示的所有数据的Id
		List<String> nameLists = new ArrayList<>();
		List<AppDesk> appDesks = new ArrayList<>();
		for (AppDeskShow show : appDeskShowLists)
		{
			AppDesk appDesk = appDeskService.getOne(show.getChildrenMenuId());
			if (Util.blank.isNotBlank(appDesk))
			{				
				appDesks.add(appDesk);
			}
		}
		for (AppDesk appDesk : appDesks)
		{
			nameLists.add(appDesk.getName());
		}
		return nameLists;
	}

	@Transactional
	@Override
	public void saveAll(List<String> userIdList, AppDesk appDesk)
	{
		// 先删除show表中该功能的所有旧数据，然后再新增该功能的新数据
		List<String> childrenMenuIdList = new ArrayList<>();
		childrenMenuIdList.add(appDesk.getId());
		appDeskShowRepository.deleteBatch(childrenMenuIdList);
		List<AppDeskShow> deskShowList = new ArrayList<>();
		for (String userId : userIdList)
		{
			AppDeskShow deskShow = new AppDeskShow();
			deskShow.setIsShow(appDesk.getIsShow());
			deskShow.setUserIds(userId);
			deskShow.setChildrenMenuId(appDesk.getId());
			deskShowList.add(deskShow);
		}
		appDeskShowRepository.saveAll(deskShowList);
	}

}
