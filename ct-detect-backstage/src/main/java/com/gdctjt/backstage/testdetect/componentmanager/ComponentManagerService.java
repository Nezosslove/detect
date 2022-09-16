package com.gdctjt.backstage.testdetect.componentmanager;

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
 * 构件管理Service
 * @author leiyunhong
 * @date 2022-09-07 09:18:37
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class ComponentManagerService extends BackService<ComponentManager> implements IComponentManagerService
{
    private final ComponentManagerRepository componentManagerRepository;

    @Override
    public List getTree(String checkId)
    {
        List<ZtreeEntity> ztreeList = new ArrayList<>();
        ZtreeEntity root = ZtreeEntity.getRoot("构件管理");
        root.setParentIds("root");
        root.setNocheck(true);
        ztreeList.add(root);
        List<ComponentManager> componentManagerList = componentManagerRepository.findByDelFlagOrderBySortOrderAsc(Constant.operate.YES);
        for (ComponentManager componentManager : componentManagerList)
        {
            ZtreeEntity ztree = componentManager.toZtree();
            if (StrUtil.isNotBlank(checkId) && checkId.equals(componentManager.getId()))
            {
                ztree.setChecked(true);
            }
            ztreeList.add(ztree);
        }
        return TreeUtil.toTree(ztreeList);
    }

    @Override
    public ImportResultVo importFile(MultipartFile file)
    {
        //导入结果汇总
        ImportResultVo importResultVo = new ImportResultVo();
        //导入失败行列号、数据值和原因列表
        List<ImportResult> importResultList = new ArrayList<>();
        //待保存构件管理
        List<ComponentManager> componentManagerList = new ArrayList<>();
        //统计数据：成功数、失败数和总数
        int successNum = 0, failNum = 0;
        //当前开始排序序号
        Long maxSortOrder = this.nextSortOrder();
        //获取全部数据
        List<ComponentManager> componentAllManagerList = listByDelFlag(Constant.operate.YES);
        Map<String, ComponentManager> componentManagerMap = componentAllManagerList.stream().collect(Collectors.toMap(ComponentManager::getId, Function.identity()));
        Map<String, String> idNameMap = componentAllManagerList.stream().collect(Collectors.toMap(ComponentManager::getId, ComponentManager::getName));
        //统计已存在树节点的全名称集合
        Map<String, String> fullNameIdMap = new HashMap<>();
        Set<String> existFullNameSet = new HashSet<>();
        for (ComponentManager componentManager : componentAllManagerList)
        {
            StringBuilder fullName = new StringBuilder();
            List<String> ParentIds = StrUtil.split(componentManager.getParentIds(), StrUtil.COMMA);
            for (String parentId : ParentIds)
            {
                if (!Constant.operate.ROOT.equals(parentId))
                {
                    fullName.append(idNameMap.get(parentId)).append("|");
                }
            }
            fullName.append(componentManager.getName());
            existFullNameSet.add(fullName.toString());
            fullNameIdMap.put(fullName.toString(), componentManager.getId());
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
                    ComponentManager componentManager = new ComponentManager();
                    componentManager.setId(IdUtil.fastSimpleUUID());
                    componentManager.setName(name);
                    componentManager.setSortOrder(maxSortOrder++);
                    // 为一级分类
                    if (j == 0)
                    {
                        componentManager.setParentId(Constant.operate.ROOT);
                        componentManager.setParentIds(Constant.operate.ROOT);
                    }
                    else
                    {
                        String parentFullName = StrUtil.subBefore(preName.toString(), "|", true);
                        String parentId = fullNameIdMap.get(parentFullName);
                        componentManager.setParentId(parentId);
                        ComponentManager parentComponentManager = componentManagerMap.get(parentId);
                        componentManager.setParentIds(parentComponentManager.getParentIds() + StrUtil.COMMA + parentId);
                    }
                    successNum++;
                    componentManagerList.add(componentManager);
                    componentManagerMap.put(componentManager.getId(), componentManager);
                    idNameMap.put(componentManager.getId(), componentManager.getName());
                    fullNameIdMap.put(preName.toString(), componentManager.getId());
                    existFullNameSet.add(preName.toString());
                    // 合并单元格记录(当前新增不报重复)
                    if (isMergedRegion)
                    {
                        mergedRegionSet.add(preName.toString());
                    }
                }
                // 非合并单元格重复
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
                    importResult.setFailReason(ImportResult.FAIL_REASON_NAME_REPEAT);
                    importResultList.add(importResult);
                    // 合并单元格第一次报重复
                    mergedRegionSet.add(preName.toString());
                }
            }
        }
        if (BaseUtils.blank.isNotBlank(componentManagerList))
        {
            this.componentManagerRepository.saveAll(componentManagerList);
        }
        importResultVo.setFailNum(failNum);
        importResultVo.setSuccessNum(successNum);
        importResultList = importResultList.stream().sorted(Comparator.comparingInt(ImportResult::getLineNo))
                .sorted(Comparator.comparingInt(ImportResult::getColNo)).collect(Collectors.toList());
        importResultVo.setImportResultList(importResultList);
        return importResultVo;
    }
}
