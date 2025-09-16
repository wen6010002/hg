package cn.szhg.oa.service.supervise.impl;

import cn.szhg.api.oa.request.TimeCondition;
import cn.szhg.api.oa.response.data.supervise.XsxcVO;
import cn.szhg.oa.infrastructure.mysql.mapper.SuperviseQueryMapper;
import cn.szhg.oa.service.supervise.SuperviseQueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 监督查询服务实现
 */
@Service
@RequiredArgsConstructor
public class SuperviseQueryServiceImpl implements SuperviseQueryService {

    private final SuperviseQueryMapper superviseQueryMapper;

    @Override
    public List<XsxcVO> listRectification(TimeCondition timeCondition, List<String> deptAndChildrenIds) {
        return superviseQueryMapper.listRectification(timeCondition, deptAndChildrenIds);
    }

    @Override
    public List<XsxcVO> listSuperviseLog(TimeCondition timeCondition, List<String> deptAndChildrenIds) {
        return superviseQueryMapper.listSuperviseLog(timeCondition, deptAndChildrenIds);
    }

    @Override
    public List<XsxcVO> listExamine(TimeCondition timeCondition, List<String> deptAndChildrenIds) {
        return superviseQueryMapper.listExamine(timeCondition, deptAndChildrenIds);
    }

}