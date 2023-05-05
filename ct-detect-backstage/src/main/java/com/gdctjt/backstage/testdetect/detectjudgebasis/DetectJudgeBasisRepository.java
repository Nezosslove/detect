package com.gdctjt.backstage.testdetect.detectjudgebasis;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 检测与判断依据的管理与应用
 * @author liuxuxin
 * @date 2023-02-16 15:15:06
 */
@Repository
public interface DetectJudgeBasisRepository extends IBaseRepository<DetectJudgeBasis, String>
{
    /**
     * 是否存在相同的文号
     * @author liuxuxin
     * @date 2023-02-16 15:28:45
     * @param documentNo 文号
     */
    boolean existsByDocumentNo(String documentNo);

    boolean existsByDocumentNoAndIdNot(String documentNo, String id);

    @Query(value = "from DetectJudgeBasis where (name like concat('%',?1,'%') or documentNo like concat('%',?1,'%')) ")
    List<DetectJudgeBasis> findByNameLikeOrDocumentNoLike(String search);
}
