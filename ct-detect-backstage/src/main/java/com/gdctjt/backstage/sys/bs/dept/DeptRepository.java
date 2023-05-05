package com.gdctjt.backstage.sys.bs.dept;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.gdctjt.core.repository.IBaseRepository;

/**
 * 部门repository
 * 
 * @author chenguang
 * @date 2021年7月20日上午9:31:03
 */
public interface DeptRepository extends IBaseRepository<Dept, String>
{

	/**
	 * 移除部门
	 * 
	 * @author chenguang
	 * @date 2021年7月20日上午9:31:13
	 * @param delFlag
	 * @param id
	 */
	@Transactional
	@Modifying(clearAutomatically = true)
	@Query("update Dept d set d.delFlag=0 where d.delFlag=:delFlag and d.id=:id")
	public void removeById(@Param("delFlag") String delFlag, @Param("id") String id);

	/**
	 * 查询所有部门
	 * 
	 * @author chenguang
	 * @date 2021年7月20日上午9:31:22
	 * @param delFlag
	 * @return
	 */
	public List<Dept> findByDelFlagOrderBySortOrderAsc(String delFlag);

	/**
	 * 统计部门名称
	 * 
	 * @author chenguang
	 * @date 2021年7月20日上午9:31:48
	 * @param name
	 * @param id
	 * @param delFlag
	 * @return
	 */
	public Integer countByNameAndIdNotAndDelFlag(String name, String id, String delFlag);

	public Integer countByNameAndDelFlag(String name, String yes);

	public Integer countByCodeAndDelFlag(String code, String yes);

	public Integer countByCodeAndIdNotAndDelFlag(String code, String id, String yes);

	@Query("select id from Dept where parentIds like %?1% and delFlag=?2")
	public List<String> findByParentId(String deptId, String delFlag);

	/**
	 * 获取指定部门信息
	 * @author houxiaohui
	 * @date 2022/3/25 11:35
	 * @param deptIdList	部门Id列表
	 * @param delFlag	删除标识
	 * @return java.util.List<com.gdctjt.backstage.sys.bs.dept.Dept>
	 */
	List<Dept> findByIdInAndDelFlag(List<String> deptIdList, String delFlag);

	/**
	 * 获取指定部门信息
	 * @author houxiaohui
	 * @date 2022/3/31 11:21
	 * @param id	id
	 * @param delFlag 删除标识
	 * @return com.gdctjt.backstage.sys.bs.dept.Dept
	 */
	Dept findByIdAndDelFlag(String id, String delFlag);

	@Query("select id from Dept where name like %?1% and delFlag = ?2")
    List<String> findIdListByNameLike(String deptName, String delFlag);

	@Query("select id from Dept where name in (?1) and delFlag = ?2")
	List<Dept> findByNameIn(List<String> names, String delFlag);

	@Query("select name from Dept where id = ?1")
    String getNameById(String id);
}
