package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.lang.UUID;
import cn.szhg.api.customsbusiness.dto.cross.CrossDetailRequestDto;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.api.customsbusiness.service.CrossFacadeService;
import cn.szhg.api.customsbusiness.vo.cross.CrossDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.cross.CrossBorderFocusRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.cross.CrossBorderFocusEntity;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.entity.utils.EntityTypeMapperUtils;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.CrossBorderFocusMapper;
import cn.szhg.smartbrain.modeling.service.CrossBorderFocusService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.cross.CrossBorderFocusVo;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Service
@Slf4j
public class CrossBorderFocusServiceImpl implements CrossBorderFocusService {

    @Autowired
    private CrossBorderFocusMapper crossBorderFocusMapper;
    @Autowired
    private CheckFacadeService checkFacadeService;
    @Autowired
    private CrossFacadeService crossFacadeService;

    @Override
    public Page<CrossBorderFocusVo> queryCrossBorderFocus(Page<CrossBorderFocusRequestDto> page, CrossBorderFocusRequestDto CrossBorderFocusRequestDto) {
        if (CrossBorderFocusRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return crossBorderFocusMapper.selectCrossBorderFocusOther(page,CrossBorderFocusRequestDto,activeList);
        } else if (CrossBorderFocusRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return crossBorderFocusMapper.selectCrossBorderFocusOther(page,CrossBorderFocusRequestDto,activeList);
        }else {
            return crossBorderFocusMapper.selectCrossBorderFocus(page,CrossBorderFocusRequestDto);
        }
    }

    @Override
    public DataTopVo getCrossBorderFocusTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(crossBorderFocusMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(crossBorderFocusMapper.selectCustomsNum());
            dataTopVoNew.setPersonNum( checkFacadeService.selectPersonName());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createBorderEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        AllCluesEntity allCluesEntityNew = new AllCluesEntity();

        CrossBorderFocusEntity crossBorderFocusEntity = crossBorderFocusMapper.selectById(problemId);
        allCluesEntityNew.setClueId(crossBorderFocusEntity.getId());
        allCluesEntityNew.setIEFlag(crossBorderFocusEntity.getIEFlag());
        allCluesEntityNew.setStatus(crossBorderFocusEntity.getActive());
        allCluesEntityNew.setEntityName(crossBorderFocusEntity.getRegulatoryObjectName());
        allCluesEntityNew.setEntityType(crossBorderFocusEntity.getRegulatoryObjectType());
        allCluesEntityNew.setModelCode(modelCode);
        allCluesEntityNew.setCustomCode(crossBorderFocusEntity.getCustomsCode());
        allCluesEntityNew.setAscription(crossBorderFocusEntity.getSupervisoryObjectName());
        allCluesEntityNew.setStartTime(crossBorderFocusEntity.getStartTime());
        allCluesEntityNew.setEndTime(crossBorderFocusEntity.getEndTime());
        allCluesEntityNew.setRemark(operateReason);
        allCluesEntityNew.setId(UUID.randomUUID().toString().replace("-", ""));
        allCluesEntityNew.setCreateBy(handlePerson);

        allCluesEntityNew.setCreateTime(handleTime);

        return allCluesEntityNew;
    }

    @Override
    public List<CrossDetailResponseVo> queryCrossBorderFocusDetail(CrossDetailRequestDto crossDetailRequestDto) {
        crossDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(crossDetailRequestDto.getEntityType()));
        return crossFacadeService.selectCrossFocusDetail(crossDetailRequestDto);
    }

}
