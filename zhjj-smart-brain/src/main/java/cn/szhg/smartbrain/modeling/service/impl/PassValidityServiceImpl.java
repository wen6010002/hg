package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.smartbrain.modeling.dto.integrated.PassValidityRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.enums.ParamsType;
import cn.szhg.smartbrain.modeling.entity.integrated.PassValidityEntity;
import cn.szhg.smartbrain.modeling.entity.utils.ActiveListByCodeUtils;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.PassValidityMapper;
import cn.szhg.smartbrain.modeling.service.PassValidityService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.integrated.PassValidityVo;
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
public class PassValidityServiceImpl implements PassValidityService {

    private final PassValidityMapper passValidityMapper;
    private final CheckFacadeService checkFacadeService;
    private final ActiveListByCodeUtils activeListByCodeUtils;


    @Override
    public Page<PassValidityVo> queryPassValidity(Page<PassValidityRequestDto> page, PassValidityRequestDto passValidityRequestDto) {
        List<String> customsCodeList = activeListByCodeUtils.getCustomsAuth();
        List<String> activeList = activeListByCodeUtils.getActiveListByCode(passValidityRequestDto.getActive());
        if (CollUtil.isNotEmpty(activeList)){
            return passValidityMapper.selectPassValidityOther(page,passValidityRequestDto,activeList,customsCodeList);
        }else {
            return passValidityMapper.selectPassValidity(page,passValidityRequestDto,customsCodeList);
        }
    }

    @Override
    public DataTopVo getPassValidityTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(passValidityMapper.selectCount(
                    new LambdaQueryWrapper<PassValidityEntity>()
                            .eq(PassValidityEntity::getActive, 1)
            ));
            dataTopVoNew.setCustomsNum(passValidityMapper.selectCustomsNum());
            dataTopVoNew.setPersonNum( checkFacadeService.selectPersonName().getData());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createPaAnaEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        PassValidityEntity passValidityEntity = passValidityMapper.selectById(problemId);

        AllCluesEntity allCluesEntityNew = new AllCluesEntity(passValidityEntity.getCustomsCode(),passValidityEntity.getActive(),modelCode, problemId, operateReason, handleTime, handlePerson);

        allCluesEntityNew.setStatus(passValidityEntity.getActive());
        allCluesEntityNew.setEntityName(passValidityEntity.getEfficiencyType());
        allCluesEntityNew.setEntityType(ParamsType.TIME_DESCRIPTION.getCode());
        allCluesEntityNew.setStartTime(passValidityEntity.getStartTime());
        allCluesEntityNew.setEndTime(passValidityEntity.getEndTime());

        return allCluesEntityNew;
    }

}
