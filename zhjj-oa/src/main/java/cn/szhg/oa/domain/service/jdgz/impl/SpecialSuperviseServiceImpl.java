package cn.szhg.oa.domain.service.jdgz.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.szhg.oa.domain.entity.SysProcess;
import cn.szhg.oa.domain.entity.jdgz.SpecialSupervice;
import cn.szhg.oa.domain.entity.jdgz.request.ZxjdPageRequest;
import cn.szhg.oa.domain.enums.common.type.OaModelTypeEnums;
import cn.szhg.oa.domain.enums.common.type.ProcessOperateTypeEnums;
import cn.szhg.oa.infrastructure.mysql.mapper.SpecialSuperviseMapper;
import cn.szhg.oa.domain.service.common.SysProcessService;
import cn.szhg.oa.domain.service.jdgz.SpecialSuperviseService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SpecialSuperviseServiceImpl extends ServiceImpl<SpecialSuperviseMapper, SpecialSupervice> implements SpecialSuperviseService {

    private SysProcessService sysProcessService;

    @Override
    public Page<SpecialSupervice> pageQueryCreate(ZxjdPageRequest request) {

        Page<SpecialSupervice> page = new Page<>(request.getCurrentPage(), request.getPageSize());

        // 获取当前用户id
        String userId = (String) StpUtil.getLoginId();

        // 查询待办流程的预期操作对象为当前用户的主表id
        List<String> mainIds = sysProcessService.listObjs(new LambdaQueryWrapper<SysProcess>()
                        .select(SysProcess::getMainId)
                        .eq(SysProcess::getExpectObjId, userId)
                        .eq(SysProcess::getOperateType, ProcessOperateTypeEnums.NOT_OPERATED.getCode())
                        .eq(SysProcess::getMainType, OaModelTypeEnums.ZXJD.getCode()),
                obj -> (String) obj
        );

        return null;
    }
}
