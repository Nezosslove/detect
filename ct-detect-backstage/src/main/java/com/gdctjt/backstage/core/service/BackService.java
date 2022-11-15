package com.gdctjt.backstage.core.service;

import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.service.BaseService;
import com.gdctjt.core.utils.Util;
import lombok.extern.slf4j.Slf4j;
import org.springframework.orm.jpa.EntityManagerFactoryUtils;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import javax.persistence.Query;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Transactional
public class BackService<T> extends BaseService<T> implements IBackService<T>
{
    /**
     * 获取数据的id信息集合（如果是树节点就包含子节点id信息）.
     *
     * @author qianxinghui
     * @date 2022-07-05 15:14:20
     * @param id </p>
     * @return </p>
     */
    @SuppressWarnings("unchecked")
    public List<Object> findByClassNameAndRecordReviewId(String className, String recordReviewId) {
        List<Object> objectList = new ArrayList<>();
        EntityManager em = null;
        try {
            em = getEntityManager();
            if (Util.blank.isNotBlank(recordReviewId)) {
                // 去空格
                recordReviewId = recordReviewId.trim();
                // 获取所有的id信息包括所有子节点的id信息
                Query query = em.createQuery("from " + className + " o where o.delFlag = :delFlag and o.recordReviewId = :recordReviewId");
                query.setParameter(Constant.field.FIELD_DELFLAG, Constant.operate.YES);
                query.setParameter("recordReviewId", recordReviewId );
                objectList = query.getResultList();
            }
        } catch (Exception e) {
            log.error(e.getMessage());
        } finally {
            EntityManagerFactoryUtils.closeEntityManager(em);
        }
        return objectList;
    }

    /**
     * 获取数据的id信息集合（如果是树节点就包含子节点id信息）.
     *
     * @author qianxinghui
     * @date 2022-07-05 15:14:20
     * @param id </p>
     * @return </p>
     */
    @SuppressWarnings("unchecked")
    public List<Object> findByClassNameAndRecordReviewIdIn(String className, List<String> recordReviewIdList) {
        List<Object> objectList = new ArrayList<>();
        EntityManager em = null;
        try {
            em = getEntityManager();
            if (Util.blank.isNotBlank(recordReviewIdList)) {
                // 去空格
                // 获取所有的id信息包括所有子节点的id信息
                Query query = em.createQuery("from " + className + " o where o.delFlag = :delFlag and o.recordReviewId in :recordReviewIdList");
                query.setParameter(Constant.field.FIELD_DELFLAG, Constant.operate.YES);
                query.setParameter("recordReviewIdList", recordReviewIdList );
                objectList = query.getResultList();
            }
        } catch (Exception e) {
            log.error(e.getMessage());
        } finally {
            EntityManagerFactoryUtils.closeEntityManager(em);
        }
        return objectList;
    }

    /**
     * 获取数据的id信息集合（如果是树节点就包含子节点id信息）.
     *
     * @author qianxinghui
     * @date 2022-07-05 15:14:20
     * @param id </p>
     * @return </p>
     */
    @SuppressWarnings("unchecked")
    public List<Object> updateByClassNameAndRecordReviewId(String className, List<String> recordReviewIdList, String totalPage) {
        List<Object> objectList = new ArrayList<>();
        EntityManager em = null;
        try {
            em = getEntityManager();
            if (Util.blank.isNotBlank(recordReviewIdList)) {
                // 去空格
                // 获取所有的id信息包括所有子节点的id信息
                Query query = em.createQuery("update " + className + " o set o.totalPage = :totalPage where o.recordReviewId in :recordReviewIdList");
                query.setParameter("totalPage", totalPage);
                query.setParameter("recordReviewIdList", recordReviewIdList);
                query.executeUpdate();
            }
        } catch (Exception e) {
            log.error(e.getMessage());
        } finally {
            EntityManagerFactoryUtils.closeEntityManager(em);
        }
        return objectList;
    }
}
