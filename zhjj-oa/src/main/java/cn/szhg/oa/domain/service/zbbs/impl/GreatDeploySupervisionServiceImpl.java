package cn.szhg.oa.domain.service.zbbs.impl;

import cn.hutool.core.util.StrUtil;
import cn.szhg.base.utils.ServletUtils;
import cn.szhg.oa.domain.entity.zbbs.GreatDeploySupervision;
import cn.szhg.oa.domain.entity.zbbs.request.GreatDeploySupervisionPageQueryRequest;
import cn.szhg.oa.domain.enums.zbbs.GreatDeploySupervisionStatus;
import cn.szhg.oa.domain.service.zbbs.GreatDeploySupervisionService;
import cn.szhg.oa.infrastructure.mysql.mapper.GreatDeploySupervisionMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
 * 重大部署监督检查表服务实现类
 * @author jinwuang
 * @since 2025-08-28
 */
@Service
@RequiredArgsConstructor
public class GreatDeploySupervisionServiceImpl extends ServiceImpl<GreatDeploySupervisionMapper, GreatDeploySupervision> implements GreatDeploySupervisionService {

    private final GreatDeploySupervisionMapper greatDeploySupervisionMapper;

    @Override
    public IPage<GreatDeploySupervision> queryPage(GreatDeploySupervisionPageQueryRequest request) {

        Page<GreatDeploySupervision> page = new Page<>(request.getCurrentPage(), request.getPageSize());
        LambdaQueryWrapper<GreatDeploySupervision> queryWrapper = new LambdaQueryWrapper<>();
        
        // 根据条件构建查询
        if (StrUtil.isNotBlank(request.getSupervisionUnitName())) {
            queryWrapper.eq(GreatDeploySupervision::getSupervisionUnitName, request.getSupervisionUnitName());
        }
        if (StrUtil.isNotBlank(request.getBySupervisionUnitName())) {
            queryWrapper.eq(GreatDeploySupervision::getBySupervisionUnitName, request.getBySupervisionUnitName());
        }
        if (StrUtil.isNotBlank(request.getFlag())) {
            if(!StrUtil.equals(request.getFlag(), GreatDeploySupervisionStatus.DRAFT.getCode())
                    || !StrUtil.equals(request.getFlag(), GreatDeploySupervisionStatus.REJECTED.getCode()))return null;
            queryWrapper.eq(GreatDeploySupervision::getFlag, request.getFlag());
        }
        
        // 获取当前登录用户ID（通常通过请求头传递）
        String currentUserId = ServletUtils.getRequest().getHeader("X-User-Id");
        if (StrUtil.isBlank(currentUserId)) {
            // 如果没有用户ID，可以尝试其他方式获取，或者返回空结果
            currentUserId = ServletUtils.getRequest().getHeader("userId");
        }
        System.out.println("当前用户ID：" + currentUserId);
        
        queryWrapper.eq(GreatDeploySupervision::getDelFlag, "0");
        
        // 只查询当前用户创建的记录
        if (StrUtil.isNotBlank(currentUserId)) {
            queryWrapper.eq(GreatDeploySupervision::getCreateBy, currentUserId);
        }
        
        queryWrapper.orderByDesc(GreatDeploySupervision::getCreateTime);
        
        return greatDeploySupervisionMapper.selectPage(page, queryWrapper);
    }

    @Override
    public Boolean addGreatDeploySupervision(GreatDeploySupervision greatDeploySupervision) {
        greatDeploySupervision.setCreateTime(LocalDateTime.now());
        // todo 文件上传
        return save(greatDeploySupervision);
    }

    @Override
    public Boolean updateGreatDeploySupervision(GreatDeploySupervision greatDeploySupervision) {
        greatDeploySupervision.setUpdateTime(LocalDateTime.now());
        return updateById(greatDeploySupervision);
    }

    @Override
    public Boolean deleteById(String id) {
        return removeById(id);
    }

    @Override
    public Boolean submitGreatDeploySupervision(String id) {
        GreatDeploySupervision greatDeploySupervision = getById(id);
        if (greatDeploySupervision == null) {
            return false;
        }
        //修改状态
        greatDeploySupervision.setFlag(GreatDeploySupervisionStatus.SUBMITTED.getCode());
        greatDeploySupervision.setUpdateTime(LocalDateTime.now());
        return updateById(greatDeploySupervision);
    }
}