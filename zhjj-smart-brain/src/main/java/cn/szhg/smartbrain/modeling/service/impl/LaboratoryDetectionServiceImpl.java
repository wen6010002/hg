package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.szhg.api.customsbusiness.domain.entity.HeadManifestExam;
import cn.szhg.api.customsbusiness.domain.entity.convertor.CheckDetailConvertor;
import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.politics.LaboratoryDetectionRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.enums.ParamsType;
import cn.szhg.smartbrain.modeling.entity.politics.LaboratoryDetectionEntity;
import cn.szhg.smartbrain.modeling.entity.utils.ActiveListByCodeUtils;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.LaboratoryDetectionMapper;
import cn.szhg.smartbrain.modeling.service.LaboratoryDetectionService;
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
    private final ActiveListByCodeUtils activeListByCodeUtils;



    @Override
    public Page<LaboratoryDetectionVo> queryLaboratoryDetection(Page<LaboratoryDetectionRequestDto> page, LaboratoryDetectionRequestDto laboratoryDetectionRequestDto) {
        List<String> customsCodeList = activeListByCodeUtils.getCustomsAuth();
        List<String> activeList = activeListByCodeUtils.getActiveListByCode(laboratoryDetectionRequestDto.getActive());
        if (CollUtil.isNotEmpty(activeList)){
            return laboratoryDetectionMapper.queryLaboratoryDetectionOther(page,laboratoryDetectionRequestDto,activeList,customsCodeList);
        }else {
            return laboratoryDetectionMapper.queryLaboratoryDetection(page, laboratoryDetectionRequestDto,customsCodeList);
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
            
            dataTopVoNew.setPersonNum(laboratoryDetectionMapper.selectCount(null));

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createLabDeteEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        LaboratoryDetectionEntity laboratoryDetectionEntity = laboratoryDetectionMapper.selectById(problemId);

        AllCluesEntity allCluesEntityNew = new AllCluesEntity(laboratoryDetectionEntity.getCustomsCode(),laboratoryDetectionEntity.getActive(),modelCode, problemId, operateReason, handleTime, handlePerson);

        allCluesEntityNew.setIEFlag(laboratoryDetectionEntity.getIEFlag());
        allCluesEntityNew.setEntityName(laboratoryDetectionEntity.getEntryId());
        allCluesEntityNew.setEntityType(ParamsType.CUSTOMS_DECLARATION_NUMBER.getCode());
        allCluesEntityNew.setAscription(laboratoryDetectionEntity.getInspectDeptName());
        allCluesEntityNew.setStartTime(laboratoryDetectionEntity.getDDate());

        return allCluesEntityNew;
    }

    @Override
    public CheckDetailResponseVo queryLaboratoryDetectionDetail(CheckDetailRequestDto checkDetailRequestDto) {
        HeadManifestExam headManifestExams = checkFacadeService.selectPoliticsCheckFocusDetail(checkDetailRequestDto).getData();
        return CheckDetailConvertor.INSTANCE.mapCheckDetailToVo(headManifestExams);
    }
}
