package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.lang.UUID;
import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.politics.LaboratoryDetectionRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.entity.politics.LaboratoryDetectionEntity;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.LaboratoryDetectionMapper;
import cn.szhg.smartbrain.modeling.service.LaboratoryDetectionService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.politics.LaboratoryDetectionVo;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Service
@Slf4j
public class LaboratoryDetectionServiceImpl implements LaboratoryDetectionService {

    @Autowired
    private LaboratoryDetectionMapper laboratoryDetectionMapper;

    @Autowired
    private CheckFacadeService checkFacadeService;

    @Override
    public Page<LaboratoryDetectionVo> queryLaboratoryDetection(Page<LaboratoryDetectionRequestDto> page, LaboratoryDetectionRequestDto LaboratoryDetectionRequestDto) {
        if (LaboratoryDetectionRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return laboratoryDetectionMapper.queryLaboratoryDetectionOther(page,LaboratoryDetectionRequestDto,activeList);
        } else if (LaboratoryDetectionRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return laboratoryDetectionMapper.queryLaboratoryDetectionOther(page,LaboratoryDetectionRequestDto,activeList);
        }else {
            return laboratoryDetectionMapper.queryLaboratoryDetection(page, LaboratoryDetectionRequestDto);
        }
    }

    @Override
    public DataTopVo getLaboratoryDetectionTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(laboratoryDetectionMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(laboratoryDetectionMapper.selectCustomsNum());
            
            dataTopVoNew.setPersonNum(laboratoryDetectionMapper.selectPersonNum());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createLabDeteEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        AllCluesEntity allCluesEntityNew = new AllCluesEntity();

        LaboratoryDetectionEntity laboratoryDetectionEntity = laboratoryDetectionMapper.selectById(problemId);
        allCluesEntityNew.setClueId(laboratoryDetectionEntity.getId());
        allCluesEntityNew.setIEFlag(laboratoryDetectionEntity.getIEFlag());
        allCluesEntityNew.setStatus(laboratoryDetectionEntity.getActive());
        allCluesEntityNew.setEntityName(laboratoryDetectionEntity.getEntryId());
        allCluesEntityNew.setEntityType("报关单号");
        allCluesEntityNew.setModelCode(modelCode);
        allCluesEntityNew.setCustomCode(laboratoryDetectionEntity.getCustomsCode());
        allCluesEntityNew.setAscription(laboratoryDetectionEntity.getInspectDeptName());
        allCluesEntityNew.setStartTime(laboratoryDetectionEntity.getDDate());
        allCluesEntityNew.setEndTime(" ");
        allCluesEntityNew.setRemark(operateReason);
        allCluesEntityNew.setId(UUID.randomUUID().toString().replace("-", ""));
        allCluesEntityNew.setCreateBy(handlePerson);

        allCluesEntityNew.setCreateTime(handleTime);

        return allCluesEntityNew;
    }

    @Override
    public CheckDetailResponseVo queryLaboratoryDetectionDetail(CheckDetailRequestDto checkDetailRequestDto) {
        return checkFacadeService.selectPoliticsCheckFocusDetail(checkDetailRequestDto);
    }
}
