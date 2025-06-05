package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.lang.UUID;
import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.check.HitNotCheckRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.check.HitNotCheckEntity;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.HitNotCheckMapper;
import cn.szhg.smartbrain.modeling.service.HitNotCheckService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.HitNotCheckVo;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;



@Service
@Slf4j
public class HitNotCheckServiceImpl implements HitNotCheckService {

    @Autowired
    private HitNotCheckMapper hitNotCheckMapper;
    @Autowired
    private CheckFacadeService checkFacadeService;



    @Override
    public Page<HitNotCheckVo> queryHitNotCheck(Page<HitNotCheckRequestDto> page, HitNotCheckRequestDto hitNotCheckRequestDto) {
        if (hitNotCheckRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return hitNotCheckMapper.queryHitNotCheckOther(page,hitNotCheckRequestDto,activeList);
        } else if (hitNotCheckRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return hitNotCheckMapper.queryHitNotCheckOther(page,hitNotCheckRequestDto,activeList);
        }else {
            return hitNotCheckMapper.queryHitNotCheck(page, hitNotCheckRequestDto);
        }
    }

    @Override
    public DataTopVo getHitNotCheckTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(hitNotCheckMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(hitNotCheckMapper.selectCustomsNum());
            dataTopVoNew.setPersonNum( checkFacadeService.selectPersonName());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createHitEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime,String handlePerson) {

        AllCluesEntity allCluesEntityNew = new AllCluesEntity();

        HitNotCheckEntity hitNotCheckEntity = hitNotCheckMapper.selectById(problemId);
        allCluesEntityNew.setClueId(hitNotCheckEntity.getId());
        allCluesEntityNew.setIEFlag(hitNotCheckEntity.getIEFlag());
        allCluesEntityNew.setStatus(hitNotCheckEntity.getActive());
        allCluesEntityNew.setEntityName(hitNotCheckEntity.getInspectionRecordNo());
        allCluesEntityNew.setEntityType("查验任务单号");
        allCluesEntityNew.setModelCode(modelCode);
        allCluesEntityNew.setCustomCode(hitNotCheckEntity.getCustomsCode());
        allCluesEntityNew.setAscription(" ");
        allCluesEntityNew.setStartTime(" ");
        allCluesEntityNew.setEndTime(" ");
        allCluesEntityNew.setRemark(operateReason);
        allCluesEntityNew.setId(UUID.randomUUID().toString().replace("-", ""));
        allCluesEntityNew.setCreateBy(handlePerson);

        allCluesEntityNew.setCreateTime(handleTime);

        return allCluesEntityNew;
    }

    @Override
    public List<CheckDetailResponseVo> queryHitNotCheckDetail(CheckDetailRequestDto checkDetailRequestDto) {
        return checkFacadeService.selectHitNotCheckDetail(checkDetailRequestDto);
    }
}
