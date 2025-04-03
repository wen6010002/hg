package cn.szhg.tduck.system.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.szhg.tduck.system.entity.SysDeptPostEntity;
import cn.szhg.tduck.system.entity.SysUserEntity;
import cn.szhg.tduck.system.service.SysDeptPostService;
import cn.szhg.tduck.system.vo.SysDeptPostVO;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;

/**
 * 部门岗位关系Service业务层处理
 *
 * @author tduck-gen
 * @date 2022-06-06 16:25:10
 */
@Service
public class SysDeptPostServiceImpl  implements SysDeptPostService {


//


    @Override
    public Page<SysDeptPostVO> page(Page<SysDeptPostVO> page, SysDeptPostEntity deptPost) {
        return null;
    }

    @Override
    public List<String> getPostListByUserId(String userId) {
        return List.of();
    }

    @Override
    public List<String> getDeptPostListByUserId(String userId) {
        return List.of();
    }

    @Override
    public SysUserEntity getDeptLeader(String deptId) {
        return null;
    }

    @Override
    public List<SysUserEntity> getPostUserList(List<String> postId) {
        return List.of();
    }

    @Override
    public boolean saveBatch(Collection<SysDeptPostEntity> entityList, int batchSize) {
        return false;
    }

    @Override
    public boolean saveOrUpdateBatch(Collection<SysDeptPostEntity> entityList, int batchSize) {
        return false;
    }

    @Override
    public boolean updateBatchById(Collection<SysDeptPostEntity> entityList, int batchSize) {
        return false;
    }

    @Override
    public boolean saveOrUpdate(SysDeptPostEntity entity) {
        return false;
    }

    @Override
    public SysDeptPostEntity getOne(Wrapper<SysDeptPostEntity> queryWrapper, boolean throwEx) {
        return null;
    }

    @Override
    public Optional<SysDeptPostEntity> getOneOpt(Wrapper<SysDeptPostEntity> queryWrapper, boolean throwEx) {
        return Optional.empty();
    }

    @Override
    public Map<String, Object> getMap(Wrapper<SysDeptPostEntity> queryWrapper) {
        return Map.of();
    }

    @Override
    public <V> V getObj(Wrapper<SysDeptPostEntity> queryWrapper, Function<? super Object, V> mapper) {
        return null;
    }

    @Override
    public BaseMapper<SysDeptPostEntity> getBaseMapper() {
        return null;
    }

    @Override
    public Class<SysDeptPostEntity> getEntityClass() {
        return null;
    }
}
