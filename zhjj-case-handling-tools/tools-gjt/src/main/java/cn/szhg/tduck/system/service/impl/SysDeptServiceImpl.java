package cn.szhg.tduck.system.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.tduck.system.entity.SysDeptEntity;
import cn.szhg.tduck.system.service.SysDeptService;
import cn.szhg.tduck.system.vo.TreeSelectVO;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 部门管理 服务实现
 *
 * @author smalljop
 */
@Service
@RequiredArgsConstructor
public class SysDeptServiceImpl  implements SysDeptService {

//    private final SysDeptMapper deptMapper;
//    private final SysRoleMapper roleMapper;
//
//    /**
//     * 查询部门管理数据
//     *
//     * @param dept 查询条件
//     * @return 部门列表
//     */
//    @Override
//    public List<SysDeptEntity> getDeptList(SysDeptEntity dept) {
//        return deptMapper.selectDeptList(QueryWrapperUtils.toSimpleQuery(dept));
//    }
//
//    /**
//     * 新增保存部门信息
//     *
//     * @param dept 部门信息
//     * @return 结果
//     */
//    @Override
//    public int saveDept(SysDeptEntity dept) {
//        SysDeptEntity info = deptMapper.selectById(dept.getParentId());
//        // 如果父节点不为正常状态,则不允许新增子节点
//        if (!StrUtil.equals(SystemStatusEnum.OK.getCode(), info.getStatus())) {
//            throw new BaseException("部门停用,不允许新增");
//        }
//        dept.setParentIds(info.getParentIds() + "," + dept.getParentId());
//        return deptMapper.insert(dept);
//    }
//
//    /**
//     * 修改保存部门信息
//     *
//     * @param dept 部门信息
//     * @return 结果
//     */
//    @Override
//    public int updateDept(SysDeptEntity dept) {
//        SysDeptEntity newParentDept = deptMapper.selectById(dept.getParentId());
//        SysDeptEntity oldDept = deptMapper.selectById(dept.getId());
//        if (ObjectUtil.isNotNull(newParentDept) && ObjectUtil.isNotNull(oldDept)) {
//            String newParentIds = newParentDept.getParentIds() + "," + newParentDept.getId();
//            String oldParentIds = oldDept.getParentIds();
//            dept.setParentIds(newParentIds);
//            // 更新部门子元素关系
//            updateDeptChildren(dept.getId(), newParentIds, oldParentIds);
//        }
//        int result = deptMapper.updateById(dept);
//        // 如果该部门是启用状态,则启用该部门的所有上级部门
//        if (StrUtil.equals(SystemStatusEnum.OK.getCode(), dept.getStatus())) {
//            updateParentDeptStatusNormal(dept);
//        }
//        return result;
//    }
//
//    /**
//     * 查询部门是否存在用户
//     *
//     * @param deptId 部门ID
//     * @return 结果 true 存在 false 不存在
//     */
//    @Override
//    public boolean checkDeptExistUser(String deptId) {
//        int result = deptMapper.checkDeptExistUser(deptId);
//        return result > 0;
//    }
//
//    /**
//     * 校验部门名称是否唯一(todo 返回boolean,UserConstants.UNIQUE改为枚举类型)
//     *
//     * @param dept 部门信息
//     * @return 结果
//     */
//    @Override
//    public String checkDeptNameUnique(SysDeptEntity dept) {
//        String deptId = ObjectUtil.isNull(dept.getId()) ? "-1L" : dept.getId();
////         获取同一父节点下是否有该部门名称
//        SysDeptEntity info = deptMapper.checkDeptNameUnique(dept.getName(), dept.getParentId());
//        if (ObjectUtil.isNotNull(info) && ObjectUtil.notEqual(info.getId(), deptId)) {
//            return UserConstants.NOT_UNIQUE;
//        }
//        return UserConstants.UNIQUE;
//    }
//
//    /**
//     * 根据角色ID查询该角色有的部门列表信息
//     *
//     * @param roleId 角色ID
//     * @return 选中部门列表
//     */
//    @Override
//    public List<String> getDeptListByRoleId(String roleId) {
//        SysRoleEntity role = roleMapper.selectById(roleId);
//        return deptMapper.selectDeptListByRoleId(roleId, role.getDeptCheckStrictly());
//    }
//
//    /**
//     * 根据部门ID查询其所有正常状态的子部门数量
//     *
//     * @param deptId 部门ID
//     * @return 子部门数
//     */
//    @Override
//    public int getNormalChildrenDeptById(String deptId) {
//        List<SysDeptEntity> allDeptList = CollUtil.newArrayList();
//        List<SysDeptEntity> list = getChildrenDeptByIdList(CollUtil.newArrayList(deptId), allDeptList);
//        if (CollectionUtil.isEmpty(list)) {
//            return 0;
//        }
//        List<SysDeptEntity> sysDeptEntityList = list.stream().filter(item -> StrUtil.equals(SystemStatusEnum.OK.getCode(), item.getStatus())).collect(Collectors.toList());
//        return CollectionUtil.isNotEmpty(sysDeptEntityList) ? sysDeptEntityList.size() : 0;
//    }
//
//    /**
//     * 是否存在子节点
//     *
//     * @param deptId 部门ID
//     * @return 结果
//     */
//    @Override
//    public boolean hasChildByDeptId(String deptId) {
//        List<SysDeptEntity> idList = getChildrenDeptList(deptId);
//        return CollectionUtil.isNotEmpty(idList);
//    }
//
//    /**
//     * 获取子部门列表
//     *
//     * @param deptId 部门Id
//     * @return 子部门列表
//     */
//    public List<SysDeptEntity> getChildrenDeptList(String deptId) {
//        List<SysDeptEntity> allDeptList = CollUtil.newArrayList();
//        return getChildrenDeptByIdList(CollUtil.newArrayList(deptId), allDeptList);
//    }
//
//    /**
//     * 根据部门id获取其子部门Id列表
//     *
//     * @param deptId 部门id
//     * @return 子部门Id列表
//     */
//    @Override
//    public List<String> getChildrenDeptIdList(String deptId) {
//        List<SysDeptEntity> list = getChildrenDeptList(deptId);
//        if (CollectionUtil.isNotEmpty(list)) {
//            return list.stream().map(SysDeptEntity::getId).collect(Collectors.toList());
//        }
//        return CollUtil.newArrayList();
//    }
//
//    /**
//     * 构建前端所需要的部门树结构
//     *
//     * @param depts 部门列表
//     * @return 部门树结构
//     */
//    @Override
//    public List<TreeSelectVO> buildDeptTreeSelect(List<SysDeptEntity> depts) {
//        List<TreeSelectVO> treeSelectVOList = depts.stream().map(TreeSelectVO::new).collect(Collectors.toList());
//        return TreeUtils.buildTreeSelect(treeSelectVOList);
//    }
//
//    /**
//     * 递归查询子部门列表
//     *
//     * @param deptIdList  部门Id
//     * @param allDeptList 空集合
//     * @return 子部门列表
//     */
//    private List<SysDeptEntity> getChildrenDeptByIdList(List<String> deptIdList, List<SysDeptEntity> allDeptList) {
//        if (CollectionUtil.isEmpty(deptIdList)) {
//            return CollUtil.newArrayList();
//        }
//        List<SysDeptEntity> list = deptMapper.selectList(Wrappers.<SysDeptEntity>lambdaQuery()
//                .in(SysDeptEntity::getParentId, deptIdList));
//        if (CollectionUtil.isNotEmpty(list)) {
//            allDeptList.addAll(list);
//            getChildrenDeptByIdList(list.stream().map(SysDeptEntity::getId).collect(Collectors.toList()), allDeptList);
//        }
//        return allDeptList;
//    }
//
//    /**
//     * 修改该部门的父级部门状态
//     *
//     * @param dept 当前部门
//     */
//    private void updateParentDeptStatusNormal(SysDeptEntity dept) {
//        String parentIds = dept.getParentIds();
//        List<String> deptIds = Convert.toList(String.class, parentIds);
//        deptMapper.update(new SysDeptEntity() {{
//            setStatus(SystemStatusEnum.OK.getCode());
//        }}, Wrappers.<SysDeptEntity>lambdaUpdate().in(SysDeptEntity::getId, deptIds));
//    }
//
//    /**
//     * 修改子元素关系
//     *
//     * @param deptId       被修改的部门ID
//     * @param newParentIds 新的父ID集合
//     * @param oldParentIds 旧的父ID集合
//     */
//    public void updateDeptChildren(String deptId, String newParentIds, String oldParentIds) {
//        List<SysDeptEntity> children = getChildrenDeptList(deptId);
//        for (SysDeptEntity child : children) {
//            child.setParentIds(child.getParentIds().replaceFirst(oldParentIds, newParentIds));
//        }
//        if (children.size() > 0) {
//            deptMapper.updateDeptChildren(children);
//        }
//    }


    @Override
    public List<SysDeptEntity> getDeptList(SysDeptEntity dept) {
        return List.of();
    }

    @Override
    public int saveDept(SysDeptEntity dept) {
        return 0;
    }

    @Override
    public int updateDept(SysDeptEntity dept) {
        return 0;
    }

    @Override
    public boolean checkDeptExistUser(String deptId) {
        return false;
    }

    @Override
    public String checkDeptNameUnique(SysDeptEntity dept) {
        return "";
    }

    @Override
    public List<String> getDeptListByRoleId(String roleId) {
        return List.of();
    }

    @Override
    public int getNormalChildrenDeptById(String deptId) {
        return 0;
    }

    @Override
    public boolean hasChildByDeptId(String deptId) {
        return false;
    }

    @Override
    public List<String> getChildrenDeptIdList(String deptId) {
        return List.of();
    }

    @Override
    public List<TreeSelectVO> buildDeptTreeSelect(List<SysDeptEntity> depts) {
        return List.of();
    }

    @Override
    public boolean saveBatch(Collection<SysDeptEntity> entityList, int batchSize) {
        return false;
    }

    @Override
    public boolean saveOrUpdateBatch(Collection<SysDeptEntity> entityList, int batchSize) {
        return false;
    }

    @Override
    public boolean updateBatchById(Collection<SysDeptEntity> entityList, int batchSize) {
        return false;
    }

    @Override
    public boolean saveOrUpdate(SysDeptEntity entity) {
        return false;
    }

    @Override
    public SysDeptEntity getOne(Wrapper<SysDeptEntity> queryWrapper, boolean throwEx) {
        return null;
    }

    @Override
    public Optional<SysDeptEntity> getOneOpt(Wrapper<SysDeptEntity> queryWrapper, boolean throwEx) {
        return Optional.empty();
    }

    @Override
    public Map<String, Object> getMap(Wrapper<SysDeptEntity> queryWrapper) {
        return Map.of();
    }

    @Override
    public <V> V getObj(Wrapper<SysDeptEntity> queryWrapper, Function<? super Object, V> mapper) {
        return null;
    }

    @Override
    public BaseMapper<SysDeptEntity> getBaseMapper() {
        return null;
    }

    @Override
    public Class<SysDeptEntity> getEntityClass() {
        return null;
    }
}
