package com.gdctjt.backstage.testdetect.instrument;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateTime;
import com.gdctjt.backstage.core.util.ExcelInUtils;
import com.gdctjt.backstage.core.util.ExcelUtils;
import com.gdctjt.core.constants.Constant;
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

    @Override
    public Boolean validateCode(String id, String code)
    {
        return this.validateUnique(id, "code", code);
    }

    @Override
    public ImportResultVo importFile(MultipartFile[] files)
    {
        //导入结果汇总
        ImportResultVo importResultVo = new ImportResultVo();
        //导入失败行号和原因列表
        List<ImportResult> resultList = new ArrayList<>();
        //待保存仪器列表
        List<Instrument> instrumentList = new ArrayList<>();
        //获取全部数据
        List<Instrument> list = listByDelFlag(Constant.operate.YES);
        //全部编码集合
        Set<String> codeSet = list.stream().map(Instrument::getCode).collect(Collectors.toSet());
        //编码和实体集合
        Map<String, Instrument> map = list.stream().collect(Collectors.toMap(Instrument::getCode, Function.identity()));

        //统计数据：成功数、失败数和总数
        int successNum = 0, failNum = 0, num = 1;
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
                String code = String.valueOf(objects0.get(1)).trim();
                //字段名称不为仪器名称或仪器编号,即返回模板错误
                if(!"仪器名称".equals(name) || !"仪器编号".equals(code))
                    return null;
            }
            //第0行为标题跳过,从第1行开始
            for (int i = 1; i < item.size(); ++i)
            {
                List<Object> objects = item.get(i);
                ++num;
                //防止访问越界
                int j = 0;
                if(j < objects.size() && Util.blank.isNotBlank(objects.get(j)))
                {
                    String name = String.valueOf(objects.get(j++)).trim();
                    //名称不为空
                    if(Util.blank.isNotBlank(name))
                    {
                        //编码不为空
                        if(j < objects.size() && Util.blank.isNotBlank(objects.get(j)))
                        {
                            String code = String.valueOf(objects.get(j)).trim();
                            //编码存在：更新仪器
                            if(Util.blank.isNotBlank(code) && codeSet.contains(code))
                            {
                                ++successNum;
                                Instrument instrument = map.getOrDefault(code,new Instrument());
                                if(Util.blank.isNotBlank(instrument.getId()))
                                {
                                    instrument.setName(name);
                                    instrumentList.add(instrument);
                                }
                                else
                                {
                                    instrumentList.remove(instrument);
                                    Instrument instrumentNew = new Instrument();
                                    instrumentNew.setName(name);
                                    instrumentNew.setCode(code);
                                    instrumentList.add(instrumentNew);
                                }
                            }
                            //编码不存在：插入新仪器
                            else
                            {
                                ++successNum;
                                Instrument instrument = new Instrument();
                                instrument.setName(name);
                                instrument.setCode(code);
                                instrumentList.add(instrument);
                                //编号加入已存在编号
                                codeSet.add(code);
                                map.put(code,instrument);
                            }
                        }
                        //编码为空：生成失败消息
                        else
                        {
                            ++failNum;
                            ImportResult importResult = new ImportResult();
                            //设置行号
                            importResult.setLineNo(num);
                            //设置失败原因：编号为空
                            importResult.setFailReason(ImportResult.FAIL_REASON_CODE_EMPTY);
                            resultList.add(importResult);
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
                        resultList.add(importResult);
                    }
                }
            }
        }
        //非空保存数据
        if(CollectionUtil.isNotEmpty(instrumentList))
        {
            instrumentRepository.saveAll(instrumentList);
        }
        //设置导入结果
        //导入成功数
        importResultVo.setSuccessNum(successNum);
        //导入失败数
        importResultVo.setFailNum(failNum);
        //导入失败行号和原因
        importResultVo.setImportResultList(resultList);
        return importResultVo;
    }

    @Override
    public Page<Instrument> listJson(String search, String name, String code, String createBy, String sort, String direction, Pageable pageable)
    {
        //生成sql
        List<String> sqls = generateSQL(search, name, code, createBy, sort, direction);
        //获取结果
        Page<Object[]> objects = executeSqlForPage(sqls.get(0), sqls.get(1), pageable);
        //转换
        List<Instrument> resultList = convertToInstrument(objects.getContent());
        return new PageImpl<>(resultList, pageable, objects.getTotalElements());
    }

    //生成模糊搜索条件
    private String generateFuzzySearchCondition(String search) {
        StringBuilder condition = new StringBuilder();
        if (Util.blank.isNotBlank(search))
        {
            String[] arr = search.split(" ");
            //拼接模糊搜索条件
            for (String str : arr)
            {
                //名称
                condition.append(" `name` LIKE '%");
                condition.append(str);
                condition.append("%' OR ");
                //编码
                condition.append(" `code` LIKE '%");
                condition.append(str);
                condition.append("%' OR ");
                //创建人名称
                condition.append(" create_by LIKE '%");
                condition.append(str);
                condition.append("%' OR ");
            }
        }
        String tmp = condition.toString();
        //非空去除末尾的 OR
        String result = tmp.length() > 0 ? tmp.substring(0, tmp.length() - 3) : tmp;
        return result;
    }

    //生成高级搜索条件
    private String generateAdvancedSearchCondition(String name, String code, String createBy)
    {
        StringBuilder stringBuilder = new StringBuilder();
        //名称
        if (Util.blank.isNotBlank(name))
        {
            stringBuilder.append("`name` LIKE '%");
            stringBuilder.append(name.trim());
            stringBuilder.append("%' AND ");
        }
        //编码
        if (Util.blank.isNotBlank(code))
        {
            stringBuilder.append("`code` LIKE '%");
            stringBuilder.append(code.trim());
            stringBuilder.append("%' AND ");
        }
        //创建人名称
        if (Util.blank.isNotBlank(createBy))
        {
            stringBuilder.append("create_by LIKE '%");
            stringBuilder.append(createBy.trim());
            stringBuilder.append("%' AND ");
        }
        String tmp = stringBuilder.toString();
        //非空去除末尾的 AND
        String result = tmp.length() > 0 ? tmp.substring(0, tmp.length() - 4) : tmp;
        return result;
    }

    //生成排序条件
    private String generateSortCondition(String sort, String direction)
    {
        StringBuilder condition = new StringBuilder();
        condition.append(" ORDER BY ");
        //为空，默认创建时间倒序
        if(Util.blank.isBlank(sort))
        {
            condition.append("create_date DESC ");
        }
        else
        {
            if("name".equals(sort))
            {
                condition.append("CONVERT(`name` USING GBK)");
            }
            else
            {
                //字段名称驼峰改下划线
                String sortStr = Util.str.toUnderlineCase(sort);
                condition.append(sortStr);
            }
            condition.append(" ");
            condition.append(direction);
        }
        return condition.toString();
    }

    //生成SQL
    private List<String> generateSQL(String search, String name, String code, String createBy, String sort, String direction)
    {
        //生成SQL过程：SELECT/SELECT COUNT(*) + FROM表名 + 模糊搜索条件 + 高级搜索条件 + 排序条件
        StringBuilder condition = new StringBuilder(" FROM td_instrument WHERE ");
        //模糊搜索条件
        String fuzzySearchCondition = generateFuzzySearchCondition(search);
        condition.append(fuzzySearchCondition);
        if(fuzzySearchCondition.length() > 0)
        {
            condition.append(" AND ");
        }
        //高级搜索条件
        String advancedSearchCondition = generateAdvancedSearchCondition(name, code, createBy);
        condition.append(advancedSearchCondition);
        if(advancedSearchCondition.length() > 0)
        {
            condition.append(" AND ");
        }
        condition.append(" del_flag = '1' ");
        //排序条件
        String sortCondition = generateSortCondition(sort, direction);
        //结果查询sql
        String querySql = "SELECT *" + condition.toString() + sortCondition;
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
        List<Instrument> resultList = new ArrayList<>();
        String format = "yyyy-MM-dd HH:mm:ss";
        for(Object[] objects : list)
        {
            Instrument instrument = new Instrument();
            //Id
            instrument.setId(objects[0].toString());
            //创建时间
            instrument.setCreateDate(DateTime.of(objects[1].toString(), format));
            //删除标识
            instrument.setDelFlag(objects[2].toString());
            //更新时间
            instrument.setUpdateDate(DateTime.of(objects[3].toString(), format));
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
            resultList.add(instrument);
        }
        return resultList;
    }

    @Override
    public List<InstrumentExcelForm> exposeExcelForm(String search, String name, String code, String createBy, String sort, String direction)
    {
        //生成sql(编号升序)
        List<String> sqls = generateSQL(search, name, code, createBy, "code", Constant.sortDirection.ASC);
        //获取数据
        List<Object[]> list = (List<Object[]>) executeSqlForList(sqls.get(0));
        //转换
        List<Instrument> instrumentList = convertToInstrument(list);
        //生成结果
        List<InstrumentExcelForm> instrumentExcelFormList = instrumentList.stream().map(e -> {
            InstrumentExcelForm instrumentExcelForm = new InstrumentExcelForm();
            BeanUtils.copyProperties(e, instrumentExcelForm);
            return instrumentExcelForm;
        }).collect(Collectors.toList());
        int i = 1;
        //设置序号
        for(InstrumentExcelForm instrumentExcelForm : instrumentExcelFormList)
        {
            instrumentExcelForm.setSerialNumber(String.valueOf(i++));
        }
        return instrumentExcelFormList;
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
        List<String> list = instrumentList.stream().map(i -> i.getName() + i.getCode()).collect(Collectors.toList());
        return list;
    }
}
