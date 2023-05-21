package com.gdctjt.backstage.testdetect.instrument;

import com.gdctjt.core.repository.IBaseRepository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @author houxiaohui
 * @date 2022/6/28 16:02
 */
@Repository
public interface InstrumentRepository extends IBaseRepository<Instrument, String>
{
    /**
     * 模糊搜索名称
     * @author houxiaohui
     * @date 2022/6/30 9:50
     * @param name	名称
     * @param delFlag	删除标识
     * @return java.util.List<java.lang.String>
     */
    @Query(value = "SELECT DISTINCT name FROM td_instrument WHERE name LIKE :name AND del_flag = :delFlag ", nativeQuery = true)
    List<String> searchName(@Param("name")String name, @Param("delFlag")String delFlag);

    /**
     * 获取全部数据按编号顺序
     * @author houxiaohui
     * @date 2022/6/30 11:44
     * @param delFlag
     * @return java.util.List<com.gdctjt.backstage.testdetect.instrument.Instrument>
     */
    List<Instrument> findByDelFlagOrderByCodeAsc(String delFlag);

    /**
     * 获取用户有权限的数据
     * @author leiyunhong
     * @date 2023-02-23 16:15:58
     * @param deptIdList 机构ids
     * @param delFlag 删除标识
     */
    List<Instrument> findByDeptIdInAndDelFlagOrderByCodeAsc(List<String> deptIdList, String delFlag);

    /**
     * 获取用户有权限的数据
     * @author leiyunhong
     * @date 2023-02-23 16:15:58
     * @param deptId 机构ids
     * @param delFlag 删除标识
     */
    List<Instrument> findByDeptIdAndDelFlagOrderByCodeAsc(String deptId, String delFlag);

	/**
	 *
	 * @author xiaoqiang
	 * @date 2023年5月12日
	 * @param idList
	 * @param delFlag
	 * @return List<Instrument>
	 */
	List<Instrument> findByIdInAndDelFlag(List<String> idList, String delFlag);

    /**
     * 通过code查询设备信息
     * @author leiyunhong
     * @date 2023-05-19 08:51:20
     * @param code 编码
     * @param delFlag 删除标识
     */
    List<Instrument> findByCodeInAndDelFlag(List<String> code, String delFlag);

    /**
     * 通过code查询设备信息
     * @author leiyunhong
     * @date 2023-05-19 08:51:20
     * @param code 编码
     * @param delFlag 删除标识
     */
    Instrument findByCodeAndDelFlag(String code, String delFlag);
}
