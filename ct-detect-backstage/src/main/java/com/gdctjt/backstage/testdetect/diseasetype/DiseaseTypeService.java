package com.gdctjt.backstage.testdetect.diseasetype;

import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.core.util.BaseUtils;
import com.gdctjt.backstage.core.util.ExcelInUtils;
import com.gdctjt.backstage.core.util.ExcelUtils;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.ZtreeEntity;
import com.gdctjt.core.utils.TreeUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 病害类型Service
 * @author yeguanhong
 * @date 2022-09-09 15:15:17
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class DiseaseTypeService extends BackService<DiseaseType> implements IDiseaseTypeService
{
    private final DiseaseTypeRepository diseaseTypeRepository;

    @Override
    public List getTree(String checkId)
    {
        List<ZtreeEntity> ztreeList = new ArrayList<>();
        ZtreeEntity root = ZtreeEntity.getRoot("病害类型");
        root.setParentIds("root");
        root.setNocheck(true);
        ztreeList.add(root);
        List<DiseaseType> diseaseTypeList = diseaseTypeRepository.findByDelFlagOrderBySortOrderAsc(Constant.operate.YES);
        for (DiseaseType diseaseType : diseaseTypeList)
        {
            ZtreeEntity ztree = diseaseType.toZtree();
            if (StrUtil.isNotBlank(checkId) && checkId.equals(diseaseType.getId()))
            {
                ztree.setChecked(true);
            }
            ztreeList.add(ztree);
        }
        return TreeUtil.toTree(ztreeList);
    }

    @Override
    public ImportResultVO importFile(MultipartFile file)
    {
        //导入结果汇总
        ImportResultVO importResultVo = new ImportResultVO();
        //导入失败行列号、数据值和原因列表
        List<ImportResult> importResultList = new ArrayList<>();
        //待保存构件管理
        List<DiseaseType> diseaseTypeList = new ArrayList<>();
        //统计数据：成功数、失败数和总数
        int successNum = 0, failNum = 0;
        //当前开始排序序号
        Long maxSortOrder = this.nextSortOrder();
        //获取全部数据
        List<DiseaseType> allDiseaseTypeList = listByDelFlag(Constant.operate.YES);
        Map<String, DiseaseType> diseaseTypeMap = allDiseaseTypeList.stream().collect(Collectors.toMap(DiseaseType::getId, Function.identity()));
        Map<String, String> idNameMap = allDiseaseTypeList.stream().collect(Collectors.toMap(DiseaseType::getId, DiseaseType::getName));
        //统计已存在树节点的全名称集合
        Map<String, String> fullNameIdMap = new HashMap<>();
        Set<String> existFullNameSet = new HashSet<>();
        for (DiseaseType diseaseType : allDiseaseTypeList)
        {
            StringBuilder fullName = new StringBuilder();
            List<String> ParentIds = StrUtil.split(diseaseType.getParentIds(), StrUtil.COMMA);
            for (String parentId : ParentIds)
            {
                if (!Constant.operate.ROOT.equals(parentId))
                {
                    fullName.append(idNameMap.get(parentId)).append("|");
                }
            }
            fullName.append(diseaseType.getName());
            existFullNameSet.add(fullName.toString());
            fullNameIdMap.put(fullName.toString(), diseaseType.getId());
        }
        List<List<Object>> item = new ArrayList<>();
        try
        {
            item = ExcelUtils.readCombineExcel(ExcelInUtils.getWorkbookFromExcel(file), 0);
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
        //获取表头
        List<Object> objects0 = item.get(0);
        //表头字段不是从一级开始,即返回模板错误
        String oneTabName = String.valueOf(objects0.get(0)).trim();
        if (!"一级".equals(oneTabName))
            return null;
        Set<String> mergedRegionSet = new HashSet<>();
        //第0行为标题跳过,从第1行开始
        for (int i = 1; i < item.size(); ++i)
        {
            List<Object> objects = item.get(i);
            //父级类型名称前缀
            StringBuilder preName = new StringBuilder();
            //前面父节点是否存在空
            boolean preBlank = false;
            //处理列数据
            for (int j = 0; j < objects.size(); j++)
            {
                String name = Convert.toStr(objects.get(j), "").trim();
                //是否为合并单元格重复内容
                boolean isMergedRegion = false;
                if (StrUtil.endWith(name, "[合并单元格]"))
                {
                    isMergedRegion = true;
                    name = StrUtil.removeSuffix(name, "[合并单元格]");
                }
                if (StrUtil.isBlank(name))
                {
                    // 数据为空跳过
                    preBlank = true;
                    continue;
                }
                else if (preBlank)
                {
                    // 前面有父节点为空
                    failNum++;
                    ImportResult importResult = new ImportResult();
                    importResult.setColNo(j + 1);
                    importResult.setLineNo(i + 1);
                    importResult.setData(name);
                    importResult.setFailReason(ImportResult.FAIL_REASON_NAME_PREBLANK);
                    importResultList.add(importResult);
                    continue;
                }

                if (StrUtil.isBlank(preName))
                {
                    preName.append(name);
                }
                else
                {
                    preName.append("|").append(name);
                }
                if (!existFullNameSet.contains(preName.toString()))
                {
                    //不包含当前分类
                    DiseaseType diseaseType = new DiseaseType();
                    diseaseType.setId(IdUtil.fastSimpleUUID());
                    diseaseType.setName(name);
                    diseaseType.setSortOrder(maxSortOrder++);
                    // 为一级分类
                    if (j == 0)
                    {
                        diseaseType.setParentId(Constant.operate.ROOT);
                        diseaseType.setParentIds(Constant.operate.ROOT);
                    }
                    else
                    {
                        String parentFullName = StrUtil.subBefore(preName.toString(), "|", true);
                        String parentId = fullNameIdMap.get(parentFullName);
                        diseaseType.setParentId(parentId);
                        DiseaseType parentDiseaseType = diseaseTypeMap.get(parentId);
                        diseaseType.setParentIds(parentDiseaseType.getParentIds() + StrUtil.COMMA + parentId);
                    }
                    successNum++;
                    diseaseTypeList.add(diseaseType);
                    diseaseTypeMap.put(diseaseType.getId(), diseaseType);
                    idNameMap.put(diseaseType.getId(), diseaseType.getName());
                    fullNameIdMap.put(preName.toString(), diseaseType.getId());
                    existFullNameSet.add(preName.toString());
                    // 合并单元格记录(当前新增不报重复)
                    if (isMergedRegion)
                    {
                        mergedRegionSet.add(preName.toString());
                    }
                }
                else if (!isMergedRegion)
                {
                    // 数据已存在
                    failNum++;
                    ImportResult importResult = new ImportResult();
                    importResult.setColNo(j + 1);
                    importResult.setLineNo(i + 1);
                    importResult.setData(name);
                    importResult.setFailReason(ImportResult.FAIL_REASON_NAME_REPEAT);
                    importResultList.add(importResult);
                }
                // 合并单元格重复
                else if (!mergedRegionSet.contains(preName.toString()))
                {
                    // 数据已存在
                    failNum++;
                    ImportResult importResult = new ImportResult();
                    importResult.setColNo(j + 1);
                    importResult.setLineNo(i + 1);
                    importResult.setData(name);
                    importResult.setFailReason(com.gdctjt.backstage.testdetect.componentmanager.ImportResult.FAIL_REASON_NAME_REPEAT);
                    importResultList.add(importResult);
                    // 合并单元格第一次报重复
                    mergedRegionSet.add(preName.toString());
                }
            }
        }
        if (BaseUtils.blank.isNotBlank(diseaseTypeList))
        {
            this.diseaseTypeRepository.saveAll(diseaseTypeList);
        }
        importResultVo.setFailNum(failNum);
        importResultVo.setSuccessNum(successNum);
        importResultList = importResultList.stream().sorted(Comparator.comparingInt(ImportResult::getLineNo))
                .sorted(Comparator.comparingInt(ImportResult::getColNo)).collect(Collectors.toList());
        importResultVo.setImportResultList(importResultList);
        return importResultVo;
    }
}
