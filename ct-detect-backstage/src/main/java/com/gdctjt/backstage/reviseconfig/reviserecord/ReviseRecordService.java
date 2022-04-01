package com.gdctjt.backstage.reviseconfig.reviserecord;

import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.core.constants.Constant;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * .
 * @author liyuci
 * @date 2022-03-20 10:15:03
 */
@Service
public class ReviseRecordService extends BackService<ReviseRecord> implements IReviseRecordService
{

	@Autowired
	private IReviseRecordRepository reviseRecordRepository;
	
	@Override
	public List<String> listFieldName(String type, String objId)
	{
		return this.reviseRecordRepository.listFieldName(type, objId, Constant.entity.YES);
	}

	@Override
	public List<ReviseRecord> listReviseRecord(String type, String objId, String fieldName)
	{
		return this.reviseRecordRepository.findByTypeAndObjIdAndFieldNameAndDelFlagOrderByReviseDateDesc(type, objId, fieldName, Constant.entity.YES);
	}

}
