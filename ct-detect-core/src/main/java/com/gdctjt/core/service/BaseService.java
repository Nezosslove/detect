package com.gdctjt.core.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.NoResultException;
import javax.persistence.Query;
import javax.persistence.Transient;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

import cn.hutool.core.util.StrUtil;
import org.apache.commons.lang3.reflect.FieldUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Order;
import org.springframework.orm.jpa.EntityManagerFactoryUtils;
import org.springframework.transaction.annotation.Transactional;

import com.alibaba.fastjson.JSONObject;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.repository.IBaseRepository;
import com.gdctjt.core.utils.Util;
import lombok.extern.slf4j.Slf4j;

/**
 * 通用service
 * @author chenguang
 * @date 2019-06-23 11:39:16
 */
@Slf4j
@Transactional
public class BaseService<T> implements IService<T> 
{
	@Autowired
	public IBaseRepository<T, String> baseRepository;
	@Autowired
	private EntityManagerFactory entityManagerFactory;

	/**
	 * 获取JPA的EntityManager对象管理器.
	 * @author liyuci
	 * @date 2019-09-11 08:20:01
	 * @return
	 */
	public EntityManager getEntityManager()
	{
		return this.entityManagerFactory.createEntityManager();
	}

	
	@Override
	public boolean remove(String id)
	{
		if(Util.blank.isNotBlank(id))
		{
			List<String> listId = getListId(id);
			return remove(listId);
		}
		return false;
	}

	
	@Override
	public boolean remove(T t)
	{
		try
		{
			String id = Util.reflect.getString(t, "id");
			if(Util.blank.isNotBlank(id))
			{
				return remove(id);
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return false;
	}

	
	@Override
	public boolean removeByIds(List<String> ids)
	{
		if(Util.blank.isNotBlank(ids))
		{
			List<String> listId = new ArrayList<>();
			// 查出所有的id信息（如果是树节点就包含子节点id信息）.
			for(String id : ids)
			{
				id = id.trim();
				List<String> listIdTemp = getListId(id);
				if(Util.blank.isNotBlank(listIdTemp))
				{
					listId.addAll(listIdTemp);
				}
			}
			return remove(listId);
		}
		return false;
	}

	@Override
	public boolean removeByIds(String ids)
	{
		if(Util.blank.isNotBlank(ids))
		{
			List<String> idList = StrUtil.split(ids, StrUtil.COMMA);
			return removeByIds(idList);
		}
		return false;
	}

	/**
	 * 软删除数据信息.
	 * @author liyuci
	 * @date 2018-04-26 15:11:37
	 * @param listId
	 * @return
	 */
	
	private boolean remove(List<String> listId)
	{
		EntityManager em = entityManagerFactory.createEntityManager();
		int updateCount = 0;
		try
		{
			if(Util.blank.isNotBlank(listId))
			{
				String className = getClazz().getSimpleName();
				em.getTransaction().begin();
				Query query = em.createQuery("update " + className + " o set o.delFlag=:delFlag where o.id in :ids");
				query.setParameter("delFlag", Constant.operate.No);
				query.setParameter("ids", listId);
				updateCount = query.executeUpdate();
				em.getTransaction().commit();
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		finally
		{
			if(Util.blank.isNotBlank(em))
			{
				em.close();
			}
		}
		return updateCount > 0 ? true : false;
	}
	
	
	@Override
	public Set<String> getSubIds(String parentId, boolean isIncludeCurrentIdFlag) 
	{
		Set<String> idSet = new HashSet<>();
		List<String> listId = getListId(parentId, isIncludeCurrentIdFlag);
		if (Util.blank.isNotBlank(listId)) 
		{
			idSet.addAll(listId);
		}
		return idSet;
	}
	
	
	/**
	 * 获取数据的id信息集合（如果是树节点就包含子节点id信息）.
	 * 
	 * @author liyuci
	 * @date 2018-04-26 15:14:20
	 * @param id </p>
	 * @return </p>
	 */
	@SuppressWarnings("unchecked")
	private List<String> getListId(String id, boolean isIncludeCurrentIdFlag) {
		List<String> listId = new ArrayList<>();
		Class<? super T> clazz = getClazz();
		EntityManager em = null;
		try {
			em = getEntityManager();
			if (Util.blank.isNotBlank(id) && Util.blank.isNotBlank(clazz)) {
				// 去空格
				id = id.trim();
				// 1、（树结构）包含有parentIds字段信息的
				if (Util.reflect.isExistField(clazz, Constant.field.FIELD_PARENTIDS)) {
					String className = clazz.getSimpleName();
					// 获取所有的id信息包括所有子节点的id信息
					Query query = em.createQuery(
							"select id from " + className + " o where o.delFlag=:delFlag and o.parentIds like:id");
					query.setParameter(Constant.field.FIELD_DELFLAG, Constant.operate.YES);
					query.setParameter(Constant.field.FIELD_ID, "%" + id + "%");
					listId = query.getResultList();
				}
				// 是否包含当前节点
				if (isIncludeCurrentIdFlag) {
					listId.add(id);
				}
			}
		} catch (Exception e) {
			log.error(e.getMessage());
		} finally {
			EntityManagerFactoryUtils.closeEntityManager(em);
		}
		return listId;
	}
	
	/**
	 * 执行原生的sql语句.
	 * 
	 * @author liyuci
	 * @date 2019-08-13 15:21:57
	 * @param em
	 *            使用传入的方式让业务可以控制事务的提交（因为业务可能包含需要执行多个sql语句）
	 * @param sql
	 * @return
	 */
	public boolean executeSql(EntityManager em, String sql) 
	{
		int updateCount = 0;
		try 
		{
			if (Util.blank.isNotBlank(sql)) 
			{
				Query query = em.createNativeQuery(sql);
				updateCount = query.executeUpdate();
			}
		} 
		catch (Exception e) 
		{
			log.error(e.getMessage());
		}
		return updateCount > 0 ? true : false;
	}

	/**
	 * 执行原生的sql语句.
	 * 
	 * @author liyuci
	 * @date 2019-08-13 15:30:39
	 * @param em
	 * @param listSql
	 */
	public void executeSql(EntityManager em, List<String> listSql) 
	{
		try
		{
			if (Util.blank.isNotBlank(listSql))
			{
				Query query = null;
				for (String sql : listSql) 
				{
					query = em.createNativeQuery(sql);
					query.executeUpdate();
				}
			}
		} 
		catch (Exception e) 
		{
			log.error(e.getMessage());
		}
	}

	/**
	 * 执行原生的sql语句.
	 * 
	 * @author liyuci
	 * @date 2019-08-13 15:24:40
	 * @param sql
	 * @return
	 */
	public boolean executeSql(String sql) 
	{
		EntityManager em = getEntityManager();
		int updateCount = 0;
		try 
		{
			if (Util.blank.isNotBlank(sql))
			{
				em.getTransaction().begin();
				Query query = em.createNativeQuery(sql);
				updateCount = query.executeUpdate();
				em.getTransaction().commit();
			}
		}
		catch (Exception e) 
		{
			log.error(e.getMessage());
		} 
		finally 
		{
			EntityManagerFactoryUtils.closeEntityManager(em);
		}
		return updateCount > 0 ? true : false;
	}

	/**
	 * 执行原生sql获取个别字段信息.
	 * 
	 * @author liyuci
	 * @date 2019-08-13 15:47:36
	 * @param sql
	 * @return 只获取一个字段返回：List<字段类型>，多个字段返回：List<Object[]>
	 */
	public List<?> executeSqlForList(String sql) 
	{
		List<?> list = new ArrayList<>();
		EntityManager em = getEntityManager();
		try 
		{
			if (Util.blank.isNotBlank(sql)) 
			{
				Query query = em.createNativeQuery(sql);
				list = query.getResultList();
			}
		} 
		catch (Exception e) 
		{
			log.error(e.getMessage());
		} 
		finally 
		{
			EntityManagerFactoryUtils.closeEntityManager(em);
		}
		return list;
	}

	/**
	 * 获取数据的id信息集合（如果是树节点就包含子节点id信息）.
	 * @author liyuci
	 * @date 2018-04-26 15:14:20
	 * @param id
	 * @return
	 */
	@SuppressWarnings({ "unchecked" })
	public List<String> getListId(String id)
	{
		List<String> listId = new ArrayList<>();
		Class<? super T> clazz = getClazz();
		EntityManager em = entityManagerFactory.createEntityManager();
		try
		{
			if(Util.blank.isNotBlank(id) && Util.blank.isNotBlank(clazz))
			{
				// 去空格
				id = id.trim();
				if(Util.reflect.isExistField(clazz, "parentIds"))
				{// 1、（树结构）包含有parentIds字段信息的
					String className = clazz.getSimpleName();
					// 获取所有的id信息包括所有子节点的id信息
					Query query = em.createQuery("select id from " + className + " o where o.delFlag=:delFlag and o.parentIds like:id");
					query.setParameter("delFlag", Constant.operate.YES);
					query.setParameter(Constant.field.FIELD_ID, "%" + id + "%");
					listId = query.getResultList();
					// 需要删除数据id信息
					listId.add(id);
				}
				else
				{// 2、（非树结构）不包含parentIds字段信息的
					listId.add(id);
				}
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		finally
		{
			if(Util.blank.isNotBlank(em))
			{
				em.close();
			}
		}
		return listId;
	}

	/**
	 * 获取数据的id信息集合（如果是树节点就包含子节点id信息）包括已删除的.
	 * @author chenguang </p>
	 * @date 2020年12月13日下午4:16:11</p>
	 * @param id
	 * @return</p>
	 */
	@SuppressWarnings({ "unchecked" })
	public List<String> getListIdIncludingDel(String id)
	{
		List<String> listId = new ArrayList<>();
		Class<? super T> clazz = getClazz();
		EntityManager em = entityManagerFactory.createEntityManager();
		try
		{
			if(Util.blank.isNotBlank(id) && Util.blank.isNotBlank(clazz))
			{
				// 去空格
				id = id.trim();
				if(Util.reflect.isExistField(clazz, "parentIds"))
				{// 1、（树结构）包含有parentIds字段信息的
					String className = clazz.getSimpleName();
					// 获取所有的id信息包括所有子节点的id信息
					Query query = em.createQuery("select id from " + className + " o where o.parentIds like:id");
					query.setParameter(Constant.field.FIELD_ID, "%" + id + "%");
					listId = query.getResultList();
					// 需要删除数据id信息
					listId.add(id);
				}
				else
				{// 2、（非树结构）不包含parentIds字段信息的
					listId.add(id);
				}
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		finally
		{
			if(Util.blank.isNotBlank(em))
			{
				em.close();
			}
		}
		return listId;
	}

	/**
	 * 获取泛型的class.
	 * @author liyuci
	 * @date 2018-04-26 16:10:35
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public Class<? super T> getClazz()
	{
		Class<? super T> clazz = (Class<T>)((ParameterizedType)getClass().getGenericSuperclass()).getActualTypeArguments()[0];
		return clazz;
	}

	@Override
	public void removeForHard(String id)
	{
		this.baseRepository.deleteById(id);
	}

	@Override
	public void removeForHard(T t)
	{
		 this.baseRepository.delete(t);
	}

	@Override
	public T getOne(String id)
	{
		return this.baseRepository.getOne(id);
	}

	@Override
	public Page<T> list(Pageable pageable)
	{
		return this.baseRepository.findAll(pageable);
	}

	@Override
	@SuppressWarnings({ "unchecked" })
	public String getParentIds(String id)
	{
		Class<? super T> clazz = getClazz();
		EntityManager em = entityManagerFactory.createEntityManager();
		try
		{
			// 存在parentIds字段
			if(Util.blank.isNotBlank(id) && Util.reflect.isExistField(clazz, Constant.field.FIELD_PARENTIDS))
			{
				String className = clazz.getSimpleName();
				em.getTransaction().begin();
				// 获取所有的id信息包括所有子节点的id信息
				Query query = em.createQuery("select " + Constant.field.FIELD_PARENTIDS + " from " + className + " o where o.id=:id");
				query.setParameter(Constant.field.FIELD_ID, id);
				List<String> listParentIds = query.getResultList();
				em.getTransaction().commit();
				if(!listParentIds.isEmpty())
				{
					return listParentIds.get(0);
				}
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		finally
		{
			if(Util.blank.isNotBlank(em))
			{
				em.close();
			}
		}
		return "";
	}

	@SuppressWarnings({ "unchecked" })
	public List<T> listSub(String parentId)
	{
		EntityManager em = entityManagerFactory.createEntityManager();
		List<T> list = new ArrayList<>();
		try
		{
			Class<? super T> clazz = getClazz();
			String className = clazz.getSimpleName();
			Query query = em.createQuery("from " + className + " o where o.delFlag=:delFlag and o.parentIds like:parentId");
			query.setParameter(Constant.field.FIELD_DELFLAG, Constant.operate.YES);
			query.setParameter(Constant.field.FIELD_PARENTID, "%" + parentId + "%");
			list = query.getResultList();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		finally
		{
			if(Util.blank.isNotBlank(em))
			{
				em.close();
			}
		}
		return list;
	}

	@Override
	public List<T> list()
	{
		return this.baseRepository.findAll();
	}

	@SuppressWarnings({ "unchecked" })
	public List<T> listByDelFlag(String delFlag)
	{
		EntityManager em = entityManagerFactory.createEntityManager();
		List<T> list = new ArrayList<>();
		try
		{
			Class<? super T> clazz = getClazz();
			String className = clazz.getSimpleName();
			String hql = "from " + className + "";
			if(Util.reflect.isExistField(clazz, Constant.field.FIELD_DELFLAG))
			{
				hql += " where " + Constant.field.FIELD_DELFLAG + " =:" + Constant.field.FIELD_DELFLAG;
			}
			Query listQuery = em.createQuery(hql);
			if(Util.reflect.isExistField(clazz, Constant.field.FIELD_DELFLAG))
			{
				listQuery.setParameter(Constant.field.FIELD_DELFLAG, delFlag);
			}
			list = listQuery.getResultList();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		finally
		{
			if(Util.blank.isNotBlank(em) && em.isOpen())
			{
				em.close();
			}
		}
		return list;
	}

	
	@Override
	public T saveOrUpdate(T t) {
		Class<? super T> clazz = getClazz();
		// 若存在sortorder字段，对该字段填入值
		try
		{
			// 存在sortOrder字段
			if(Util.reflect.isExistField(clazz, Constant.field.FIELD_SORTORDER))
			{
				Long sortOrder = Util.reflect.getLong(t, Constant.field.FIELD_SORTORDER);
				if(Util.blank.isBlank(sortOrder) || sortOrder == 0)
				{
					Util.reflect.setProperty(t, Constant.field.FIELD_SORTORDER, nextSortOrder());
				}
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return this.baseRepository.save(t);
	}

	@SuppressWarnings({ "unchecked" })
	@Override
	public Long nextSortOrder() {
		EntityManager em = entityManagerFactory.createEntityManager();
		Long sortOrder = 0L;
		try
		{
			CriteriaBuilder cb = em.getCriteriaBuilder();
			CriteriaQuery<Long> cq = cb.createQuery(Long.class);
			Root<T> root = (Root<T>)cq.from(getClazz());
			cq.select(root.get(Constant.field.FIELD_SORTORDER));
			cq.orderBy(cb.desc(root.get(Constant.field.FIELD_SORTORDER)));
			TypedQuery<Long> typedQuery = em.createQuery(cq).setFirstResult(0).setMaxResults(1);
			sortOrder = typedQuery.getSingleResult();
		}
		catch(NoResultException e)
		{
			// 查询结果为无,报此异常
			e.printStackTrace();
		}
		finally
		{
			if(Util.blank.isNotBlank(em))
			{
				em.close();
			}
		}
		if(Util.blank.isNotBlank(sortOrder))
		{
			return sortOrder + 1L;
		}
		else
		{
			return 0L;
		}
	}

	
	@Override
	public Long nextSortOrderByParentId(String parentId) {
		EntityManager em = entityManagerFactory.createEntityManager();
		Long sortOrder = 0L;
		try
		{
			Class<? super T> clazz = getClazz();
			String className = clazz.getSimpleName();
			// 获取所有的id信息包括所有子节点的id信息
			Query query = em.createQuery("select max(sortOrder) from " + className + " o where o.parentId=:parentId");
			query.setParameter(Constant.field.FIELD_PARENTID, parentId);
			Object obj = query.getSingleResult();
			if(Util.blank.isNotBlank(obj))
			{
				sortOrder = (Long)obj;
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		finally
		{
			if(Util.blank.isNotBlank(em))
			{
				em.close();
			}
		}
		return sortOrder + 1;
	}

	@SuppressWarnings({ "unchecked" })
	@Override
	public List<String> getIdsByParentId(String parentId) {
		EntityManager em = entityManagerFactory.createEntityManager();
		List<String> listIds = new ArrayList<>();
		try
		{
			Class<? super T> clazz = getClazz();
			String className = clazz.getSimpleName();
			// 获取所有的id信息包括所有子节点的id信息
			Query query = em.createQuery("select id from " + className + " o where o.parentId=:parentId and delFlag=:delFlag order by sortOrder asc");
			query.setParameter(Constant.field.FIELD_PARENTID, parentId);
			query.setParameter(Constant.field.FIELD_DELFLAG, Constant.operate.YES);
			listIds = query.getResultList();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		finally
		{
			if(Util.blank.isNotBlank(em))
			{
				em.close();
			}
		}
		return listIds;
	}

	
	@Override
	public void reUpdateSortOrder(List<String> listIds) {
		if(Util.blank.isNotBlank(listIds))
		{
			Class<? super T> clazz = getClazz();
			String className = clazz.getSimpleName();
			List<String> listJpql = new ArrayList<>();
			String jpqlFormat = "update " + className + " set " + Constant.field.FIELD_SORTORDER + "=%s where id='%s'";
			int sortOrder = 1;
			for(String id : listIds)
			{
				String sql = String.format(jpqlFormat, sortOrder++, id);
				listJpql.add(sql);
			}
			batchJpql(listJpql);
		}
	}

	
	@Override
	public void batchJpql(List<String> listJpql) {
		if(Util.blank.isNotBlank(listJpql))
		{
			EntityManager em = entityManagerFactory.createEntityManager();
			try
			{
				em.getTransaction().begin();
				Query query = null;
				for(String jpql : listJpql)
				{
					query = em.createQuery(jpql);
					query.executeUpdate();
				}
				em.getTransaction().commit();
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
			finally
			{
				if(Util.blank.isNotBlank(em))
				{
					em.close();
				}
			}
		}
	}

	
	@Override
	public void batchUpdate(List<T> list)
	{
		if(Util.blank.isNotBlank(list))
		{
			EntityManager em = entityManagerFactory.createEntityManager();
			try
			{
				em.getTransaction().begin();
				for(int i = 0; i < list.size(); i++)
				{
					em.merge(list.get(i));
					if(i % 30 == 0)
					{
						em.flush();
						em.clear();
					}
				}
				em.getTransaction().commit();
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
			finally
			{
				if(Util.blank.isNotBlank(em))
				{
					em.close();
				}
			}
		}
	}

	
	@Override
	public void batchInsert(List<T> list)
	{
		EntityManager em = null;
		try
		{
			em = getEntityManager();
			if(Util.blank.isNotBlank(list))
			{
				em.getTransaction().begin();
				for(int i = 0; i < list.size(); i++)
				{
					em.persist(list.get(i));
					if(i % 30 == 0)
					{
						em.flush();
						em.clear();
					}
				}
				em.getTransaction().commit();
			}
		}
		catch(Exception e)
		{
			log.error(e.getMessage());
		}
		finally
		{
			EntityManagerFactoryUtils.closeEntityManager(em);
		}
	}
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@Override
	public Page<T> fuzzySearch(String search, Pageable pageable, String condition, String extraCondition,
			String extraConditionDateName)
	{
		EntityManager em = null;
		List<T> list = new ArrayList<>();
		Object obj = new Object();
		try
		{
			em = getEntityManager();
			Class<? super T> tClass = getClazz();
			Class clazz = null;
			String className = tClass.getTypeName();
			clazz = Class.forName(className);
			// 反射获取当前模块的实体类的属性
			Field[] declaredFields = FieldUtils.getAllFields(tClass);
			// 兼容不传输列信息的展示，即对listGridColumnInfo进行判断
			List<String> columnName = new ArrayList<>();
			if (Util.blank.isNotBlank(Util.request.getRequest().getParameter("listGridColumnInfo")))
			{
				columnName = Arrays.asList(Util.request.getRequest().getParameter("listGridColumnInfo").split(","));
			}
			StringBuffer hql = new StringBuffer();
			hql.append("from ").append(className).append(" where ").append(condition);
			String countHql = "";
			// 额外的查询条件不为空
			if (Util.blank.isNotBlank(extraCondition))
			{
				hql = new StringBuffer(setExtraCondition(hql.toString(), extraConditionDateName, extraCondition));
			}
			// 模糊查询：search查询条件不为空，且listGridColumnInfo参数不为空
			if (Util.blank.isNotBlank(search) && Util.blank.isNotBlank(columnName))
			{
				String[] searchArray = search.split(" ");
				hql.append("(");
				for (Field field : declaredFields)
				{
					if (columnName.contains(field.getName()) && !field.isAnnotationPresent(Transient.class))
					{
						//string类型的字段进行模糊匹配
						if(field.getType() == String.class)
						{
							for (int i = 0; i < searchArray.length; i++)
							{
								hql.append(field.getName()).append(" like '%").append(searchArray[i]).append("%'").append(" or ");
							}
						}
						//时间类型查询，支持yyyy-MM-dd日期等值查询DATE_FORMAT(backDate,'%Y-%m-%d %h:%i:%s')
						if((field.getType() == Date.class || field.getType() == LocalDateTime.class))
						{
							for (int i = 0; i < searchArray.length; i++)
							{
								if(isValidDate("yyyy-MM-dd", searchArray[i]))
								{
									hql.append("DATE_FORMAT(").append(field.getName()).append(",'%Y-%m-%d')").append(" = '").append(searchArray[i]).append("'").append(" or ");
								}
								else if(isValidDate("yyyy-MM", searchArray[i]))
								{
									hql.append("DATE_FORMAT(").append(field.getName()).append(",'%Y-%m')").append(" = '").append(searchArray[i]).append("'").append(" or ");
								}
								else if(isValidDate("yyyy", searchArray[i]))
								{
									hql.append("DATE_FORMAT(").append(field.getName()).append(",'%Y')").append(" = '").append(searchArray[i]).append("'").append(" or ");
								}
							}
						}
					}

				}
				hql = new StringBuffer(hql.substring(0, hql.length() - 3));
				hql.append(") and ");
			}
			// 判断查询的类是否包含有delFlag字段
			boolean isIncludeDelFlag = Util.reflect.isExistField(clazz, Constant.operate.FIELD_DELFLAG);
			String delFlagHql = null;
			if (isIncludeDelFlag)
			{
				delFlagHql = " delFlag=:delFlag";
			}
			else if(Util.blank.isBlank(extraCondition) && Util.blank.isBlank(condition) && Util.blank.isBlank(search))
			{
				delFlagHql = " 1=1";
			}
			hql.append(delFlagHql);
			countHql = "select count(*) " + hql.toString();// 查询总记录数
			Query listJsonQuery = em.createQuery(getSortHql(hql.toString(), pageable.getSort()));
			// 设置分页条件
			listJsonQuery.setFirstResult(pageable.getPageNumber() * pageable.getPageSize());
			listJsonQuery.setMaxResults(pageable.getPageSize());

			Query countQuery = em.createQuery(countHql);
			if (isIncludeDelFlag)
			{
				listJsonQuery.setParameter(Constant.operate.FIELD_DELFLAG, Constant.operate.YES);
				countQuery.setParameter(Constant.operate.FIELD_DELFLAG, Constant.operate.YES);
			}
			list = listJsonQuery.getResultList();
			obj = countQuery.getSingleResult();
		} 
		catch (ClassNotFoundException e) 
		{
			log.error(e.getMessage());
		} 
		finally 
		{
			EntityManagerFactoryUtils.closeEntityManager(em);
		}
		PageImpl<T> pageImpl = new PageImpl<T>(list, pageable, (long) obj);
		return pageImpl;
	}
	
	/**
	 * 根据排列字段进行组合查询语句
	 *
	 * @param hql
	 * @param sort
	 * @return
	 * @author chenxiang
	 * @date 2019年9月5日 下午4:16:42
	 */
	protected String getSortHql(String hql, Sort sort) {

		StringBuffer str = new StringBuffer();

		for (Order order : sort) {
			str.append(order.getProperty()).append(" ").append(order.getDirection()).append(",");
		}
		if (Util.blank.isNotBlank(str.toString()))
		{
			hql += " order by " + str.substring(0, str.lastIndexOf(","));
		}
		return hql.toString();
	}
	
	/**
	 * 设置查询的额外条件
	 *
	 * @author chenguang
	 *         </p>
	 * @date 2019-01-24 15:47:03
	 *       </p>
	 * @param dateParam
	 * @param extraCondition
	 * @return
	 *         </p>
	 */
	private String setExtraCondition(String hqlString, String dateParam, String extraCondition)
	{
		JSONObject jsonObject = JSONObject.parseObject(extraCondition);
		Set<String> keySet = jsonObject.keySet();
		int year = 0;
		int month = 0;
		int day = 0;
		StringBuffer hql = new StringBuffer(hqlString);
		for (String key : keySet)
		{
			if (Util.blank.isBlank(jsonObject.get(key)))
			{
				// 如果是空，则跳过
				continue;
			}
			String value = jsonObject.get(key).toString();
			if (Util.blank.isBlank(value))
			{
				// 如果是空，则跳过
				continue;
			}
			if (key.equals("year") && Util.blank.isNotBlank(dateParam))
			{
				year = Integer.parseInt(value);
			}
			else if (key.equals("month") && Util.blank.isNotBlank(dateParam))
			{
				month = Integer.parseInt(value);
			}
			else if (key.equals("day") && Util.blank.isNotBlank(dateParam))
			{
				day = Integer.parseInt(value);
			}
			else if (value.contains(","))
			{
				String[] values = value.split(",");
				StringBuffer sbf = new StringBuffer();
				sbf.append("(");
				for (String val : values)
				{
					sbf.append("'").append(val).append("',");
				}
				String list = sbf.substring(0, sbf.length() - 1) + ")";
				hql.append(key).append(" in ").append(list).append(" and ");
			}
			else
			{
				hql.append(key).append("= '").append(value).append("' and ");
			}
		}
		if (year != 0)
		{
			hql.append("year(").append(dateParam).append(")='").append("' and ");
		}
		if (month != 0)
		{
			hql.append(" month(").append(dateParam).append(")='").append("' and ");
		}
		if (day != 0)
		{
			hql.append(" day(").append(dateParam).append(")='").append("' and ");
		}
		return hql.toString();
	}
	
	private boolean isValidDate(String dateFormat, String str)
	{
		boolean convertSuccess=true;
	    //指定日期格式为四位年/两位月份/两位日期，注意yyyy-MM-dd区分大小写；
	    SimpleDateFormat format = new SimpleDateFormat(dateFormat);
	    try
	    {
	    	// 设置lenient为false. 否则SimpleDateFormat会比较宽松地验证日期，比如2007/02/29会被接受，并转换成2007/03/01
	    	format.setLenient(false);
	    	format.parse(str);
	    }
	    catch (ParseException e)
	    {
	    	// e.printStackTrace();
	    	convertSuccess=false;
	    }
	    return convertSuccess;
	}
	
	@Override
	public boolean validateUnique(String id, String field, String fieldValue)
	{
		EntityManager em = entityManagerFactory.createEntityManager();
		boolean result = false;
		try
		{
			Class<? super T> clazz = getClazz();
			String className = clazz.getSimpleName();
			// 判断查询的类是否包含有字段
			boolean isIncludeField = Util.reflect.isExistField(clazz, field);
			Object object = new Object();
			if(Util.blank.isNotBlank(id) && isIncludeField)
			{
				Query query = em.createQuery("select count(*) from " + className + " o where o." + field + "=:" + field + " and o.id!=:id and o.delFlag=:delFlag");
				query.setParameter(field, fieldValue);
				query.setParameter(Constant.field.FIELD_ID, id);
				query.setParameter(Constant.field.FIELD_DELFLAG, Constant.operate.YES);
				object = query.getSingleResult();
			}
			else if(Util.blank.isBlank(id) && isIncludeField)
			{
				Query query = em.createQuery("select count(*) from " + className + " o where o." + field + "=:" + field + " and o.delFlag=:delFlag");
				query.setParameter(field, fieldValue);
				query.setParameter(Constant.field.FIELD_DELFLAG, Constant.operate.YES);
				object = query.getSingleResult();
			}
			//false已存在编号，true不存在编号
			result = (long) object <= 0;
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		finally
		{
			if(Util.blank.isNotBlank(em))
			{
				em.close();
			}
		}
		return result;
	}

	@SuppressWarnings("static-access")
	public Page executeSqlForPage(String querySql, String countSql, Pageable pageable)
	{
		List<?> list = new ArrayList<>();
		Object obj = new Object();
		EntityManager em = getEntityManager();
		try {
			if (Util.blank.isNotBlank(querySql)) {
				Query query = em.createNativeQuery(querySql);
				query.setFirstResult(pageable.getPageNumber() * pageable.getPageSize());
				query.setMaxResults(pageable.getPageSize());
				list = query.getResultList();
				Query countQuery = em.createNativeQuery(countSql);
				obj = countQuery.getSingleResult();
			}
		} catch (Exception e) {
			log.error(e.getMessage());
		} finally {
			EntityManagerFactoryUtils.closeEntityManager(em);
		}
		Number num = (Number) obj;
		PageImpl pageImpl = new PageImpl(list, pageable, num.longValue());
		return pageImpl;
	}

	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public List<T> fuzzyQuerySearch(String search, String condition, String extraCondition, String extraConditionDateName, String orderBy, List<String> columnName)
	{
		EntityManager em = null;
		List<T> list = new ArrayList<>();
		try {
			em = getEntityManager();
			Class<? super T> tClass = getClazz();
			Class clazz = null;
			String className = tClass.getTypeName();
			clazz = Class.forName(className);
			Field[] declaredFields = FieldUtils.getAllFields(tClass); // 反射获取当前模块的实体类
			// 兼容不传输列信息的展示，即对listGridColumnInfo进行判断
//			List<String> columnName = new ArrayList<>();
//			if (Util.blank.isNotBlank(Util.request.getRequest().getParameter("listGridColumnInfo"))) {
//				columnName = Arrays.asList(Util.request.getRequest().getParameter("listGridColumnInfo").split(","));
//			}
			// 判断查询的类是否包含有delFlag字段
			boolean isIncludeDelFlag = Util.reflect.isExistField(clazz, Constant.field.FIELD_DELFLAG);
			String delFlagHql = " 1=1 and ";
			if (isIncludeDelFlag) {
				delFlagHql = " delFlag=:delFlag and ";
			}
			StringBuffer hql = new StringBuffer();
			hql.append("from ").append(className).append(" where ").append(delFlagHql).append(condition);
			if (Util.blank.isNotBlank(search))
			{
				String[] searchArray = search.split(" ");
				hql.append("(");
				for (Field field : declaredFields)
				{// 只有string类型的字段才能进行模糊匹配
					if (field.getType() == String.class && columnName.contains(field.getName()) && !field.isAnnotationPresent(Transient.class)) {
						for (int i = 0; i < searchArray.length; i++)
						{
							hql.append(field.getName()).append(" like:").append(field.getName()).append(i).append(" or ");
						}
					}
				}
				hql = new StringBuffer(hql.substring(0, hql.length() - 3));
				hql.append(")");
			}
			else
			{
				hql = new StringBuffer(hql.substring(0, hql.length() - 5));
			}
			if (Util.blank.isNotBlank(extraCondition))
			{// 额外的查询条件不为空
				hql = new StringBuffer(setExtraCondition(hql.toString(), extraConditionDateName, extraCondition));
			}
			// 排序
			if(Util.blank.isNotBlank(orderBy))
			{
				hql.append(orderBy);
			}
			Query listJsonQuery = em.createQuery(hql.toString());
			if (isIncludeDelFlag)
			{
				listJsonQuery.setParameter(Constant.field.FIELD_DELFLAG, Constant.operate.YES);
			}
			if (Util.blank.isNotBlank(search))
			{
				String[] searchArray = search.split(" ");
				for (Field field : declaredFields)
				{// 只有string类型的字段才能进行模糊匹配
					if (field.getType() == String.class && columnName.contains(field.getName()) && !field.isAnnotationPresent(Transient.class))
					{
						for (int i = 0; i < searchArray.length; i++)
						{
							String str = searchArray[i];
							listJsonQuery.setParameter(field.getName() + i, "%" + str + "%");
						}
					}
				}
			}
			list = listJsonQuery.getResultList();
		}
		catch (ClassNotFoundException e)
		{
			log.error(e.getMessage());
		}
		finally {
			EntityManagerFactoryUtils.closeEntityManager(em);
		}
		return list;
	}

	@Override
	public T saveOrUpdateWithNumeric(T t)
	{
		Class<? super T> clazz = getClazz();
		// 若存在sortorder字段，对该字段填入值
		try {
			// 存在sortOrder字段
			if (Util.reflect.isExistField(clazz, Constant.field.FIELD_SORTORDER))
			{
				Long sortOrder = Util.reflect.getLong(t, Constant.field.FIELD_SORTORDER);
				if (Util.blank.isBlank(sortOrder) || sortOrder == 0)
				{
					Util.reflect.setProperty(t, Constant.field.FIELD_SORTORDER, nextSortOrder());
				}
			}
			String id = Util.reflect.getString(t, Constant.field.FIELD_ID);
			// 不为空则将传过来的对象字段赋值给根据id查出的对象
			if (Util.blank.isNotBlank(id))
			{
				T oldT = this.baseRepository.findById(id).get();
				String[] propertyNames = Util.reflect.getNullPropertyNamesWithoutNumeric(t);
				BeanUtils.copyProperties(t, oldT, propertyNames);
				return this.baseRepository.save(oldT);
			}
			else
			{
				return this.baseRepository.save(t);
			}
		}
		catch (Exception e)
		{
			log.error(e.getMessage());
		}
		return null;
	}

}
