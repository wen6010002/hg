package cn.szhg.smartbrain.modeling.service.impl;

import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.smartbrain.modeling.dto.integrated.PassValidityRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.entity.integrated.PassValidityEntity;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.PassValidityMapper;
import cn.szhg.smartbrain.modeling.service.PassValidityService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.integrated.PassValidityVo;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;


@Service
@Slf4j
public class PassValidityServiceImpl implements PassValidityService {

    @Autowired
    private PassValidityMapper passValidityMapper;
    @Autowired
    private CheckFacadeService checkFacadeService;

    @Override
    public Page<PassValidityVo> queryPassValidity(Page<PassValidityRequestDto> page, PassValidityRequestDto PassValidityRequestDto) {
        if (PassValidityRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return passValidityMapper.selectPassValidityOther(page,PassValidityRequestDto,activeList);
        } else if (PassValidityRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return passValidityMapper.selectPassValidityOther(page,PassValidityRequestDto,activeList);
        }else {
            return passValidityMapper.selectPassValidity(page,PassValidityRequestDto);
        }
    }

    @Override
    public DataTopVo getPassValidityTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(passValidityMapper.selectHandleNum());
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

        QueryWrapper<PassValidityEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", problemId);
        PassValidityEntity passValidityEntity = passValidityMapper.selectOne(queryWrapper);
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
