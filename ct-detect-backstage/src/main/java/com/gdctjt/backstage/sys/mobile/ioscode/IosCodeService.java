package com.gdctjt.backstage.sys.mobile.ioscode;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.service.BaseService;

/**
 * 版本号管理 service
 * 
 * @author xiaoqiang
 * @date 2020年5月27日
 */
@Service
public class IosCodeService extends BaseService<IosCode> implements IIosCodeService
{

	@Autowired
	private IosCodeRepository repository;

	@Override
	public IosCode findFirstByDelFlag()
	{
		return repository.findFirstByDelFlag(Constant.entity.YES);
	}

	@Override
	public void removeIosCode(String code)
	{
		repository.removeIosCode(code);
	}

	@Override
	public IosCode findFirstByDelFlagAndVersionNumAndGetFlag(String versionNum)
	{
		return repository.findFirstByDelFlagAndGetFlagOrderByCreateDate(Constant.entity.YES, Constant.entity.YES);
	}

	@Override
	public void removeByVersionNum()
	{
		repository.removeByVersionNum();
	}

	@Override
	public int findFirstDelFlagAndGetFlag()
	{
		return repository.findFirstByDelFlagAndGetFlag();
	}

	@Override
	public IosCode findFirstByDelFlagAndGetFlag()
	{
		return repository.findFirstByDelFlagOrderByCreateDate(Constant.entity.YES);
	}

	@Override
	public int countByDelFlag()
	{
		return repository.countByDelFlag(Constant.entity.YES);
	}

}
