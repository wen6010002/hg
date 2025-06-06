package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.lang.UUID;
import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.check.ControlDeleteOrderRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.check.ControlDeleteOrderEntity;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.ControlDeleteOrderMapper;
import cn.szhg.smartbrain.modeling.service.ControlDeleteOrderService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.ControlDeleteOrderDetailVo;
import cn.szhg.smartbrain.modeling.vo.check.ControlDeleteOrderVo;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;



@Service
@Slf4j
public class ControlDeleteOrderServiceImpl implements ControlDeleteOrderService {

    @Autowired
    private ControlDeleteOrderMapper controlDeleteOrderMapper;

    @Autowired
    private CheckFacadeService checkFacadeService;

    @Override
    public Page<ControlDeleteOrderVo> queryControlDeleteOrder(Page<ControlDeleteOrderRequestDto> page, ControlDeleteOrderRequestDto controlDeleteOrderRequestDto) {
        if (controlDeleteOrderRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return controlDeleteOrderMapper.queryControlDeleteOrderOther(page,controlDeleteOrderRequestDto,activeList);
        } else if (controlDeleteOrderRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return controlDeleteOrderMapper.queryControlDeleteOrderOther(page,controlDeleteOrderRequestDto,activeList);
        }else {
            return controlDeleteOrderMapper.queryControlDeleteOrder(page, controlDeleteOrderRequestDto);
        }
    }

    @Override
    public DataTopVo getControlDeleteOrderTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(controlDeleteOrderMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(controlDeleteOrderMapper.selectCustomsNum());
            
            dataTopVoNew.setPersonNum(controlDeleteOrderMapper.selectPersonNum());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createConDelEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        AllCluesEntity allCluesEntityNew = new AllCluesEntity();

        ControlDeleteOrderEntity controlDeleteOrderEntity = controlDeleteOrderMapper.selectById(problemId);
        allCluesEntityNew.setClueId(controlDeleteOrderEntity.getId());
        allCluesEntityNew.setIEFlag(controlDeleteOrderEntity.getIEFlag());
        allCluesEntityNew.setStatus(controlDeleteOrderEntity.getActive());
        allCluesEntityNew.setEntityName(controlDeleteOrderEntity.getEntryId());
        allCluesEntityNew.setEntityType("报关单号");
        allCluesEntityNew.setModelCode(modelCode);
        allCluesEntityNew.setCustomCode(controlDeleteOrderEntity.getCustomsCode());
        allCluesEntityNew.setAscription(controlDeleteOrderEntity.getUserCode() + " " + controlDeleteOrderEntity.getUserName());
        allCluesEntityNew.setStartTime(controlDeleteOrderEntity.getOpTime());
        allCluesEntityNew.setEndTime(controlDeleteOrderEntity.getReleaseTime());
        allCluesEntityNew.setRemark(operateReason);
        allCluesEntityNew.setId(UUID.randomUUID().toString().replace("-", ""));
        allCluesEntityNew.setCreateBy(handlePerson);

        allCluesEntityNew.setCreateTime(handleTime);

        return allCluesEntityNew;
    }

    @Override
    public ControlDeleteOrderDetailVo queryControlDeleteOrderDetail(CheckDetailRequestDto checkDetailRequestDto) {
        ControlDeleteOrderDetailVo controlDeleteOrderDetailVo = new ControlDeleteOrderDetailVo();

        ControlDeleteOrderEntity controlDeleteOrderEntity = controlDeleteOrderMapper.selectById(checkDetailRequestDto.getId());
        checkDetailRequestDto.setEntryId(controlDeleteOrderEntity.getEntryId());
        checkDetailRequestDto.setRecordNo(controlDeleteOrderEntity.getInspectionRecordNo());

        CheckDetailResponseVo checkDetailResponseVo = checkFacadeService.selectControlDeleteOrderDetail(checkDetailRequestDto);
        controlDeleteOrderDetailVo.setReleaseTime(controlDeleteOrderEntity.getReleaseTime());
        controlDeleteOrderDetailVo.setOpTime(controlDeleteOrderEntity.getOpTime());
        controlDeleteOrderDetailVo.setHandelUserName(controlDeleteOrderEntity.getUserCode()+ " "+controlDeleteOrderEntity.getUserName());
        controlDeleteOrderDetailVo.setEntryId(checkDetailResponseVo.getEntryId());
        controlDeleteOrderDetailVo.setManifestId(checkDetailResponseVo.getManifestId());
        controlDeleteOrderDetailVo.setInspectionRecordNo(checkDetailResponseVo.getInspectionRecordNo());
        controlDeleteOrderDetailVo.setDeclPortCn(checkDetailResponseVo.getDeclPortCn());
        controlDeleteOrderDetailVo.setDeclDate(checkDetailResponseVo.getDeclDate());
        controlDeleteOrderDetailVo.setTradeName(checkDetailResponseVo.getTradeName());
        controlDeleteOrderDetailVo.setAgentName(checkDetailResponseVo.getAgentName());
        controlDeleteOrderDetailVo.setOwnerName(checkDetailResponseVo.getOwnerName());
        controlDeleteOrderDetailVo.setTrafModeCn(checkDetailResponseVo.getTrafModeCn());
        controlDeleteOrderDetailVo.setCfCheckType(checkDetailResponseVo.getCfCheckType());
        controlDeleteOrderDetailVo.setCustomsCode(checkDetailResponseVo.getCustomsCode());
        controlDeleteOrderDetailVo.setManChkDeptName(checkDetailResponseVo.getManChkDeptName());
        controlDeleteOrderDetailVo.setAssignDeptName(checkDetailResponseVo.getAssignDeptName());
        controlDeleteOrderDetailVo.setFlag(checkDetailResponseVo.getFlag());
        controlDeleteOrderDetailVo.setIEDate(checkDetailResponseVo.getIEDate());
        controlDeleteOrderDetailVo.setCheckResult(checkDetailResponseVo.getCheckResult());
        controlDeleteOrderDetailVo.setCheckNotes(checkDetailResponseVo.getCheckNotes());
        controlDeleteOrderDetailVo.setManProcIdea(checkDetailResponseVo.getManProcIdea());
        controlDeleteOrderDetailVo.setMacCheckResult(checkDetailResponseVo.getMacCheckResult());
        controlDeleteOrderDetailVo.setMacCheckResult(checkDetailResponseVo.getMacCheckResult());
        controlDeleteOrderDetailVo.setRemark(checkDetailResponseVo.getRemark());
        return controlDeleteOrderDetailVo;
    }
}
