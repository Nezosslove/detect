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

	@Query(value="select ReviseRecord from ReviseRecord where type=:type and objId=:objId and delFlag=:delFlag and fieldName is not null")
	List<ReviseRecord> listField(@Param("type") String type, @Param("objId") String objId, @Param("delFlag") String delFlag);
	
	/**
	 * 获取修订记录信息.
	 * @author liyuci
	 * @date 2022-03-20 18:11:39
	 * @param type
	 * @param objId
	 * @param fieldName
	 * @param delFlag
	 * @return
	 */
	List<ReviseRecord> findByTypeAndObjIdAndFieldNameAndDelFlagOrderByReviseDateDesc(String type, String objId, String fieldName, String delFlag);

	/**
	 * 获取指定类的Id的全部修订数据（用于记录人和复核人）
	 * @author houxiaohui
	 * @date 2022/6/17 13:52
	 * @param type
	 * @param objId
	 * @param delFlag
	 * @return java.util.List<com.gdctjt.backstage.reviseconfig.reviserecord.ReviseRecord>
	 */
	List<ReviseRecord> findByTypeAndObjIdAndDelFlagOrderByReviseDateDesc(String type, String objId, String delFlag);

	/**
	 * 根据objIdList获取修订数据
	 * @author linjianhui
	 * @date 2022/6/21 10:10
	 */
	List<ReviseRecord> findByDelFlagAndObjIdIn(String delFlag, List<String> objIdList);

}
