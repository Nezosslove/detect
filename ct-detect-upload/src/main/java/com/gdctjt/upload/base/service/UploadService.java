package com.gdctjt.upload.base.service;

import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.service.BaseService;
import com.gdctjt.core.utils.Util;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Query;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UploadService<T> extends BaseService<T> implements IUploadService<T>
{

	@Autowired
	private EntityManagerFactory entityManagerFactory;

	
	/**
	 * 重写模糊搜索，包括使用releentity以及桩号
	 */
	@SuppressWarnings({"unchecked", "rawtypes", "unused"})
	@Override
	public Page<T> fuzzySearch(String search, Pageable pageable, String condition, String extraCondition, String extraConditionDateName)
	{
		EntityManager em = entityManagerFactory.createEntityManager();
		List<T> list = new ArrayList<>();
		Object obj = new Object();
		try
		{
			Class<? super T> tClass = getClazz();
			Class clazz = null;
			String className = tClass.getTypeName();
			clazz = Class.forName(className);
			String hql = "from " + className + " where delFlag=:delFlag ";
			String countHql = "";
			if(Util.blank.isNotBlank(condition))
			{
				//为了适应之前版本的condition(" xxxxx and "),这里额外做一些处理
				condition = condition.trim();
				// 去掉condition结尾的end，由下条拼装语句补充
				if(condition.endsWith("and"))
				{
					condition = condition.substring(0, condition.length()-3);
				}
				if(condition.startsWith("and"))
				{
					hql += condition;
				}
				else
				{
					hql += " and " + condition;
				}
			}
			Map<String,List<String>> map = new HashMap<String,List<String>>();
//			if(Util.blank.isNotBlank(search))
//			{
//				// ???为什么查询里面需要根据空号拆分？
//				String[] searchArray = search.split(" ");
//				hql += "and ( 0=1 ";
//				for(GridColumnInfo gridColumnInfo : listGridColumnInfo)
//				{// 只有string类型的字段才能进行模糊匹配
//					if(gridColumnInfo.getType().equals("String"))
//					{
//						for(int i = 0; i < searchArray.length; i++)
//						{
//							if(Util.blank.isNotBlank(gridColumnInfo.getRelaEntity()))
//							{
//								List<String> infos = commonFeign.findByGridColumnInfoAndContent(JSONObject.toJSONString(gridColumnInfo), searchArray[i]);
//								if(Util.blank.isNotBlank(infos))
//								{
//									map.put((gridColumnInfo.getName() + i), infos);
//									hql += " or " + gridColumnInfo.getName() + " in :" + (gridColumnInfo.getName() + i);
//								}
//							}
//							else
//							{
//								hql += " or " + gridColumnInfo.getName() + " like:" + (gridColumnInfo.getName() + i);
//							}
//						}
//					}
//				}
//				hql += ")";
//			}
			if(Util.blank.isNotBlank(extraCondition))
			{// 额外的查询条件不为空
//				hql = setExtraCondition(hql, extraConditionDateName, extraCondition);
			}

			countHql = "select count(*) " + hql;// 查询总记录数
			hql = getSortHql(hql, pageable.getSort());

			Query listJsonQuery = em.createQuery(hql);
			// 设置分页条件
			listJsonQuery.setFirstResult(pageable.getPageNumber() * pageable.getPageSize());
			listJsonQuery.setMaxResults(pageable.getPageSize());

			Query countQuery = em.createQuery(countHql);

			listJsonQuery.setParameter(Constant.entity.FIELD_DELFLAG, Constant.entity.YES);
			countQuery.setParameter(Constant.entity.FIELD_DELFLAG, Constant.entity.YES);
//			if(Util.blank.isNotBlank(search))
//			{
//				String[] searchArray = search.split(" ");
//				for(GridColumnInfo gridColumnInfo : listGridColumnInfo)
//				{
//					if(gridColumnInfo.getType().equals("String"))
//					{
//						for(int i = 0; i < searchArray.length; i++)
//						{
//							String str = searchArray[i];
//							if(Util.blank.isNotBlank(gridColumnInfo.getRelaEntity()))
//							{
//								if(Util.blank.isNotBlank(map.get(gridColumnInfo.getName() + i)))
//								{
//									listJsonQuery.setParameter(gridColumnInfo.getName() + i, map.get(gridColumnInfo.getName() + i));
//									countQuery.setParameter(gridColumnInfo.getName() + i, map.get(gridColumnInfo.getName() + i));
//								}
//							}
//							else
//							{
//								listJsonQuery.setParameter(gridColumnInfo.getName() + i, "%" + str + "%");
//								countQuery.setParameter(gridColumnInfo.getName() + i, "%" + str + "%");
//							}
//						}
//					}
//				}
//			}
			list = listJsonQuery.getResultList();
			obj = countQuery.getSingleResult();
		}
		catch(ClassNotFoundException e)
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
		PageImpl<T> pageImpl = new PageImpl<T>(list, pageable, (long)obj);
		return pageImpl;
	}
}
