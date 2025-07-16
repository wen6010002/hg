package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.lang.UUID;
import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.check.TerritorialTimeRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.check.TerritorialTimeEntity;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.TerritorialTimeMapper;
import cn.szhg.smartbrain.modeling.service.ModelPublicService;
import cn.szhg.smartbrain.modeling.service.TerritorialTimeService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.TerritorialTimeVo;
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
public class TerritorialTimeServiceImpl implements TerritorialTimeService {

    private final TerritorialTimeMapper territorialTimeMapper;
    private final CheckFacadeService checkFacadeService;
    private final ModelPublicService modelPublicService;


    @Override
    public Page<TerritorialTimeVo> queryTerritorialTime(Page<TerritorialTimeRequestDto> page, TerritorialTimeRequestDto territorialTimeRequestDto) {
        List<String> activeList = modelPublicService.getActiveListByCode(territorialTimeRequestDto.getActive());
        if (CollUtil.isNotEmpty(activeList)){
            return territorialTimeMapper.queryTerritorialTimeOther(page,territorialTimeRequestDto,activeList);
        }else {
            return territorialTimeMapper.queryTerritorialTime(page, territorialTimeRequestDto);
        }
    }

    @Override
    public DataTopVo getTerritorialTimeTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(territorialTimeMapper.selectCount(
                    new LambdaQueryWrapper<TerritorialTimeEntity>()
                            .eq(TerritorialTimeEntity::getActive, 1)
            ));
            dataTopVoNew.setCustomsNum(territorialTimeMapper.selectCustomsNum());
            
            dataTopVoNew.setPersonNum(territorialTimeMapper.selectPersonNum());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createTerritorEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        AllCluesEntity allCluesEntityNew = new AllCluesEntity();

        TerritorialTimeEntity territorialTimeEntity = territorialTimeMapper.selectById(problemId);
        allCluesEntityNew.setClueId(territorialTimeEntity.getId());
        allCluesEntityNew.setIEFlag(territorialTimeEntity.getIEFlag());
        allCluesEntityNew.setStatus(territorialTimeEntity.getActive());
        allCluesEntityNew.setEntityName(territorialTimeEntity.getRecordNo());
        allCluesEntityNew.setEntityType("查验任务单号");
        allCluesEntityNew.setModelCode(modelCode);
        allCluesEntityNew.setCustomCode(territorialTimeEntity.getCustomsCode());
        allCluesEntityNew.setAscription(territorialTimeEntity.getAssignPersonCode() + " " + territorialTimeEntity.getAssignPersonName());
        allCluesEntityNew.setStartTime(territorialTimeEntity.getManChkTimeEnd().toString());
        allCluesEntityNew.setEndTime(territorialTimeEntity.getMaxCompleteOn().toString());
        allCluesEntityNew.setRemark(operateReason);
        allCluesEntityNew.setId(UUID.randomUUID().toString().replace("-", ""));
        allCluesEntityNew.setCreateBy(handlePerson);

        allCluesEntityNew.setCreateTime(handleTime);

        return allCluesEntityNew;
    }

    @Override
    public List<CheckDetailResponseVo> queryTerritorialTimeDetail(CheckDetailRequestDto checkDetailRequestDto) {
        return checkFacadeService.selectTerritorialTimeDetail(checkDetailRequestDto);
    }
}
