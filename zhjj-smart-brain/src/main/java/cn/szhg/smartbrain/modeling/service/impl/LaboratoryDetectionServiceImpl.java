package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.lang.UUID;
import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.politics.LaboratoryDetectionRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.politics.LaboratoryDetectionEntity;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.LaboratoryDetectionMapper;
import cn.szhg.smartbrain.modeling.service.LaboratoryDetectionService;
import cn.szhg.smartbrain.modeling.service.ModelPublicService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.politics.LaboratoryDetectionVo;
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
public class LaboratoryDetectionServiceImpl implements LaboratoryDetectionService {

    private final LaboratoryDetectionMapper laboratoryDetectionMapper;
    private final CheckFacadeService checkFacadeService;
    private final ModelPublicService modelPublicService;


    @Override
    public Page<LaboratoryDetectionVo> queryLaboratoryDetection(Page<LaboratoryDetectionRequestDto> page, LaboratoryDetectionRequestDto laboratoryDetectionRequestDto) {
        List<String> activeList = modelPublicService.getActiveListByCode(laboratoryDetectionRequestDto.getActive());
        if (CollUtil.isNotEmpty(activeList)){
            return laboratoryDetectionMapper.queryLaboratoryDetectionOther(page,laboratoryDetectionRequestDto,activeList);
        }else {
            return laboratoryDetectionMapper.queryLaboratoryDetection(page, laboratoryDetectionRequestDto);
        }
    }

    @Override
    public DataTopVo getLaboratoryDetectionTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(laboratoryDetectionMapper.selectCount(
                    new LambdaQueryWrapper<LaboratoryDetectionEntity>()
                            .eq(LaboratoryDetectionEntity::getActive, 1)
            ));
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
