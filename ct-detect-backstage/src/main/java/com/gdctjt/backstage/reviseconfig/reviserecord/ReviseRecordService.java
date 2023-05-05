package com.gdctjt.backstage.reviseconfig.reviserecord;

import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.RecordUser;
import com.gdctjt.backstage.testdetect.businesstable.reviewUser.ReviewUser;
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
	public List<ReviseRecord> listReviseRecord(String type, String objId)
	{
		return this.reviseRecordRepository.listField(type, objId, Constant.entity.YES);
	}

	@Override
	public List<ReviseRecord> listReviseRecord(String type, String objId, String fieldName)
	{
		//特殊处理记录人和复核人，获取指定Id的全部修改数据
		if(RecordUser.TYPE.equals(type) || ReviewUser.TYPE.equals(type))
		{
			return this.reviseRecordRepository.findByTypeAndObjIdAndDelFlagOrderByReviseDateDesc(type, objId, Constant.entity.YES);
		}
		return this.reviseRecordRepository.findByTypeAndObjIdAndFieldNameAndDelFlagOrderByReviseDateDesc(type, objId, fieldName, Constant.entity.YES);
	}

	@Override
	public List<ReviseRecord> findByObjIdIn(List<String> objIdList)
	{
		return this.reviseRecordRepository.findByDelFlagAndObjIdIn(Constant.entity.YES, objIdList);
	}

}
