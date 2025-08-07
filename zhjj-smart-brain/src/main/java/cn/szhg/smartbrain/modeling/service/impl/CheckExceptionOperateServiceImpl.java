package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.szhg.smartbrain.modeling.dto.inspect.CheckExceptionOperateRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.enums.ParamsType;
import cn.szhg.smartbrain.modeling.entity.inspect.CheckExceptionOperateEntity;
import cn.szhg.smartbrain.modeling.entity.utils.ActiveListByCodeUtils;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.CheckExceptionOperateMapper;
import cn.szhg.smartbrain.modeling.service.CheckExceptionOperateService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.inspect.CheckExceptionOperateVo;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Service
@Slf4j
@RequiredArgsConstructor

public class CheckExceptionOperateServiceImpl implements CheckExceptionOperateService {

    private final CheckExceptionOperateMapper checkExceptionOperateMapper;
    private final ActiveListByCodeUtils activeListByCodeUtils;


    @Override
    public Page<CheckExceptionOperateVo> queryCheckExceptionOperate(Page<CheckExceptionOperateRequestDto> page, CheckExceptionOperateRequestDto checkExceptionOperateRequestDto) {
        List<String> customsCodeList = activeListByCodeUtils.getCustomsAuth();
        List<String> activeList = activeListByCodeUtils.getActiveListByCode(checkExceptionOperateRequestDto.getActive());
        if (CollUtil.isNotEmpty(activeList)){
            return checkExceptionOperateMapper.queryCheckExceptionOperateOther(page,checkExceptionOperateRequestDto,activeList,customsCodeList);
        }else {
            return checkExceptionOperateMapper.queryCheckExceptionOperate(page, checkExceptionOperateRequestDto,customsCodeList);
        }
    }

    @Override
    public DataTopVo getCheckExceptionOperateTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(checkExceptionOperateMapper.selectCount(
                    new LambdaQueryWrapper<CheckExceptionOperateEntity>()
                            .eq(CheckExceptionOperateEntity::getActive, 1)
            ));
            dataTopVoNew.setCustomsNum(checkExceptionOperateMapper.selectCustomsNum());
            
            dataTopVoNew.setPersonNum(checkExceptionOperateMapper.selectCount(null));

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createExceptionEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        CheckExceptionOperateEntity checkExceptionOperateEntity = checkExceptionOperateMapper.selectById(problemId);

        AllCluesEntity allCluesEntityNew = new AllCluesEntity(checkExceptionOperateEntity.getCustomsCode(),checkExceptionOperateEntity.getActive(),modelCode, problemId, operateReason, handleTime, handlePerson);

        allCluesEntityNew.setEntityName(checkExceptionOperateEntity.getEnterpriseName());
        allCluesEntityNew.setEntityType(ParamsType.INSPECT_ENTERPRISES.getCode());
        allCluesEntityNew.setAscription(checkExceptionOperateEntity.getHandlePersonNo()+ " "+ checkExceptionOperateEntity.getHandleName());
        allCluesEntityNew.setStartTime(checkExceptionOperateEntity.getBeginJobTime().toString());
        allCluesEntityNew.setEndTime(checkExceptionOperateEntity.getFinishJobTime().toString());
        return allCluesEntityNew;
    }
}
