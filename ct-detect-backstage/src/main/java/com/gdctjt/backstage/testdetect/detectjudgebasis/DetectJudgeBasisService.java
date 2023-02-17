package com.gdctjt.backstage.testdetect.detectjudgebasis;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.core.util.BaseUtils;
import com.gdctjt.backstage.core.util.ExcelInUtils;
import com.gdctjt.backstage.core.util.ExcelUtils;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.utils.Util;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 检测与判断依据的管理与应用
 * @author liuxuxin
 * @date 2023-02-16 15:15:06
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class DetectJudgeBasisService extends BackService<DetectJudgeBasis> implements IDetectJudgeBasisService
{
    private final DetectJudgeBasisRepository detectJudgeBasisRepository;

    @Override
    public Page<DetectJudgeBasis> listJson(String search, String name, String documentNo, Pageable pageable)
    {
        //生成查询条件
        StringBuilder condition = new StringBuilder();
        //查询条件：工程名称
        if (Util.blank.isNotBlank(name))
        {
            condition.append("name like '%").append(name.trim()).append("%' and ");
        }
        //查询条件：任务名称
        if (Util.blank.isNotBlank(documentNo))
        {
            condition.append("documentNo like '%").append(documentNo.trim()).append("%' and ");
        }
        return fuzzySearch(search, pageable, condition.toString(), null, null);
    }

    @Override
    public DetectJudgeBasis findById(String id) {
        return this.detectJudgeBasisRepository.findById(id).orElse(null);
    }

    @Override
    public List<DetectJudgeBasis> findByNameLikeOrDocumentNoLike(String search) {
        return this.detectJudgeBasisRepository.findByNameLikeOrDocumentNoLike(search);
    }

    @Override
    public boolean validateDocumentNo(String documentNo, String id) {
        boolean flag;
        if (BaseUtils.blank.isNotBlank(id)) {
            flag = this.detectJudgeBasisRepository.existsByDocumentNoAndIdNot(documentNo, id);
        }
        else {
            flag = this.detectJudgeBasisRepository.existsByDocumentNo(documentNo);
        }
        return !flag;
    }

    @Override
    public ImportResultVo importFile(MultipartFile[] files)
    {
        //导入结果汇总
        ImportResultVo importResultVo = new ImportResultVo();
        //导入失败行号和原因列表
        List<ImportResult> errorList = new ArrayList<>();
        //待保存列表
        List<DetectJudgeBasis> resultList = new ArrayList<>();
        //获取全部数据
        List<DetectJudgeBasis> list = listByDelFlag(Constant.operate.YES);
        //编码和实体集合
        Map<String, DetectJudgeBasis> map = list.stream().collect(Collectors.toMap(DetectJudgeBasis::getDocumentNo, Function.identity()));

        //统计数据：成功数、失败数和总数
        int addNum = 0, failNum = 0, updateNum = 0, num = 1;
        for (MultipartFile multipartFile : files) {
            List<List<Object>> item = new ArrayList<>();
            try {
                item = ExcelUtils.readExcel(ExcelInUtils.getWorkbookFromExcel(multipartFile), 0);
            } catch (Exception e) {
                e.printStackTrace();
            }
            //获取表头
            List<Object> objects0 = item.get(0);
            //表头字段不为2,即返回模板错误
            if(objects0.size() != 2)
            {
                return null;
            }
            else
            {
                String name = String.valueOf(objects0.get(0)).trim();
                String documentNo = String.valueOf(objects0.get(1)).trim();
                //字段名称不为名称或文号,即返回模板错误
                if(!"名称".equals(name) || !"文号".equals(documentNo))
                    return null;
            }
            //导入文件中文号的数量
            List<String> documentNoList = new ArrayList<>();
            for (int i = 1; i < item.size(); i++) {
                List<Object> objects = item.get(i);
                if (ObjectUtil.isNotNull(objects) && objects.size() > 1 && Util.blank.isNotBlank(objects.get(1))) {
                    documentNoList.add(objects.get(1).toString().trim());
                }
            }
            Map<String, Long> documentNoNumMap = documentNoList.stream().collect(Collectors.groupingBy(o -> o, Collectors.counting()));
            //第0行为表头跳过,从第1行开始
            for (int i = 1; i < item.size(); ++i)
            {
                ++num;
                List<Object> objects = item.get(i);
                //跳过空行
                if (ObjectUtil.isNull(objects)) {
                    continue;
                }
                //防止访问越界
                int j = 0;
                if(j < objects.size() && Util.blank.isNotBlank(objects.get(j)))
                {
                    String name = String.valueOf(objects.get(j++)).trim();
                    //名称不为空
                    if(Util.blank.isNotBlank(name))
                    {
                        //文号不为空
                        if(j < objects.size() && Util.blank.isNotBlank(objects.get(j)))
                        {
                            String documentNo = String.valueOf(objects.get(j)).trim();
                            //文号在导入文件中重复：生成失败消息
                            if (documentNoNumMap.get(documentNo) > 1) {
                                ++failNum;
                                ImportResult importResult = new ImportResult();
                                //设置行号
                                importResult.setLineNo(num);
                                //设置失败原因：文号为空
                                importResult.setFailReason(ImportResult.FAIL_REASON_DOCUMENT_NO_REPEAT);
                                errorList.add(importResult);
                            }
                            //文号在导入文件中不重复
                            else {
                                //文号存在：更新仪器
                                if(Util.blank.isNotBlank(documentNo) && map.containsKey(documentNo))
                                {
                                    ++updateNum;
                                    DetectJudgeBasis detectJudgeBasis = map.get(documentNo);
                                    detectJudgeBasis.setName(name);
                                    resultList.add(detectJudgeBasis);
                                }
                                //文号不存在：插入新仪器
                                else
                                {
                                    ++addNum;
                                    DetectJudgeBasis detectJudgeBasis = new DetectJudgeBasis();
                                    detectJudgeBasis.setName(name);
                                    detectJudgeBasis.setDocumentNo(documentNo);
                                    resultList.add(detectJudgeBasis);
                                }
                            }
                        }
                        //文号为空：生成失败消息
                        else
                        {
                            ++failNum;
                            ImportResult importResult = new ImportResult();
                            //设置行号
                            importResult.setLineNo(num);
                            //设置失败原因：文号为空
                            importResult.setFailReason(ImportResult.FAIL_REASON_DOCUMENT_NO_EMPTY);
                            errorList.add(importResult);
                        }
                    }
                    //名称为空：生成失败消息
                    else
                    {
                        ++failNum;
                        ImportResult importResult = new ImportResult();
                        //设置行号
                        importResult.setLineNo(num);
                        //设置失败原因:名称为空
                        importResult.setFailReason(ImportResult.FAIL_REASON_NAME_EMPTY);
                        errorList.add(importResult);
                    }
                }
                else {
                    ++failNum;
                    ImportResult importResult = new ImportResult();
                    //设置行号
                    importResult.setLineNo(num);
                    //设置失败原因:名称为空
                    importResult.setFailReason(ImportResult.FAIL_REASON_NAME_EMPTY);
                    errorList.add(importResult);
                }
            }
        }
        //非空保存数据
        if(CollectionUtil.isNotEmpty(resultList))
        {
            detectJudgeBasisRepository.saveAll(resultList);
        }
        //设置导入结果
        importResultVo.setAddNum(addNum);
        importResultVo.setUpdateNum(updateNum);
        importResultVo.setFailNum(failNum);
        //导入失败行号和原因
        importResultVo.setImportResultList(errorList);
        return importResultVo;
    }

    @Override
    public List<DetectJudgeBasisExcelForm> getExcelForm(String search, String name, String documentNo, String sort, String direction) {
        List<DetectJudgeBasisExcelForm> excelFormList = new ArrayList<>();
        // 数据
        String sql = this.generateSQL(search, name, documentNo, sort, direction);
        List<Object[]> list = (List<Object[]>) executeSqlForList(sql);
        for (Object[] o : list) {
            DetectJudgeBasisExcelForm excelForm = new DetectJudgeBasisExcelForm();
            if (ObjectUtil.isNotNull(o[0])) {
                excelForm.setCode(o[0].toString());
            }
            if (ObjectUtil.isNotNull(o[1])) {
                excelForm.setDocumentNo(o[1].toString());
            }
            excelFormList.add(excelForm);
        }
        return excelFormList;
    }

    //生成SQL
    private String generateSQL(String search, String name, String documentNo, String sort, String direction)
    {
        //生成SQL过程：SELECT+ 字段 + FROM 表名 + 模糊搜索条件 + 高级搜索条件 + 排序条件
        StringBuilder condition = new StringBuilder("SELECT name,document_no FROM bs_detect_judge_basis WHERE 1=1");
        //模糊搜索条件
        if (Util.blank.isNotBlank(search))
        {
            condition.append(" AND (");
            for (String str : search.split(" "))
            {
                //名称、文号
                condition.append("name LIKE '%").append(str).append("%' OR document_no LIKE '%").append(str).append("%' OR ");
            }
            //非空去除末尾的 OR
            condition.delete(condition.length()-3, condition.length());
            condition.append(")");
        }
        condition.append(" AND ");
        //高级搜索条件
        //名称
        if (Util.blank.isNotBlank(name))
        {
            condition.append("name LIKE '%").append(name.trim()).append("%' AND ");
        }
        //编码
        if (Util.blank.isNotBlank(documentNo))
        {
            condition.append("document_no LIKE '%").append(documentNo.trim()).append("%' AND ");
        }
        condition.append(" del_flag = '1' ");
        //结果查询sql
        return condition.append("ORDER BY ").append(sort).append(direction).toString();
    }
}
