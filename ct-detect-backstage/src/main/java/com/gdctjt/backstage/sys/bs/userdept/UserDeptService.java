package com.gdctjt.backstage.sys.bs.userdept;

import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.service.BaseService;
import com.gdctjt.core.utils.Util;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 * 用户部门service
 * 
 * @author chenguang
 * @date 2021年7月20日上午8:37:40
 */
@Service
public class UserDeptService extends BaseService<UserDept> implements IUserDeptService
{
	@Autowired
	private UserDeptRepository userDeptRepository;

	@Override
	public List<String> findUserIdByDeptIdIn(List<String> deptIds)
	{
		return userDeptRepository.findByDeptIdInAndDelFlag(deptIds, Constant.operate.YES);
	}

	@Override
	public void removeByUserIds(List<String> userIds)
	{
		userDeptRepository.removeByUserIds(userIds);
	}

	@Override
	public int countByDeptIdIn(List<String> deptIds)
	{
		return userDeptRepository.countByDelFlagAndDeptIdIn(Constant.operate.YES, deptIds);
	}

	@Override
	public List<UserDept> findByUserId(String userId)
	{
		return userDeptRepository.findByUserIdAndDelFlag(userId, Constant.operate.YES);
	}

	@Transactional
	@Override
	public void saveOrUpdateByUserIdAndDeptIds(String userId, String deptIds)
	{
		//先删除旧数据
		userDeptRepository.removeByUserId(userId);
		//保存新数据
		if(Util.blank.isNotBlank(deptIds))
		{
			List<UserDept> userDeptList = new ArrayList<>();
			String[] deptIdArr = deptIds.split(",");
			for(String deptId : deptIdArr)
			{
				UserDept userDept = new UserDept();
				userDept.setUserId(userId);
				userDept.setDeptId(deptId);
				userDeptList.add(userDept);
			}
			userDeptRepository.saveAll(userDeptList);
		}
	}

	@Override
	public List<UserDept> findByUserIdIn(List<String> userIdList)
	{
		return userDeptRepository.findByUserIdInAndDelFlag(userIdList, Constant.operate.YES);
	}

	@Transactional
	@Override
	public void removeByDeptId(List<String> deptIdList)
	{
		userDeptRepository.removeByDeptId(deptIdList);
	}
}
