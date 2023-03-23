package com.gdctjt.core.controller;

import cn.hutool.core.util.StrUtil;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.*;
import com.gdctjt.core.propertyeditors.DateEditor;
import com.gdctjt.core.propertyeditors.DoubleEditor;
import com.gdctjt.core.service.IService;
import com.gdctjt.core.utils.Util;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.InitBinder;

import javax.servlet.http.HttpServletRequest;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Slf4j
public class BaseController<T>
{

	@Autowired
	public IService<T> service;

	@InitBinder
	protected void initBinder(WebDataBinder binder)
	{
		binder.registerCustomEditor(Date.class, new DateEditor());
		binder.registerCustomEditor(Double.class, new DoubleEditor());
	}

	protected List<String> getListId(String ids)
	{
		List<String> listId = new ArrayList<>();
		if (StrUtil.isBlank(ids))
		{
			return listId;
		}
		String[] arrId = ids.split(StrUtil.COMMA);
		for (String id : arrId)
		{
			id = id.trim();
			if (Util.blank.isNotBlank(id))
			{
				listId.add(id);
			}
		}
		return listId;
	}

	/**
	 * 表格数据封装
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2019-10-22 10:09:00
	 *       </p>
	 * @param page 查询到的列表数据
	 * @param map  封装map
	 * @param flag 是否查询功能和表格按钮
	 * @return
	 *         </p>
	 */
	@Deprecated
	public RestResult<Map<String, Object>> toListPage(Page<?> page, Map<String, Object> map, boolean flag)
	{
		map.put("pageNo", page.getNumber());
		map.put("pageSize", page.getSize());
		map.put("total", page.getTotalElements());
		map.put("totalPage", page.getTotalPages());
		map.put("list", page.getContent());
		return RestResult.ok(map);
	}

	/**
	 * 表单数据封装
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2019-10-22 14:14:24
	 *       </p>
	 * @param department 查询到的实体对象
	 * @param map        封装map
	 * @param flag       是否查询功能和表格按钮
	 * @return
	 *         </p>
	 */
	@Deprecated
	public RestResult<Map<String, Object>> toFormPage(T t, Map<String, Object> map)
	{
		map.put("entity", t);
		return RestResult.ok(map);
	}

	/**
	 * 树数据封装
	 * 
	 * @author chenguang
	 * @date 2021年6月30日上午10:00:35
	 * @param tree
	 * @param map
	 * @return
	 */
	@Deprecated
	public RestResult<Map<String, Object>> toTreePage(List<ZtreeEntity> tree, Map<String, Object> map)
	{
		map.put("treeList", tree);
		return RestResult.ok(map);
	}

	/**
	 * 获取用户角色
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2019-10-21 15:45:54
	 *       </p>
	 * @return
	 *         </p>
	 */
	@SuppressWarnings("unchecked")
	public List<String> getUserRole()
	{
		return new Gson().fromJson(Util.request.getRequest().getHeader("userRole"), List.class);
	}

	/**
	 * 获取当前请求的用户Id
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2019-10-23 13:51:51
	 *       </p>
	 * @return
	 *         </p>
	 */
	public String getUserId()
	{
		return (String) Util.request.getRequest().getHeader("userId");
	}

	/**
	 * 获取当前登录用户的姓名
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2020-06-15 14:08:45
	 *       </p>
	 * @return
	 *         </p>
	 */
	public String getOriginalUserName()
	{
		String originalName = "";
		try
		{
			originalName = (String) URLDecoder.decode((String) Util.request.getRequest().getHeader("originalName"),
					"UTF-8");
		}
		catch (Exception e)
		{
			log.error("获取当前登录用户的姓名request::" + Util.exceptionUtil.stackTraceToString(e));
		}
		return originalName;
	}

	/**
	 * 获取用户姓名
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2020-06-15 14:09:29
	 *       </p>
	 * @return
	 *         </p>
	 */
	public String getUserName()
	{
		return (String) Util.request.getRequest().getHeader("userName");
	}

	/**
	 * 建立分页的信息.
	 *
	 * @author liyuci
	 * @date 2018-04-19 14:12:31
	 * @param pageNo
	 * @param pageSize
	 * @param fieldName
	 * @param direction
	 * @return
	 */
	public Pageable buildPageRequest(GridPageInfo gridPageInfo)
	{
		// 排序的字段名称
		String fieldName = gridPageInfo.getSort();
		// 排序的方向
		String direction = gridPageInfo.getDirection();
		Direction sortDirection = Direction.DESC;
		if (Util.blank.isNotBlank(direction) && direction.toLowerCase().equals(Constant.operate.ASC))
		{
			sortDirection = Direction.ASC;
		}
		Class<? super T> clazz = this.service.getClazz();

		Sort sort = null;
		if (Util.blank.isNotBlank(fieldName) && Util.reflect.isExistField(clazz, fieldName))
		{
			sort = Sort.by(sortDirection, fieldName);
		}
		else if (Util.blank.isBlank(fieldName) && Util.reflect.isExistField(clazz, Constant.field.FIELD_SORTORDER))
		{
			sort = Sort.by(Direction.ASC, Constant.field.FIELD_SORTORDER);
		}
		else
		{
			sort = Sort.by(sortDirection, Constant.field.FIELD_CREATEDATE);
		}
		return PageRequest.of(gridPageInfo.getPageNum() - 1, gridPageInfo.getPageSize(), sort);
	}

	/**
	 * 原生SQL排序字段处理
	 * @author leiyunhong
	 * @date 2023-02-27 15:07:20
	 * @param gridPageInfo
	 */
	public Pageable buildNativePageRequest(GridPageInfo gridPageInfo)
	{
		// 排序的字段名称
		String fieldName = gridPageInfo.getSort();
		// 排序的方向
		String direction = gridPageInfo.getDirection();
		Direction sortDirection = Direction.DESC;
		if(Util.blank.isNotBlank(direction) && direction.toLowerCase().equals(Constant.sortDirection.ASC))
		{
			sortDirection = Direction.ASC;
		}
		Class<? super T> clazz = this.service.getClazz();

		Sort sort = null;
		if(Util.blank.isNotBlank(fieldName) && Util.reflect.isExistField(clazz, fieldName))
		{
			sort = Sort.by(sortDirection, StrUtil.toUnderlineCase(fieldName));
		}
		else if (Util.blank.isBlank(fieldName) && Util.reflect.isExistField(clazz, Constant.field.FIELD_SORTORDER))
		{
			sort = Sort.by(Direction.ASC, Constant.field.FIELD_SORTORDER);
		}
		else
		{
			sort = Sort.by(sortDirection, Constant.field.FIELD_CREATEDATE);
		}
		return PageRequest.of(gridPageInfo.getPageNum() - 1, gridPageInfo.getPageSize(), sort);
	}

	/**
	 * 拖拽树节点操作.
	 *
	 * @author liyuci
	 * @date 2018-05-04 15:57:09
	 * @param ztreeEntity
	 * @return
	 */
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public boolean dragDropTree(ZtreeEntity ztreeEntity)
	{
		boolean moveFlag = true;
		// 拖动的节点
		String sourceId = ztreeEntity.getSourceId();
		// 目标节点
		String targetId = ztreeEntity.getTargetId();
		// 拖动的类型
		String moveType = ztreeEntity.getMoveType();
		Class<? super T> clazz = this.service.getClazz();
		// 判断是否移动的模块是否是树节点
		if (Util.reflect.isExistField(clazz, Constant.field.FIELD_PARENTID))
		{
			BaseTreeEntity sourceTreeEntity = (BaseTreeEntity) this.service.getOne(sourceId);
			BaseTreeEntity targetTreeEntity = (BaseTreeEntity) this.service.getOne(targetId);
			boolean isSameParentFlag = false;
			// sourceTreeEntity和targetTreeEntity信息的父节点是否一致
			if (Util.blank.isNotBlank(sourceTreeEntity) && Util.blank.isNotBlank(targetTreeEntity)
					&& Util.blank.isNotBlank(sourceTreeEntity.getParentId())
					&& Util.blank.isNotBlank(targetTreeEntity.getParentId())
					&& sourceTreeEntity.getParentId().equals(targetTreeEntity.getParentId()))
			{
				isSameParentFlag = true;
			}

			// "inner"：成为子节点，排到阶段的最后一个位置
			if (Constant.operate.DRAGDROP_MOVETYPE_INNER.equals(moveType))
			{
				sourceTreeEntity.setParentId(targetId);
				sourceTreeEntity.setParentIds(Util.blank.isNotBlank(targetTreeEntity.getParentIds())
						? (targetTreeEntity.getParentIds() + "," + targetId)
						: targetId);
				sourceTreeEntity.setSortOrder(this.service.nextSortOrderByParentId(targetId));
				this.service.saveOrUpdate((T) sourceTreeEntity);
			}
			// "prev"：成为同级前一个节点；"next"：成为同级后一个节点.
			else if (Constant.operate.DRAGDROP_MOVETYPE_PREV.equals(moveType)
					|| Constant.operate.DRAGDROP_MOVETYPE_NEXT.equals(moveType))
			{
				// 原来的所属父节点下的所有子节点，现在需要新增一个未知位置的节点，所以需要对所有节点进行查新排序.
				List<String> listIds = this.service.getIdsByParentId(targetTreeEntity.getParentId());
				// 删除源id信息，避免重复排序.
				listIds = Util.collection.removeElement(listIds, sourceId);

				// 拖拽后的子节点顺序信息，加入源id信息.
				List<String> listMovedIds = new ArrayList<>();
				for (String id : listIds)
				{
					if (id.equals(targetId))
					{
						// "prev"：成为同级前一个节点.
						if (Constant.operate.DRAGDROP_MOVETYPE_PREV.equals(moveType))
						{
							listMovedIds.add(sourceId);
							listMovedIds.add(id);
						}
						// "next"：成为同级后一个节点.
						else
						{
							listMovedIds.add(id);
							listMovedIds.add(sourceId);
						}
					}
					else
					{
						listMovedIds.add(id);
					}
				}
				// 更新节点的排序信息
				this.service.reUpdateSortOrder(listMovedIds);

				// 如果sourceTreeEntity和targetTreeEntity信息的父节点不一致就需要设置为一致，如果原来就一致的就不需要进行更新设置.
				if (isSameParentFlag == false)
				{

					sourceTreeEntity.setParentId(targetTreeEntity.getParentId());
					sourceTreeEntity.setParentIds(targetTreeEntity.getParentIds());
					this.service.saveOrUpdate((T) sourceTreeEntity);
				}
			}

			// 如果sourceTreeEntity和targetTreeEntity信息的父节点不一致就需要更新源节点及其子节点的信息.
			if (isSameParentFlag == false)
			{
				// 更新源节点下的子节点的parentIds
				List<T> listSubEntity = this.service.listSub(sourceId);
				if (Util.blank.isNotBlank(listSubEntity))
				{
					List listSub = new ArrayList<>();
					for (T entity : listSubEntity)
					{
						BaseTreeEntity subEntity = (BaseTreeEntity) entity;
						subEntity.setParentIds(sourceTreeEntity.getParentIds() + ","
								+ subEntity.getParentIds().substring(subEntity.getParentIds().indexOf(sourceId)));
						listSub.add(subEntity);
					}
					this.service.batchUpdate(listSub);
				}
			}
		}
		// 不是树形结构的，判断是否有sortOrder字段信息
		else if (Util.reflect.isExistField(clazz, Constant.field.FIELD_SORTORDER))
		{
			// 如果目标节点是root，直接更新其sortOrder.
			if (targetId.equals(Constant.operate.ROOT))
			{
				BaseSortEntity sourceSortEntity = (BaseSortEntity) this.service.getOne(sourceId);
				sourceSortEntity.setSortOrder(this.service.nextSortOrderByParentId(targetId));
				this.service.saveOrUpdate((T) sourceSortEntity);
			}
			// 有就进行调换他们的sortOrder字段，没有就不做任何操作.
			else
			{
				BaseSortEntity sourceSortEntity = (BaseSortEntity) this.service.getOne(sourceId);
				BaseSortEntity targetSortEntity = (BaseSortEntity) this.service.getOne(targetId);
				Long targetSortOrder = targetSortEntity.getSortOrder();
				targetSortEntity.setSortOrder(sourceSortEntity.getSortOrder());
				sourceSortEntity.setSortOrder(targetSortOrder);
				this.service.saveOrUpdate((T) sourceSortEntity);
				this.service.saveOrUpdate((T) targetSortEntity);
			}
		}
		return moveFlag;
	}

	/**
	 * 拖拽树表格节点
	 * 
	 * @author chenguang
	 * @param sourceId 拖动的节点Id
	 * @param targetId 目标节点Id
	 * @param moveType 拖动类型
	 * @date 2021年7月20日上午10:01:05
	 * @return
	 */
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public boolean dragDropTreeTable(String sourceId, String targetId, String moveType)
	{
		boolean moveFlag = true;
		Class<? super T> clazz = this.service.getClazz();
		// 判断是否移动的模块是否是树节点
		if (Util.reflect.isExistField(clazz, Constant.field.FIELD_PARENTID))
		{
			BaseTreeEntity sourceTreeEntity = (BaseTreeEntity) this.service.getOne(sourceId);
			BaseTreeEntity targetTreeEntity = (BaseTreeEntity) this.service.getOne(targetId);
			boolean isSameParentFlag = false;
			// sourceTreeEntity和targetTreeEntity信息的父节点是否一致
			if (Util.blank.isNotBlank(sourceTreeEntity) && Util.blank.isNotBlank(targetTreeEntity)
					&& Util.blank.isNotBlank(sourceTreeEntity.getParentId())
					&& Util.blank.isNotBlank(targetTreeEntity.getParentId())
					&& sourceTreeEntity.getParentId().equals(targetTreeEntity.getParentId()))
			{
				isSameParentFlag = true;
			}

			// "inner"：成为子节点，排到阶段的第一个位置
			if (Constant.operate.DRAGDROP_MOVETYPE_INNER.equals(moveType)
					&& !sourceTreeEntity.getParentId().equals(targetTreeEntity.getId()))
			{
				sourceTreeEntity.setParentId(targetId);
				sourceTreeEntity.setParentIds(Util.blank.isNotBlank(targetTreeEntity.getParentIds())
						? (targetTreeEntity.getParentIds() + "," + targetId)
						: targetId);
				sourceTreeEntity.setSortOrder(this.service.nextSortOrderByParentId(targetId));
				this.service.saveOrUpdate((T) sourceTreeEntity);
				List<String> listIds = this.service.getIdsByParentId(targetTreeEntity.getParentId());
				List<String> listMovedIds = new ArrayList<String>();
				listMovedIds.add(sourceTreeEntity.getId());
				listMovedIds.addAll(listIds);
				this.service.reUpdateSortOrder(listMovedIds); // 更新节点的排序信息
			}
			// "prev"：成为同级前一个节点；"next"：成为同级后一个节点.
			else if (Constant.operate.DRAGDROP_MOVETYPE_PREV.equals(moveType)
					|| Constant.operate.DRAGDROP_MOVETYPE_NEXT.equals(moveType))
			{
				// 原来的所属父节点下的所有子节点，现在需要新增一个未知位置的节点，所以需要对所有节点进行查新排序.(源节点和目标节点的父id相同的情况下)
				List<String> listIds = this.service.getIdsByParentId(targetTreeEntity.getParentId());
				// 删除源id信息，避免重复排序.
				listIds = Util.collection.removeElement(listIds, sourceId);

				// 拖拽后的子节点顺序信息，加入源id信息.
				List<String> listMovedIds = new ArrayList<>();
				for (String id : listIds)
				{
					if (id.equals(targetId))
					{
						// "prev"：成为同级前一个节点.
						if (Constant.operate.DRAGDROP_MOVETYPE_PREV.equals(moveType))
						{
							listMovedIds.add(sourceId);
							listMovedIds.add(id);
						}
						// "next"：成为同级后一个节点.
						else
						{
							listMovedIds.add(id);
							listMovedIds.add(sourceId);
						}
					}
					else
					{
						listMovedIds.add(id);
					}
				}
				// 更新节点的排序信息
				this.service.reUpdateSortOrder(listMovedIds);

				// 如果sourceTreeEntity和targetTreeEntity信息的父节点不一致就需要设置为一致，如果原来就一致的就不需要进行更新设置.
				if (isSameParentFlag == false)
				{
					sourceTreeEntity.setParentId(targetTreeEntity.getParentId());
					sourceTreeEntity.setParentIds(targetTreeEntity.getParentIds());
					this.service.saveOrUpdate((T) sourceTreeEntity);
				}
			}
			// 如果sourceTreeEntity和targetTreeEntity信息的父节点不一致就需要更新源节点及其子节点的信息.
			if (isSameParentFlag == false)
			{
				// 更新源节点下的子节点的parentIds
				List<T> listSubEntity = this.service.listSub(sourceId);
				if (Util.blank.isNotBlank(listSubEntity))
				{
					List listSub = new ArrayList<>();
					for (T entity : listSubEntity)
					{
						BaseTreeEntity subEntity = (BaseTreeEntity) entity;
						subEntity.setParentIds(sourceTreeEntity.getParentIds() + ","
								+ subEntity.getParentIds().substring(subEntity.getParentIds().indexOf(sourceId)));
						listSub.add(subEntity);
					}
					this.service.batchUpdate(listSub);
				}
			}
		}
		else if (Util.reflect.isExistField(clazz, Constant.field.FIELD_SORTORDER))
		{// 不是树形结构的，判断是否有sortOrder字段信息
			// 如果目标节点是root，直接更新其sortOrder.
			if (targetId.equals(Constant.operate.ROOT))
			{
				BaseSortEntity sourceSortEntity = (BaseSortEntity) this.service.getOne(sourceId);
				sourceSortEntity.setSortOrder(this.service.nextSortOrderByParentId(targetId));
				this.service.saveOrUpdate((T) sourceSortEntity);
			}
			// 有就进行调换他们的sortOrder字段，没有就不做任何操作.
			else
			{
				BaseSortEntity sourceSortEntity = (BaseSortEntity) this.service.getOne(sourceId);
				BaseSortEntity targetSortEntity = (BaseSortEntity) this.service.getOne(targetId);
				Long targetSortOrder = targetSortEntity.getSortOrder();
				targetSortEntity.setSortOrder(sourceSortEntity.getSortOrder());
				sourceSortEntity.setSortOrder(targetSortOrder);
				this.service.saveOrUpdate((T) sourceSortEntity);
				this.service.saveOrUpdate((T) targetSortEntity);
			}
		}
		return moveFlag;
	}

	/**
	 * 获取请求对象.
	 *
	 * @author liyuci
	 * @date 2018-05-03 09:47:50
	 * @return </p>
	 */
	private HttpServletRequest getRequest()
	{
		return Util.request.getRequest();
	}

	/**
	 * 获取当前用户所拥有的角色
	 *
	 * @author chenguang
	 *         </p>
	 * @date 2018-08-12 16:07:14
	 *       </p>
	 * @return
	 *         </p>
	 */
	protected List<String> getUserRoles()
	{
		String userRoles = getRequest().getHeader("userRoles");
		return new Gson().fromJson(userRoles, List.class);
	}

}
