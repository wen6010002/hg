package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.szhg.api.customsbusiness.domain.entity.HeadManifestExam;
import cn.szhg.api.customsbusiness.domain.entity.convertor.CheckDetailConvertor;
import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.check.FinalClearanceRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.check.FinalClearanceEntity;
import cn.szhg.smartbrain.modeling.entity.enums.ParamsType;
import cn.szhg.smartbrain.modeling.entity.utils.ActiveListByCodeUtils;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.FinalClearanceMapper;
import cn.szhg.smartbrain.modeling.service.FinalClearanceService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.FinalClearanceVo;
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
public class FinalClearanceServiceImpl implements FinalClearanceService {

    private final FinalClearanceMapper finalClearanceMapper;
    private final CheckFacadeService checkFacadeService;
    private final ActiveListByCodeUtils activeListByCodeUtils;


    @Override
    public Page<FinalClearanceVo> queryFinalClearance(Page<FinalClearanceRequestDto> page, FinalClearanceRequestDto finalClearanceRequestDto) {
        List<String> customsCodeList = activeListByCodeUtils.getCustomsAuth();
        List<String> activeList = activeListByCodeUtils.getActiveListByCode(finalClearanceRequestDto.getActive());
        if (CollUtil.isNotEmpty(activeList)){
            return finalClearanceMapper.queryFinalClearanceOther(page,finalClearanceRequestDto,activeList,customsCodeList);
        }else {
            return finalClearanceMapper.queryFinalClearance(page, finalClearanceRequestDto,customsCodeList);
        }
    }

    @Override
    public DataTopVo getFinalClearanceTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(finalClearanceMapper.selectCount(
                    new LambdaQueryWrapper<FinalClearanceEntity>()
                            .eq(FinalClearanceEntity::getActive, 1)
            ));
            dataTopVoNew.setCustomsNum(finalClearanceMapper.selectCustomsNum());
            
            dataTopVoNew.setPersonNum(finalClearanceMapper.selectPersonNum());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createFinalEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        FinalClearanceEntity finalClearanceEntity = finalClearanceMapper.selectById(problemId);

        AllCluesEntity allCluesEntityNew = new AllCluesEntity(finalClearanceEntity.getCustomsCode(),finalClearanceEntity.getActive(),modelCode, problemId, operateReason, handleTime, handlePerson);

        allCluesEntityNew.setIEFlag(finalClearanceEntity.getIEFlag());
        allCluesEntityNew.setEntityName(finalClearanceEntity.getEntryId());
        allCluesEntityNew.setEntityType(ParamsType.CUSTOMS_DECLARATION_NUMBER.getCode());
        allCluesEntityNew.setAscription(finalClearanceEntity.getAssignPerson());
        allCluesEntityNew.setStartTime(finalClearanceEntity.getReleaseTime().toString());
        allCluesEntityNew.setEndTime(finalClearanceEntity.getCompleteOn().toString());

        return allCluesEntityNew;
    }

    @Override
    public List<CheckDetailResponseVo> queryFinalClearanceDetail(CheckDetailRequestDto checkDetailRequestDto) {
        List<HeadManifestExam> headManifestExams = checkFacadeService.selectFinalClearanceDetail(checkDetailRequestDto).getDatas();
        return CheckDetailConvertor.INSTANCE.mapCheckDetailToVo(headManifestExams);
    }
}
