package com.gdctjt.backstage.testdetect.detectjudgebasis;

import com.gdctjt.backstage.core.service.IBackService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * 检测与判断依据的管理与应用
 * @author liuxuxin
 * @date 2023-02-16 15:15:06
 */
public interface IDetectJudgeBasisService extends IBackService<DetectJudgeBasis>
{
    /**
     * 列表
     * @author liuxuxin
     * @date 2023-02-15 11:08:19
     */
    Page<DetectJudgeBasis> listJson(String search, String name, String documentNo, Pageable pageable);

    DetectJudgeBasis findById(String id);

    /**
     * 根据名称或文号模糊搜索
     * @author liuxuxin
     * @date 2023-02-16 15:34:22
     */
    List<DetectJudgeBasis> findByNameLikeOrDocumentNoLike(String search);

    /**
     * 验证文号的唯一性
     * @author liuxuxin
     * @date 2023-02-16 16:54:30
     * @param documentNo 文号
     * @param id id
     */
    boolean validateDocumentNo(String documentNo, String id);

    /**
     * 导入
     * @author liuxuxin
     * @date 2023-02-16 17:12:06
     * @return
     */
    ImportResultVo importFile(MultipartFile[] files);

    /**
     * 获取导出实体
     * @author liuxuxin
     * @date 2023-02-15 16:08:09
     */
    List<DetectJudgeBasisExcelForm> getExcelForm(String search, String name, String documentNo, String sort, String direction);
}
