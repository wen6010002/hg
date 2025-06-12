package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.lang.UUID;
import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.check.ModifyDistributionFocusRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.check.ModifyDistributionFocusEntity;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.entity.utils.EntityTypeMapperUtils;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.ModifyDistributionFocusMapper;
import cn.szhg.smartbrain.modeling.service.ModifyDistributionFocusService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.ModifyDistributionFocusVo;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;



@Service
@Slf4j
public class ModifyDistributionFocusServiceImpl implements ModifyDistributionFocusService {

    @Autowired
    private ModifyDistributionFocusMapper modifyDistributionFocusMapper;

    @Autowired
    private CheckFacadeService checkFacadeService;


    @Override
    public Page<ModifyDistributionFocusVo> queryModifyDistributionFocus(Page<ModifyDistributionFocusRequestDto> page, ModifyDistributionFocusRequestDto modifyDistributionFocusRequestDto) {
        if (modifyDistributionFocusRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return modifyDistributionFocusMapper.selectModifyDistributionFocusOther(page,modifyDistributionFocusRequestDto,activeList);
        } else if (modifyDistributionFocusRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return modifyDistributionFocusMapper.selectModifyDistributionFocusOther(page,modifyDistributionFocusRequestDto,activeList);
        }else {
            return modifyDistributionFocusMapper.selectModifyDistributionFocus(page,modifyDistributionFocusRequestDto);
        }
    }

    @Override
    public DataTopVo getModifyDistributionFocusTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(modifyDistributionFocusMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(modifyDistributionFocusMapper.selectCustomsNum());
            dataTopVoNew.setPersonNum( checkFacadeService.selectPersonName());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createModifyEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {

        AllCluesEntity allCluesEntityNew = new AllCluesEntity();

        ModifyDistributionFocusEntity modifyDistributionFocusEntity = modifyDistributionFocusMapper.selectById(problemId);
        allCluesEntityNew.setClueId(modifyDistributionFocusEntity.getId());
        allCluesEntityNew.setIEFlag(modifyDistributionFocusEntity.getIEFlag());
        allCluesEntityNew.setStatus(modifyDistributionFocusEntity.getActive());
        allCluesEntityNew.setEntityName(modifyDistributionFocusEntity.getRegulatoryObjectName());
        allCluesEntityNew.setEntityType(modifyDistributionFocusEntity.getRegulatoryObjectType());
        allCluesEntityNew.setModelCode(modelCode);
        allCluesEntityNew.setCustomCode(modifyDistributionFocusEntity.getCustomsCode());
        allCluesEntityNew.setAscription(modifyDistributionFocusEntity.getSupervisoryObjectName());
        allCluesEntityNew.setStartTime(modifyDistributionFocusEntity.getStartTime());
        allCluesEntityNew.setEndTime(modifyDistributionFocusEntity.getEndTime());
        allCluesEntityNew.setRemark(operateReason);
        allCluesEntityNew.setId(UUID.randomUUID().toString().replace("-", ""));
        allCluesEntityNew.setCreateBy(handlePerson);
        allCluesEntityNew.setCreateTime(handleTime);

        return allCluesEntityNew;
    }

    @Override
    public List<CheckDetailResponseVo> queryModifyDistributionFocusDetail(CheckDetailRequestDto checkDetailRequestDto) {
        checkDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(checkDetailRequestDto.getEntityType()));
        return checkFacadeService.selectModifyDistributionFocusDetail(checkDetailRequestDto);
    }
}
