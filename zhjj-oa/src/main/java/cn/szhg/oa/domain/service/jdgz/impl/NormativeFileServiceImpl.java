package cn.szhg.oa.domain.service.jdgz.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.oa.domain.entity.jdgz.NormativeFile;
import cn.szhg.oa.domain.entity.jdgz.request.NormativeFilePageRequest;
import cn.szhg.oa.infrastructure.mysql.mapper.NormativeFileMapper;
import cn.szhg.oa.domain.service.jdgz.NormativeFileService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * 规范性文件服务实现类
 */
@Service
public class NormativeFileServiceImpl extends ServiceImpl<NormativeFileMapper, NormativeFile> implements NormativeFileService {

    @Override
    public Page<NormativeFile> queryPage(NormativeFilePageRequest request) {
        Page<NormativeFile> page = new Page<>(request.getCurrentPage(), request.getPageSize());

        LambdaQueryWrapper<NormativeFile> queryWrapper = new LambdaQueryWrapper<>();


        // 根据文件标题进行模糊查询
        queryWrapper.like(StrUtil.isNotBlank(request.getTitle()), NormativeFile::getTitle, request.getTitle());
        // 根据文件文号进行精确查询
        queryWrapper.eq(StrUtil.isNotBlank(request.getFileNo()), NormativeFile::getFileNo, request.getFileNo());
        // 根据文件等级进行精确查询
        queryWrapper.eq(StrUtil.isNotBlank(request.getLevel()), NormativeFile::getLevel, request.getLevel());

        // 根据创建时间范围进行查询
        if (request.getStartTime() != null) {
            queryWrapper.ge(NormativeFile::getCreateTime, request.getStartTime());
        }
        if (request.getEndTime() != null) {
            queryWrapper.le(NormativeFile::getCreateTime, request.getEndTime());
        }

        return baseMapper.selectPage(page, queryWrapper);
    }

    @Override
    public Boolean saveInfo(NormativeFile normativeFile) {
        String currentUserId = (String)StpUtil.getLoginId();
        normativeFile.setCreateBy(currentUserId);
        return save(normativeFile);
    }
}
