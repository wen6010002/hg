package cn.szhg.tduck.system.util;

import cn.hutool.core.util.ObjectUtil;
import cn.szhg.tduck.system.vo.TreeSelectVO;


import java.util.*;

/**
 * TreeUtils 树形数据转换工具类
 *
 * @author WuChaoRun
 * @createTime 2024/2/1 09:26:45
 */
public class TreeUtils {

    /**
     * 构建父子关系的树结构数据列表
     *
     * @param list 树结构数据列表
     * @return 构建父子关系的树结构数据列表
     */
    public static List<TreeSelectVO> buildTreeSelect(List<TreeSelectVO> list) {
        List<TreeSelectVO> returnList = new ArrayList<>();
        List<String> tempList = new ArrayList<>();
        for (TreeSelectVO dept : list) {
            tempList.add(dept.getId());
        }
        for (TreeSelectVO dept : list) {
            // 如果是顶级节点, 遍历该父节点的所有子节点
            if (!tempList.contains(dept.getParentId())) {
                recursionFn(list, dept);
                returnList.add(dept);
            }
        }
        if (returnList.isEmpty()) {
            returnList = list;
        }
        return returnList;
    }

    /**
     * 在已构建完成的树形数据结构上追加新的数据,如在部门树上追加用户,生成用户与部门的关系树
     *
     * @param treeSourceList 源树数据列表
     * @param treeAppendList 追加的数据列表
     */
    public static void appendBuildTreeSelect(List<TreeSelectVO> treeSourceList, List<TreeSelectVO> treeAppendList) {
        Map<String, List<TreeSelectVO>> treeAppendMap = new HashMap<>(16);
        for (TreeSelectVO user : treeAppendList) {
            if (ObjectUtil.isNotNull(user.getParentId()) && treeAppendMap.containsKey(user.getParentId())) {
                List<TreeSelectVO> tmp = treeAppendMap.get(user.getParentId());
                tmp.add(user);
                treeAppendMap.put(user.getParentId(), tmp);
            } else {
                List<TreeSelectVO> tmp = new ArrayList<>();
                tmp.add(user);
                treeAppendMap.put(user.getParentId(), tmp);
            }
        }
        scopeErgodic(treeSourceList, treeAppendMap);
    }

    /**
     * 把数据源列表 sourceList 递归生成以 rootNode 作为根节点的树结构
     *
     * @param sourceList 数据源
     * @param rootNode   根节点
     */
    private static void recursionFn(List<TreeSelectVO> sourceList, TreeSelectVO rootNode) {
        // 得到子节点列表
        List<TreeSelectVO> childList = getChildList(sourceList, rootNode);
        rootNode.setChildren(childList);
        for (TreeSelectVO tChild : childList) {
            if (hasDeptChild(sourceList, tChild)) {
                recursionFn(sourceList, tChild);
            }
        }
    }

    /**
     * 得到parentNode的子节点列表
     *
     * @param sourceList 数据源
     * @param parentNode 父节点
     * @return 子节点列表
     */
    private static List<TreeSelectVO> getChildList(List<TreeSelectVO> sourceList, TreeSelectVO parentNode) {
        List<TreeSelectVO> childList = new ArrayList<>();
        for (TreeSelectVO selectVO : sourceList) {
            if (ObjectUtil.isNotNull(selectVO.getParentId()) && ObjectUtil.equals(selectVO.getParentId(), parentNode.getId())) {
                childList.add(selectVO);
            }
        }
        return childList;
    }

    /**
     * 判断parentNode在数据源sourceList中是否有子节点
     *
     * @param sourceList 数据源
     * @param parentNode 父节点
     * @return boolean类型。 true:有子节点列表; false:没有子节点列表
     */
    private static boolean hasDeptChild(List<TreeSelectVO> sourceList, TreeSelectVO parentNode) {
        return getChildList(sourceList, parentNode).size() > 0;
    }

    /**
     * 广度遍历,追加树数据
     *
     * @param treeSourceList 源树数据列表
     * @param treeAppendMap  追加的数据Map
     */
    private static void scopeErgodic(List<TreeSelectVO> treeSourceList, Map<String, List<TreeSelectVO>> treeAppendMap) {
        Queue<TreeSelectVO> queue = new LinkedList<>(treeSourceList);
        TreeSelectVO tree = queue.poll();
        if (ObjectUtil.isNotNull(tree) && ObjectUtil.isNotNull(tree.getId()) && treeAppendMap.containsKey(tree.getId())) {
            tree.getChildren().addAll(treeAppendMap.get(tree.getId()));
        }
        while (ObjectUtil.isNotNull(tree)) {
            if (ObjectUtil.isNotNull(tree.getChildren())) {
                for (TreeSelectVO vo : tree.getChildren()) {
                    if (treeAppendMap.containsKey(vo.getId())) {
                        vo.getChildren().addAll(treeAppendMap.get(vo.getId()));
                    }
                    queue.offer(vo);
                }
            }
            tree = queue.poll();
        }
    }

}
