package com.gdctjt.backstage.sys.bs.userdept;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.service.BaseService;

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
		return userDeptRepository.findByUserId(userId);
	}

}
