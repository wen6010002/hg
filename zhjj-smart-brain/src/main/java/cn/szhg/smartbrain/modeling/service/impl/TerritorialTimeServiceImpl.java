package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.lang.UUID;
import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.check.TerritorialTimeRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.check.TerritorialTimeEntity;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.TerritorialTimeMapper;
import cn.szhg.smartbrain.modeling.service.TerritorialTimeService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.TerritorialTimeVo;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;



@Service
@Slf4j
public class TerritorialTimeServiceImpl implements TerritorialTimeService {

    @Autowired
    private TerritorialTimeMapper TerritorialTimeMapper;
    @Autowired
    private CheckFacadeService checkFacadeService;

    @Override
    public Page<TerritorialTimeVo> queryTerritorialTime(Page<TerritorialTimeRequestDto> page, TerritorialTimeRequestDto TerritorialTimeRequestDto) {
        if (TerritorialTimeRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return TerritorialTimeMapper.queryTerritorialTimeOther(page,TerritorialTimeRequestDto,activeList);
        } else if (TerritorialTimeRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return TerritorialTimeMapper.queryTerritorialTimeOther(page,TerritorialTimeRequestDto,activeList);
        }else {
            return TerritorialTimeMapper.queryTerritorialTime(page, TerritorialTimeRequestDto);
        }
    }

    @Override
    public DataTopVo getTerritorialTimeTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(TerritorialTimeMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(TerritorialTimeMapper.selectCustomsNum());
            
            dataTopVoNew.setPersonNum(TerritorialTimeMapper.selectPersonNum());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createTerritorEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        AllCluesEntity allCluesEntityNew = new AllCluesEntity();

        TerritorialTimeEntity territorialTimeEntity = TerritorialTimeMapper.selectById(problemId);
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
