package cn.szhg.smartbrain.performance.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.szhg.api.admin.response.data.UserInfo;
import cn.szhg.api.admin.service.SysUserFacadeService;
import cn.szhg.smartbrain.modeling.entity.utils.ActiveListByCodeUtils;
import cn.szhg.smartbrain.performance.dto.ModelCluesDto;
import cn.szhg.smartbrain.performance.dto.NotificationDto;
import cn.szhg.smartbrain.performance.infrastructure.mysql.mapper.ModelCluesMapper;
import cn.szhg.smartbrain.performance.service.ModelCluesService;
import cn.szhg.smartbrain.performance.vo.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class ModelCluesServiceImpl implements ModelCluesService {

    private final ModelCluesMapper modelCluesMapper;
    private final SysUserFacadeService sysUserFacadeService;
    private final ActiveListByCodeUtils activeListByCodeUtils;


    @Override
    public List<ModelWorkVO> getWorkingData(ModelCluesDto modelCluesDto) {
        LocalDateTime currentTime = LocalDateTime.now().toLocalDate().atStartOfDay();
        return modelCluesMapper.getWorkingData(modelCluesDto,currentTime);
    }

    @Override
    public List<ModelCluesVO> getModelCluesData(ModelCluesDto modelCluesDto) {
        List<String> customsCodeList = activeListByCodeUtils.getCustomsAuth();
        LocalDateTime currentTime = LocalDateTime.now().toLocalDate().atStartOfDay();
        List<ModelTableVO> modelTableVo = modelCluesMapper.getTableNames(modelCluesDto);
        List<ModelCluesVO> result = new ArrayList<>();

        for (ModelTableVO vo : modelTableVo) {
            String tableName = vo.getModelTableName();
            String modelCode = vo.getModelCode();

            ModelCluesVO stats = new ModelCluesVO();
            stats.setModelCode(modelCode);

            // 查询总数
            Long totalCount = modelCluesMapper.getTotalCount(tableName,currentTime,customsCodeList);
            stats.setCluesCount(totalCount != null ? totalCount : 0);

            // 查询各状态数量
            stats.setUnprocessedCount(getCountByStatus(tableName, currentTime,0,customsCodeList));
            stats.setTemporaryCount(getCountByStatus(tableName, currentTime,5,customsCodeList));
            stats.setFocusCount(getCountByStatus(tableName, currentTime,4,customsCodeList));
            stats.setTransferCount(getCountByStatus(tableName, currentTime,3,customsCodeList));
            stats.setProcessedCount(getCountByStatus(tableName, currentTime,1,customsCodeList));

            result.add(stats);
        }

        return result;
    }

    @Override
    public List<OperateRecordVo> getPersonalCompleteInfo() {
        /* 获取当前用户信息*/// TODO: 2025/9/22 临时开发
//        String userId = (String) StpUtil.getLoginId();
        String userId = "1912039930872971265";
        UserInfo userInfo = sysUserFacadeService.getUserInfoByUserId(userId).getData();
        return modelCluesMapper.getPersonalCompleteInfo(userInfo.getUsername());
    }

    @Override
    public List<PersonalCluesVo> getPersonalCluesInfo(ModelCluesDto modelCluesDto) {
        /* 获取当前用户权限信息*/// TODO: 2025/9/22 临时开发
        List<String> customsCodeList = activeListByCodeUtils.getCustomsAuth();
        List<ModelTableVO> modelTableVo = modelCluesMapper.getTableNames(modelCluesDto);
        List<PersonalCluesVo> result = new ArrayList<>();

        for (ModelTableVO vo : modelTableVo) {
            String tableName = vo.getModelTableName();
            String modelCode = vo.getModelCode();

            PersonalCluesVo stats = new PersonalCluesVo();
            stats.setModelCode(modelCode);

            // 查询线索情况
            PersonalCluesVo personalCluesVo = modelCluesMapper.getCluesInfo(tableName,modelCluesDto,customsCodeList);
            stats.setId(personalCluesVo.getId());
            stats.setCreateTime(personalCluesVo.getCreateTime());
            stats.setCustomsCode(personalCluesVo.getCustomsCode());
            stats.setActive(personalCluesVo.getActive());

            result.add(stats);
        }

        return result;
    }

    @Override
    public List<PersonalCluesVo> getAbnormalClues(ModelCluesDto modelCluesDto) {
        List<String> customsCodeList = activeListByCodeUtils.getCustomsAuth();
        List<ModelTableVO> modelTableVo = modelCluesMapper.getTableNames(modelCluesDto);
        List<PersonalCluesVo> result = new ArrayList<>();

        for (ModelTableVO vo : modelTableVo) {
            String tableName = vo.getModelTableName();
            String modelCode = vo.getModelCode();

            PersonalCluesVo stats = new PersonalCluesVo();
            stats.setModelCode(modelCode);

            // 查询线索情况
            PersonalCluesVo personalCluesVo = modelCluesMapper.getCluesInfo(tableName,modelCluesDto,customsCodeList);
            stats.setId(personalCluesVo.getId());
            stats.setCreateTime(personalCluesVo.getCreateTime());
            stats.setCurrentTime(LocalDateTime.now());
            stats.setCustomsCode(personalCluesVo.getCustomsCode());
            stats.setActive(personalCluesVo.getActive());
            // 计算间隔天数（向下取整，例如：5天零23小时 → 5天）
            long intervalDays = ChronoUnit.DAYS.between(personalCluesVo.getCreateTime().toLocalDate(), LocalDateTime.now().toLocalDate());
            stats.setIntervalDays((int) intervalDays); // 假设 intervalDays 是 int 类型
            // 只有当间隔天数 > 5 时才加入结果
            if (intervalDays > 5) {
                    result.add(stats);
            }
        }
        return result;
    }

    @Override
    public Boolean AbnormalClues(NotificationDto notificationDto) {
        if (LocalDateTime.now().isAfter(notificationDto.getEstimatedTime())) {
            throw new RuntimeException("当前时间不能晚于预计时间");
        }
        /* 获取当前登录用户信息*/
        String userId = (String) StpUtil.getLoginId();
        UserInfo user = (UserInfo) StpUtil.getSession().get(userId);
        String userName = user.getUsername()+ " " +user.getRealname();
        modelCluesMapper.addAbnormalClues(notificationDto,userName);
        return Boolean.TRUE;
    }

    private Long getCountByStatus(String tableName, LocalDateTime currentTime,Integer status,List<String> customsCodeList) {
        Long count = modelCluesMapper.getCountByStatus(tableName, currentTime,status,customsCodeList);
        return count != null ? count : 0;
    }
}
