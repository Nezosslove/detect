package com.gdctjt.backstage.testdetect.instrument;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.gdctjt.backstage.core.util.ExcelInUtils;
import com.gdctjt.backstage.core.util.ExcelUtils;
import com.gdctjt.backstage.sys.bs.dept.Dept;
import com.gdctjt.backstage.sys.bs.dept.IDeptService;
import com.gdctjt.backstage.sys.bs.deptauthority.IDeptAuthorityService;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.DictionaryData;
import com.gdctjt.core.service.BaseService;
import com.gdctjt.core.utils.Util;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * @author houxiaohui
 * @date 2022/6/28 16:02
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class InstrumentService extends BaseService<Instrument> implements IInstrumentService
{
    private final InstrumentRepository instrumentRepository;
    private final IDeptService deptService;
    private final IDeptAuthorityService deptAuthorityService;

    @Override
    public Boolean validateCode(String id, String code)
    {
        return this.validateUnique(id, "code", code);
    }

    @Override
    public List<Instrument> findByDeptld(String deptId)
    {
        List<Instrument> instrumentList = instrumentRepository.findByDeptIdAndDelFlagOrderByCodeAsc(deptId,Constant.operate.YES);
        return instrumentList;
    }

    @Override
    public Map<String, Object> importFile(MultipartFile[] files, List<String> deptIds)
    {
        Map<String, Object> resultMap = new HashMap<>();
        int resultCode = 200;
        String resultMsg = "";
        //导入结果汇总
        ImportResultVo importResultVo = new ImportResultVo();
        //导入失败行号和原因列表
        List<ImportResult> errorList = new ArrayList<>();
        //待保存仪器列表
        List<Instrument> instrumentList = new ArrayList<>();
        //获取全部数据
        List<Instrument> list = listByDelFlag(Constant.operate.YES);
        //全部编码集合
        Set<String> codeSet = list.stream().map(Instrument::getCode).collect(Collectors.toSet());
        //编码和实体集合
        Map<String, Instrument> map = list.stream().collect(Collectors.toMap(Instrument::getCode, Function.identity()));
        //部门名称，部门id
        Map<String, String> deptNameAndDeptIdMap = this.deptService.getNameAndDeptIdMap(null);
        //获取用户可以查看的（下属）机构Id
        List<String> rangDeptIdOriginList = deptAuthorityService.findByParentDeptIdIn(deptIds);
        Map<String, String> rangDeptIdOriginMap = rangDeptIdOriginList.stream().collect(Collectors.toMap(Function.identity(), Function.identity()));
        //统计数据：成功数、失败数和总数
        int addNum = 0, updateNum = 0, failNum = 0, num = 1;
        for (MultipartFile multipartFile : files)
        {
            List<List<Object>> item = new ArrayList<>();
            try
            {
                item = ExcelUtils.readExcel(ExcelInUtils.getWorkbookFromExcel(multipartFile), 0);
            }
            catch (Exception e)
            {
                e.printStackTrace();
            }
            //获取表头
            List<Object> objects0 = item.get(0);
            //表头字段不为6,即返回模板错误
            if(objects0.size() != 6)
            {
                resultCode = 400;
                resultMsg = "导入格式有误，请按【导出】的表格格式进行导入。";
                break;
            }
            else
            {
                String name = String.valueOf(objects0.get(0)).trim();
                String code = String.valueOf(objects0.get(1)).trim();
                String deptName = String.valueOf(objects0.get(2)).trim();
                String brandModel = String.valueOf(objects0.get(3)).trim();
                String purchasingDate = String.valueOf(objects0.get(4)).trim();
                String testType = String.valueOf(objects0.get(5)).trim();
                //字段名称不为仪器名称或仪器编号,即返回模板错误
                if(!"仪器设备名称(必填)".equals(name) || !"仪器设备编号(必填)".equals(code) || !"所属机构(必填)".equals(deptName)
                        || !"品牌型号".equals(brandModel) || !"购买日期".equals(purchasingDate) || !"试验类型".equals(testType))
                {
                    resultCode = 400;
                    resultMsg = "导入格式有误，请按【导出】的表格格式进行导入。";
                    break;
                }
            }
            //编号是否重复
            List<String> codeList = new ArrayList<>();
            for (int i = 1; i < item.size(); i++)
            {
                List<Object> objects = item.get(i);
                if (ObjectUtil.isNotNull(objects) && objects.size() > 2 && Util.blank.isNotBlank(objects.get(1)) && Util.blank.isNotBlank(objects.get(1).toString()))
                {
                    codeList.add(objects.get(1).toString().trim());
                }
            }
            Set<String> set = new HashSet<>(codeList);
            if (set.size() < codeList.size())
            {
                resultCode = 400;
                resultMsg = "在导入文件中有重复的设备编号";
                break;
            }
            //第0行为标题跳过,从第1行开始
            for (int i = 1; i < item.size(); i++)
            {
                num++;
                List<Object> objects = item.get(i);
                if (Util.blank.isBlank(objects) || (Util.blank.isNotBlank(objects.get(0)) && Util.blank.isBlank(objects.get(0).toString())
                                && Util.blank.isNotBlank(objects.get(1)) && Util.blank.isBlank(objects.get(1).toString())
                                && Util.blank.isNotBlank(objects.get(2)) && Util.blank.isBlank(objects.get(2).toString())
                                && Util.blank.isNotBlank(objects.get(3)) && Util.blank.isBlank(objects.get(1).toString())
                                && Util.blank.isNotBlank(objects.get(4)) && Util.blank.isBlank(objects.get(2).toString())
                                && Util.blank.isNotBlank(objects.get(5)) && Util.blank.isBlank(objects.get(1).toString())))
                {
                    //跳过空行
                    continue;
                }
                //存在未填字段
                boolean existEmpty = false;
                if ((Util.blank.isBlank(objects.get(0)) || (Util.blank.isNotBlank(objects.get(0)) && Util.blank.isBlank(objects.get(0).toString())))
                        || (Util.blank.isBlank(objects.get(1)) || (Util.blank.isNotBlank(objects.get(1)) && Util.blank.isBlank(objects.get(1).toString())))
                        || (Util.blank.isBlank(objects.get(2)) || (Util.blank.isNotBlank(objects.get(2)) && Util.blank.isBlank(objects.get(2).toString()))))
                {
                    existEmpty = true;
                }
                if (existEmpty)
                {
                    failNum++;
                    ImportResult importResult = new ImportResult();
                    //设置行号
                    importResult.setLineNo(num);
                    //设置失败原因：必填项为空
                    importResult.setFailReason(ImportResult.FAIL_REASON_EMPTY);
                    errorList.add(importResult);
                    //跳过
                    continue;
                }
                String name = String.valueOf(objects.get(0)).trim();
                String code = String.valueOf(objects.get(1)).trim();
                String deptName = String.valueOf(objects.get(2)).trim();
                String brandModel = String.valueOf(objects.get(3)).trim();
                String purchasingDate = Util.blank.isNotBlank(objects.get(4)) ? String.valueOf(objects.get(4)).trim() : null;
                String testType = String.valueOf(objects.get(5)).trim();
                //长度校验
                boolean lengthErrorFlag = false;
                String lengthErrorMsg = null;
                if(name.length() > 50)
                {
                    lengthErrorFlag = true;
                    lengthErrorMsg = ImportResult.FAIL_REASON_NAME_LENGTH;
                }
                else if (code.length() > 50)
                {
                    lengthErrorFlag = true;
                    lengthErrorMsg = ImportResult.FAIL_REASON_CODE_LENGTH;
                }
                else if (brandModel.length() > 50)
                {
                    lengthErrorFlag = true;
                    lengthErrorMsg = ImportResult.FAIL_REASON_BRAND_MODEL_LENGTH;
                }
                else if (testType.length() > 20)
                {
                    lengthErrorFlag = true;
                    lengthErrorMsg = ImportResult.FAIL_REASON_TEST_TYPE_LENGTH;
                }
                if (lengthErrorFlag)
                {
                    failNum++;
                    ImportResult importResult = new ImportResult();
                    //设置行号
                    importResult.setLineNo(num);
                    //设置失败原因：必填项长度限50字内
                    importResult.setFailReason(lengthErrorMsg);
                    errorList.add(importResult);
                    //跳过
                    continue;
                }
                //所属机构不存在
                if (!deptNameAndDeptIdMap.containsKey(deptName))
                {
                    failNum++;
                    ImportResult importResult = new ImportResult();
                    //设置行号
                    importResult.setLineNo(num);
                    //设置失败原因：部门不存在
                    importResult.setFailReason(ImportResult.FAIL_REASON_DEPT_NOT_EXIST);
                    errorList.add(importResult);
                    //跳过
                    continue;
                }
                //所属机构存在但当前用户没有权限
                else if (!rangDeptIdOriginMap.containsKey(deptNameAndDeptIdMap.get(deptName)))
                {
                    failNum++;
                    ImportResult importResult = new ImportResult();
                    //设置行号
                    importResult.setLineNo(num);
                    //设置失败原因：无权限新增
                    importResult.setFailReason("当前用户无权限新增属于“"+deptName+"”的仪器设备");
                    errorList.add(importResult);
                    //跳过
                    continue;
                }
                //校验日期格式
                if (Util.blank.isNotBlank(purchasingDate) && !validDate(purchasingDate, DatePattern.NORM_DATE_PATTERN))
                {
                    failNum++;
                    ImportResult importResult = new ImportResult();
                    //设置行号
                    importResult.setLineNo(num);
                    //设置失败原因：日期格式必须为yyyy-MM-dd
                    importResult.setFailReason(ImportResult.FAIL_REASON_DATE_FORMAT);
                    errorList.add(importResult);
                    //跳过
                    continue;
                }
                //编码存在：更新仪器
                Instrument instrument;
                if(codeSet.contains(code))
                {
                    updateNum++;
                    instrument = map.get(code);
                }
                //编码不存在：插入新仪器
                else
                {
                    addNum++;
                    instrument = new Instrument();
                }
                instrument.setName(name);
                instrument.setCode(code);
                instrument.setDeptId(deptNameAndDeptIdMap.get(deptName));
                instrument.setBrandModel(brandModel);
                instrument.setPurchasingDate(Util.blank.isNotBlank(purchasingDate) ? DateUtil.parseDate(purchasingDate) : null);
                instrument.setTestType(testType);
                instrumentList.add(instrument);
            }
        }
        //非空保存数据
        if(CollectionUtil.isNotEmpty(instrumentList))
        {
            instrumentRepository.saveAll(instrumentList);
        }
        //设置导入结果
        importResultVo.setAddNum(addNum);
        importResultVo.setUpdateNum(updateNum);
        importResultVo.setFailNum(failNum);
        //导入失败行号和原因
        importResultVo.setImportResultList(errorList);
        resultMap.put("code", resultCode);
        resultMap.put("msg", resultMsg);
        resultMap.put("data", importResultVo);
        return resultMap;
    }

    /**
     * 判断时间格式 格式必须为“YYYY-MM-dd”
     * 2004-2-30 是无效的
     * 2003-2-29 是无效的
     */
    private static boolean validDate(String dateStr, String pattern) {
        int legalLen = 10;
        if ((dateStr == null) || (dateStr.length() != legalLen)) {
            return false;
        }

        DateFormat formatter = new SimpleDateFormat(pattern);
        try {
            Date date = formatter.parse(dateStr);
            return dateStr.equals(formatter.format(date));
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public Page<Instrument> listJson(List<String> deptIds, String name, String code, String brandModel, String deptName, String sort, String direction, Pageable pageable)
    {
        //生成sql
        List<String> sqlList = generateSQL(deptIds, name, code, brandModel, deptName, sort, direction);
        //获取结果
        Page<Object[]> objects = executeSqlForPage(sqlList.get(0), sqlList.get(1), pageable);
        //转换
        List<Instrument> resultList = convertToInstrument(objects.getContent());
        return new PageImpl<>(resultList, pageable, objects.getTotalElements());
    }

    //生成SQL
    private List<String> generateSQL(List<String> deptIds, String name, String code, String brandModel, String deptName, String sort, String direction)
    {
        //生成SQL过程：SELECT/SELECT COUNT(*) + FROM表名 + 搜索条件 + 排序条件
        StringBuilder condition = new StringBuilder(" FROM td_instrument WHERE ");
        //名称
        if (Util.blank.isNotBlank(name))
        {
            condition.append("`name` LIKE '%").append(name.trim()).append("%' AND ");
        }
        //编码
        if (Util.blank.isNotBlank(code))
        {
            condition.append("`code` LIKE '%").append(code.trim()).append("%' AND ");
        }
        // 品牌型号
        if (Util.blank.isNotBlank(brandModel))
        {
            condition.append("brand_model LIKE '%").append(brandModel.trim()).append("%' AND ");
        }
        //管理部门
        if (Util.blank.isNotBlank(deptName))
        {
            List<String> deptIdList = deptService.findIdListByNameLike(deptName);
            String deptIdStr = "";
            if (Util.blank.isNotBlank(deptIdList)) {
                deptIdStr = StrUtil.join("','", deptIdList);
            }
            condition.append("dept_id in ('").append(deptIdStr).append("') AND ");
        }
        //用户有权限的部门
        String deptIdStr = "";
        if (Util.blank.isNotBlank(deptIds)) {
            //获取用户可以查看的（下属）机构Id
            List<String> rangDeptIdOriginList = deptAuthorityService.findByParentDeptIdIn(deptIds);
            deptIdStr = StrUtil.join("','", rangDeptIdOriginList);
        }
        condition.append("dept_id in ('").append(deptIdStr).append("') AND ");
        //有效数据
        condition.append(" del_flag = '1' ");
        //排序条件
        String sortCondition;
        if (Util.blank.isNotBlank(sort) && Util.blank.isNotBlank(direction)) {
            sortCondition = "ORDER BY " + Util.str.toUnderlineCase(sort)+ " " + direction;
        }
        else {
            sortCondition = "ORDER BY create_date DESC";
        }

        //结果查询sql
        String querySql = "SELECT id,create_date,del_flag,update_date,create_by,update_by,code,name,dept_id,brand_model,purchasing_date,test_type" + condition.toString() + sortCondition;
        //总数查询sql
        String countSql = "SELECT COUNT(*) " + condition.toString();
        List<String> result = new ArrayList<>();
        result.add(querySql);
        result.add(countSql);
        return result;
    }

    //转为实体
    List<Instrument> convertToInstrument(List<Object[]> list)
    {
        //部门名称
        List<String> deptIds = new ArrayList<>();
        for (Object[] objects : list) {
            if(Util.blank.isNotBlank(objects[8]))
            {
                deptIds.add(objects[8].toString());
            }
        }
        Map<String, String> deptIdAndNameMap = this.deptService.getDeptIdAndNameMap(deptIds);
        //封装
        List<Instrument> resultList = new ArrayList<>();
        for(Object[] objects : list)
        {
            Instrument instrument = new Instrument();
            //Id
            instrument.setId(objects[0].toString());
            //创建时间
            instrument.setCreateDate(DateTime.of(objects[1].toString(), DatePattern.NORM_DATETIME_PATTERN));
            //删除标识
            instrument.setDelFlag(objects[2].toString());
            //更新时间
            instrument.setUpdateDate(DateTime.of(objects[3].toString(), DatePattern.NORM_DATETIME_PATTERN));
            //创建人
            if(Util.blank.isNotBlank(objects[4]))
            {
                instrument.setCreateBy(objects[4].toString());
            }
            //更新人
            if(Util.blank.isNotBlank(objects[5]))
            {
                instrument.setUpdateBy(objects[5].toString());
            }
            //编码
            if(Util.blank.isNotBlank(objects[6]))
            {
                instrument.setCode(objects[6].toString());
            }
            //名称
            if(Util.blank.isNotBlank(objects[7]))
            {
                instrument.setName(objects[7].toString());
            }
            //部门
            if(Util.blank.isNotBlank(objects[8]))
            {
                instrument.setDeptId(objects[8].toString());
                instrument.setDeptName(deptIdAndNameMap.get(objects[8].toString()));
            }
            //品牌型号
            if(Util.blank.isNotBlank(objects[9]))
            {
                instrument.setBrandModel(objects[9].toString());
            }
            //购买日期
            if(Util.blank.isNotBlank(objects[10]))
            {
                instrument.setPurchasingDate((Date)objects[10]);
            }
            //试验类型
            if(Util.blank.isNotBlank(objects[11]))
            {
                instrument.setTestType(objects[11].toString());
            }
            resultList.add(instrument);
        }
        return resultList;
    }

    @Override
    public List<InstrumentExcelForm> exposeExcelForm(List<String> deptIds, String name, String code, String brandModel, String deptName, String sort, String direction)
    {
        //生成sql(编号升序)
        List<String> sqls = generateSQL(deptIds, name, code, brandModel, deptName, "deptId", Constant.sortDirection.ASC);
        String sql = sqls.get(0)+",code asc";
        //获取数据
        List<Object[]> list = (List<Object[]>) executeSqlForList(sql);
        //转换
        List<Instrument> instrumentList = convertToInstrument(list);
        //生成结果
        return instrumentList.stream().map(e -> {
            InstrumentExcelForm instrumentExcelForm = new InstrumentExcelForm();
            BeanUtils.copyProperties(e, instrumentExcelForm);
            return instrumentExcelForm;
        }).collect(Collectors.toList());
    }

    @Override
    public List<String> searchName(String name)
    {
        String nameStr = "%" + name.trim() + "%";
        return instrumentRepository.searchName(nameStr, Constant.operate.YES);
    }

    @Override
    public List<String> getInstrumentList()
    {
        List<Instrument> instrumentList = instrumentRepository.findByDelFlagOrderByCodeAsc(Constant.operate.YES);
        return instrumentList.stream().map(i -> i.getName() + i.getCode()).collect(Collectors.toList());
    }

    @Override
    public List<String> getInstrumentList(List<String> deptIdList)
    {
        List<Instrument> instrumentList = instrumentRepository.findByDeptIdInAndDelFlagOrderByCodeAsc(deptIdList, Constant.operate.YES);
        return instrumentList.stream().map(i -> i.getName() + i.getCode()).collect(Collectors.toList());
    }

	@Override
	public List<Instrument> findByDeptIdInOrderByCodeAsc(List<String> deptIdList)
	{
		return instrumentRepository.findByDeptIdInAndDelFlagOrderByCodeAsc(deptIdList, Constant.entity.YES);
	}

	@Override
	public List<Instrument> findByIdIn(List<String> idList)
	{
		return instrumentRepository.findByIdInAndDelFlag(idList, Constant.entity.YES);
	}

    @Override
    public Map<String, Instrument> getCodeAndNameMap(List<String> instrumentCodeList)
    {
        List<Instrument> instrumentList = instrumentRepository.findByCodeInAndDelFlag(instrumentCodeList, Constant.operate.YES);
        Map<String, Instrument> map = instrumentList.stream().collect(Collectors.toMap(Instrument::getCode, i -> i));
        return map;
    }

    @Override
    public Instrument findByCode(String code)
    {
        Instrument instrument = instrumentRepository.findByCodeAndDelFlag(code, Constant.operate.YES);
        return instrument;
    }

    @Override
    public List<DictionaryData> codeListByDeptIdIn(List<String> deptIdList)
    {
        List<DictionaryData> dictionaryDataList = new ArrayList<>();
        List<Instrument> instrumentList = instrumentRepository.findByDeptIdInAndDelFlagOrderByCodeAsc(deptIdList, Constant.entity.YES);
        if (Util.blank.isNotBlank(instrumentList))
        {
            for (Instrument instrument : instrumentList)
            {
                DictionaryData dictionaryData = new DictionaryData();
                dictionaryData.setId(instrument.getId());
                dictionaryData.setDisplayName(instrument.getCode());
                dictionaryData.setDisplayValue(instrument.getCode());
                dictionaryData.setType(instrument.getInstrumentType());
                dictionaryDataList.add(dictionaryData);
            }
        }
        return dictionaryDataList;
    }

    @Override
    public List<Instrument> saveAll(List<Instrument> instrumentList)
    {
        return this.instrumentRepository.saveAll(instrumentList);
    }
}
