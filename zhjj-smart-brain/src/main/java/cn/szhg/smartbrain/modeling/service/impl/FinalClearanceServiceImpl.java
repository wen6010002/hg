package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.lang.UUID;
import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.check.FinalClearanceRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.check.FinalClearanceEntity;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.FinalClearanceMapper;
import cn.szhg.smartbrain.modeling.service.FinalClearanceService;
import cn.szhg.smartbrain.modeling.service.ModelPublicService;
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
    private final ModelPublicService modelPublicService;

    @Override
    public Page<FinalClearanceVo> queryFinalClearance(Page<FinalClearanceRequestDto> page, FinalClearanceRequestDto finalClearanceRequestDto) {
        List<String> activeList = modelPublicService.getActiveListByCode(finalClearanceRequestDto.getActive());
        if (CollUtil.isNotEmpty(activeList)){
            return finalClearanceMapper.queryFinalClearanceOther(page,finalClearanceRequestDto,activeList);
        }else {
            return finalClearanceMapper.queryFinalClearance(page, finalClearanceRequestDto);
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
        AllCluesEntity allCluesEntityNew = new AllCluesEntity();

        FinalClearanceEntity finalClearanceEntity = finalClearanceMapper.selectById(problemId);
        allCluesEntityNew.setClueId(finalClearanceEntity.getId());
        allCluesEntityNew.setIEFlag(finalClearanceEntity.getIEFlag());
        allCluesEntityNew.setStatus(finalClearanceEntity.getActive());
        allCluesEntityNew.setEntityName(finalClearanceEntity.getEntryId());
        allCluesEntityNew.setEntityType("报关单号");
        allCluesEntityNew.setModelCode(modelCode);
        allCluesEntityNew.setCustomCode(finalClearanceEntity.getCustomsCode());
        allCluesEntityNew.setAscription(finalClearanceEntity.getAssignPerson());
        allCluesEntityNew.setStartTime(finalClearanceEntity.getReleaseTime().toString());
        allCluesEntityNew.setEndTime(finalClearanceEntity.getCompleteOn().toString());
        allCluesEntityNew.setRemark(operateReason);
        allCluesEntityNew.setId(UUID.randomUUID().toString().replace("-", ""));
        allCluesEntityNew.setCreateBy(handlePerson);

        allCluesEntityNew.setCreateTime(handleTime);

        return allCluesEntityNew;
    }

    @Override
    public List<CheckDetailResponseVo> queryFinalClearanceDetail(CheckDetailRequestDto checkDetailRequestDto) {
        return checkFacadeService.selectFinalClearanceDetail(checkDetailRequestDto);
    }
}
