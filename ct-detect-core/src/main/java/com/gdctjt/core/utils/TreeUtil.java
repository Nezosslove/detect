package com.gdctjt.core.utils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import com.gdctjt.core.model.TreeInterface;

import cn.hutool.core.util.ObjectUtil;

/**
 * -将list封装成树结构
 * @author chenguang
 * @date 2021年8月30日上午10:48:13
 */
public class TreeUtil {
	
	/**
	 * -封装成树
	 * @author chenguang
	 * @date 2021年8月30日上午11:15:11
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public static List toTree(List list) {
        Map<Object, List> map = new HashMap<Object, List>();
        List<String> rootIds = new ArrayList<String>();
        Set<String> parentIds = new HashSet<String>();
        List<String> ids = new ArrayList<String>();
        for(Object o : list)
        {
        	TreeInterface node = (TreeInterface) o;
            Object parentId = node.getParentId();
            parentIds.add((String) parentId);
            ids.add((String) node.getId());
            if(map.containsKey(parentId)) // 保存parentId相同的节点
            {
                map.get(parentId).add(o);
            }
            else
            {
                List mapValue = new ArrayList();
                mapValue.add(o);
                map.put(parentId, mapValue);
            }
        }
        for (String parentId : parentIds)
        {// 找出根节点id
			if (!ids.contains(parentId))
			{
				rootIds.add(parentId);
			}
		}
        List<TreeInterface> roots = (List<TreeInterface>) list.stream().filter(obj -> {
        	TreeInterface node = (TreeInterface) obj;
        	return rootIds.contains(node.getParentId());
        }).collect(Collectors.toList()); // 过滤出根节点
        for (TreeInterface root : roots)
        {
        	List children = map.get(root.getId());
            recursionToTree(children, map);
            root.setChildNode(children);
		}
        return roots;
    }

	/**
	 * -递归渲染成树
	 * @author chenguang
	 * @date 2021年8月30日下午2:13:01
	 */
    @SuppressWarnings("rawtypes")
	private static void recursionToTree(List list, Map<Object, List> map){
    	if (ObjectUtil.isNotNull(list))
    	{
            for(Object o : list)
            {
            	TreeInterface t = (TreeInterface) o;
                Object key = t.getId();
                if(map.containsKey(key))
                {
                    List children = map.get(key);
                    t.setChildNode(children);
                    recursionToTree(children, map);
                }
            }
    	}
    }
}
