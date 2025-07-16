package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.smartbrain.modeling.dto.integrated.PassValidityRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.integrated.PassValidityEntity;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.PassValidityMapper;
import cn.szhg.smartbrain.modeling.service.ModelPublicService;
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
import java.util.UUID;


@Service
@Slf4j
@RequiredArgsConstructor
public class PassValidityServiceImpl implements PassValidityService {

    private final PassValidityMapper passValidityMapper;
    private final CheckFacadeService checkFacadeService;
    private final ModelPublicService modelPublicService;

    @Override
    public Page<PassValidityVo> queryPassValidity(Page<PassValidityRequestDto> page, PassValidityRequestDto passValidityRequestDto) {
        List<String> activeList = modelPublicService.getActiveListByCode(passValidityRequestDto.getActive());
        if (CollUtil.isNotEmpty(activeList)){
            return passValidityMapper.selectPassValidityOther(page,passValidityRequestDto,activeList);
        }else {
            return passValidityMapper.selectPassValidity(page,passValidityRequestDto);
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
            dataTopVoNew.setPersonNum( checkFacadeService.selectPersonName());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createPaAnaEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        AllCluesEntity allCluesEntityNew = new AllCluesEntity();

        PassValidityEntity passValidityEntity = passValidityMapper.selectById(problemId);
        allCluesEntityNew.setClueId(passValidityEntity.getId());
        allCluesEntityNew.setIEFlag(" ");
        allCluesEntityNew.setStatus(passValidityEntity.getActive());
        allCluesEntityNew.setEntityName(passValidityEntity.getEfficiencyType());
        allCluesEntityNew.setEntityType("时效描述");
        allCluesEntityNew.setModelCode(modelCode);
        allCluesEntityNew.setCustomCode(passValidityEntity.getCustomsCode());
        allCluesEntityNew.setAscription(" ");
        allCluesEntityNew.setStartTime(passValidityEntity.getStartTime());
        allCluesEntityNew.setEndTime(passValidityEntity.getEndTime());
        allCluesEntityNew.setRemark(operateReason);
        allCluesEntityNew.setId(UUID.randomUUID().toString().replace("-", ""));
        allCluesEntityNew.setCreateBy(handlePerson);
        allCluesEntityNew.setCreateTime(handleTime);

        return allCluesEntityNew;
    }

}
