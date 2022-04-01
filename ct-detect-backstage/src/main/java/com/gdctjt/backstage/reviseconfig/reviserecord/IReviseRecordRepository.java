package com.gdctjt.backstage.reviseconfig.reviserecord;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * .
 * @author liyuci
 * @date 2022-03-20 10:15:13
 */
@Repository
public interface IReviseRecordRepository extends IBaseRepository<ReviseRecord, String>
{
	/**
	 * 获取修订的字段信息.
	 * @author liyuci
	 * @date 2022-03-20 17:37:19
	 * @param type
	 * @param objId
	 * @param delFlag
	 * @return
	 */
	@Query(value="select distinct fieldName from ReviseRecord where type=:type and objId=:objId and delFlag=:delFlag and fieldName is not null")
	List<String> listFieldName(@Param("type") String type, @Param("objId") String objId, @Param("delFlag") String delFlag);
	
	/**
	 * 获取修订记录信息.
	 * @author liyuci
	 * @date 2022-03-20 18:11:39
	 * @param clazzName
	 * @param id
	 * @param fieldName
	 * @param delFlag
	 * @return
	 */
	List<ReviseRecord> findByTypeAndObjIdAndFieldNameAndDelFlagOrderByReviseDateDesc(String type, String objId, String fieldName, String delFlag);
}
