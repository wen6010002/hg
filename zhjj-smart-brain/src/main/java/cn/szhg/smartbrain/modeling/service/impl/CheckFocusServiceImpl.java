package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.lang.UUID;
import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.check.CheckFocusRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.check.CheckFocusEntity;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.entity.utils.EntityTypeMapperUtils;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.CheckFocusMapper;
import cn.szhg.smartbrain.modeling.service.CheckFocusService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.CheckFocusVo;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Service
@Slf4j
public class CheckFocusServiceImpl implements CheckFocusService {

    @Autowired
    private CheckFocusMapper checkFocusMapper;

    @Autowired
    private CheckFacadeService checkFacadeService;

    @Override
    public Page<CheckFocusVo> queryCheckFocus(Page<CheckFocusRequestDto> page, CheckFocusRequestDto checkFocusRequestDto) {
        if (checkFocusRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return checkFocusMapper.selectCheckFocusOther(page,checkFocusRequestDto,activeList);
        } else if (checkFocusRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return checkFocusMapper.selectCheckFocusOther(page,checkFocusRequestDto,activeList);
        }else {
            return checkFocusMapper.selectCheckFocus(page,checkFocusRequestDto);
        }
    }

    @Override
    public DataTopVo getCheckFocusTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(checkFocusMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(checkFocusMapper.selectCustomsNum());
            dataTopVoNew.setPersonNum( checkFacadeService.selectPersonName());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createCheckEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime,String handlePerson) {
        AllCluesEntity allCluesEntityNew = new AllCluesEntity();

        CheckFocusEntity checkFocusEntity = checkFocusMapper.selectById(problemId);
        allCluesEntityNew.setClueId(checkFocusEntity.getId());
        allCluesEntityNew.setIEFlag(checkFocusEntity.getIEFlag());
        allCluesEntityNew.setStatus(checkFocusEntity.getActive());
        allCluesEntityNew.setEntityName(checkFocusEntity.getRegulatoryObjectName());
        allCluesEntityNew.setEntityType(checkFocusEntity.getRegulatoryObjectType());
        allCluesEntityNew.setModelCode(modelCode);
        allCluesEntityNew.setCustomCode(checkFocusEntity.getCustomsCode());
        allCluesEntityNew.setAscription(checkFocusEntity.getSupervisoryObjectName());
        allCluesEntityNew.setStartTime(checkFocusEntity.getStartTime());
        allCluesEntityNew.setEndTime(checkFocusEntity.getEndTime());
        allCluesEntityNew.setRemark(operateReason);
        allCluesEntityNew.setId(UUID.randomUUID().toString().replace("-", ""));
        allCluesEntityNew.setCreateBy(handlePerson);

        allCluesEntityNew.setCreateTime(handleTime);

        return allCluesEntityNew;
    }

    @Override
    public List<CheckDetailResponseVo> queryCheckFocusDetail(CheckDetailRequestDto checkDetailRequestDto) {
        checkDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(checkDetailRequestDto.getEntityType()));
        return checkFacadeService.selectCheckFocusDetail(checkDetailRequestDto);
    }

}
