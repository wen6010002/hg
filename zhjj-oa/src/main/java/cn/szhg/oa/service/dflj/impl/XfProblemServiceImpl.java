package cn.szhg.oa.service.dflj.impl;

import cn.szhg.api.admin.response.data.DeptInfo;
import cn.szhg.oa.domain.entity.dflj.XfProblem;
import cn.szhg.oa.infrastructure.mysql.mapper.XfProblemMapper;
import cn.szhg.oa.service.dflj.XfProblemService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 信访问题表服务实现
 * @author system
 * @since 2025-08-20
 */
@Service
public class XfProblemServiceImpl extends ServiceImpl<XfProblemMapper, XfProblem> implements XfProblemService {

    @Override
    public List<DeptInfo> getClueInfo(String code) {
        return List.of();
    }
}
