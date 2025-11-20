package cn.szhg.oa.domain.service.dflj.impl;

import cn.szhg.api.admin.response.data.Integrity;
import cn.szhg.api.oa.response.data.XfProblemInfo;
import cn.szhg.oa.domain.entity.convertor.XfProblemConvertor;
import cn.szhg.oa.domain.entity.dflj.XfProblem;
import cn.szhg.oa.domain.service.dflj.XfProblemService;
import cn.szhg.oa.infrastructure.mysql.mapper.XfProblemMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * 信访问题表服务实现
 * @author system
 * @since 2025-08-20
 */
@Service
@RequiredArgsConstructor
public class XfProblemServiceImpl extends ServiceImpl<XfProblemMapper, XfProblem> implements XfProblemService {

    private final XfProblemMapper xfProblemMapper;

    @Override
    public Integrity countAllDisciplines(String code) {
        return xfProblemMapper.countAllDisciplines(code);
    }

    @Override
    public List<XfProblemInfo> getList(String code) {
        LambdaQueryWrapper<XfProblem> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(XfProblem::getAttribute02, code)
                .orderByDesc(XfProblem::getHandTime);
        List<XfProblem> list = list();
        List<XfProblemInfo> listVo = new ArrayList<>();
        for(XfProblem xfProblem : list){
            XfProblemInfo xfProblemInfo = XfProblemConvertor.INSTANCE.mapToVo(xfProblem);
            listVo.add(xfProblemInfo);
        }
        return listVo;
    }
}
