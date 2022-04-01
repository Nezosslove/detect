package com.gdctjt.backstage.reviseconfig.tablemetadata;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * .
 * @author liyuci
 * @date 2022-03-17 15:28:10
 */
@Repository
public interface ITableMetadataRepository extends IBaseRepository<TableMetadata, String>
{

	/**
	 * 获取所有的类型信息.
	 * @author liyuci
	 * @date 2022-03-24 14:21:48
	 * @param appName
	 * @param delFlag
	 * @return
	 */
	@Query(value="select type from TableMetadata where appName=:appName and delFlag=:delFlag and type is not null")
	List<String> listType(@Param("appName") String appName, @Param("delFlag") String delFlag);
	
}
