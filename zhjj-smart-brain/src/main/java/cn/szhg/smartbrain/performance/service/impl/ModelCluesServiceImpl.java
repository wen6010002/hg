package cn.szhg.smartbrain.performance.service.impl;

import cn.szhg.api.admin.response.data.UserInfo;
import cn.szhg.api.admin.service.SysUserFacadeService;
import cn.szhg.smartbrain.performance.dto.ModelCluesDto;
import cn.szhg.smartbrain.performance.infrastructure.mysql.mapper.ModelCluesMapper;
import cn.szhg.smartbrain.performance.service.ModelCluesService;
import cn.szhg.smartbrain.performance.vo.ModelCluesVO;
import cn.szhg.smartbrain.performance.vo.ModelTableVO;
import cn.szhg.smartbrain.performance.vo.ModelWorkVO;
import cn.szhg.smartbrain.performance.vo.OperateRecordVo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class ModelCluesServiceImpl implements ModelCluesService {

    private final ModelCluesMapper modelCluesMapper;
    private final SysUserFacadeService sysUserFacadeService;

    @Override
    public List<ModelWorkVO> getWorkingData(ModelCluesDto modelCluesDto) {
        LocalDateTime currentTime = LocalDateTime.now().toLocalDate().atStartOfDay();
        return modelCluesMapper.getWorkingData(modelCluesDto,currentTime);
    }

    @Override
    public List<ModelCluesVO> getModelCluesData(ModelCluesDto modelCluesDto) {
        LocalDateTime currentTime = LocalDateTime.now().toLocalDate().atStartOfDay();
        List<ModelTableVO> modelTableVo = modelCluesMapper.getTableNames(modelCluesDto);
        List<ModelCluesVO> result = new ArrayList<>();

        for (ModelTableVO vo : modelTableVo) {
            String tableName = vo.getModelTableName();
            String modelCode = vo.getModelCode();

            ModelCluesVO stats = new ModelCluesVO();
            stats.setModelCode(modelCode);

            // 查询总数
            Long totalCount = modelCluesMapper.getTotalCount(tableName,currentTime);
            stats.setCluesCount(totalCount != null ? totalCount : 0);

            // 查询各状态数量
            stats.setUnprocessedCount(getCountByStatus(tableName, currentTime,0));
            stats.setTemporaryCount(getCountByStatus(tableName, currentTime,5));
            stats.setFocusCount(getCountByStatus(tableName, currentTime,4));
            stats.setTransferCount(getCountByStatus(tableName, currentTime,3));
            stats.setProcessedCount(getCountByStatus(tableName, currentTime,1));

            result.add(stats);
        }

        return result;
    }

    @Override
    public List<OperateRecordVo> getPersonalInformation() {
        /* 获取当前用户信息*/// TODO: 2025/9/22 临时开发
//        String userId = (String) StpUtil.getLoginId();
        String userId = "1912039930872971265";
        UserInfo userInfo = sysUserFacadeService.getUserInfoByUserId(userId).getData();
        return modelCluesMapper.getPersonalInformation(userInfo.getUsername());
    }

    private Long getCountByStatus(String tableName, LocalDateTime currentTime,Integer status) {
        Long count = modelCluesMapper.getCountByStatus(tableName, currentTime,status);
        return count != null ? count : 0;
    }
}
