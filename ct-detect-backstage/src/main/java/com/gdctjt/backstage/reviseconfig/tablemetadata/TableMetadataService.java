package com.gdctjt.backstage.reviseconfig.tablemetadata;

import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.core.constants.Constant;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * .
 * @author liyuci
 * @date 2022-03-17 14:46:24
 */
@Service
public class TableMetadataService extends BackService<TableMetadata> implements ITableMetadataService
{
	@Autowired
	ITableMetadataRepository tableMetadataRepository;

	@Override
	public List<String> listType(String appName)
	{
		return this.tableMetadataRepository.listType(appName, Constant.entity.YES);
	}

}
