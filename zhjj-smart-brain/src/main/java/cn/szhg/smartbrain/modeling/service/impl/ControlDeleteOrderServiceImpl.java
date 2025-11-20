package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.szhg.api.customsbusiness.domain.entity.HeadManifestExam;
import cn.szhg.api.customsbusiness.domain.entity.convertor.CheckDetailConvertor;
import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.check.ControlDeleteOrderRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.check.ControlDeleteOrderEntity;
import cn.szhg.smartbrain.modeling.entity.enums.ParamsType;
import cn.szhg.smartbrain.modeling.entity.utils.ActiveListByCodeUtils;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.ControlDeleteOrderMapper;
import cn.szhg.smartbrain.modeling.service.ControlDeleteOrderService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.ControlDeleteOrderDetailVo;
import cn.szhg.smartbrain.modeling.vo.check.ControlDeleteOrderVo;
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
public class ControlDeleteOrderServiceImpl implements ControlDeleteOrderService {

    private final ControlDeleteOrderMapper controlDeleteOrderMapper;
    private final CheckFacadeService checkFacadeService;
    private final ActiveListByCodeUtils activeListByCodeUtils;


    @Override
    public Page<ControlDeleteOrderVo> queryControlDeleteOrder(Page<ControlDeleteOrderRequestDto> page, ControlDeleteOrderRequestDto controlDeleteOrderRequestDto) {
        List<String> customsCodeList = activeListByCodeUtils.getCustomsAuth();
        List<String> activeList = activeListByCodeUtils.getActiveListByCode(controlDeleteOrderRequestDto.getActive());
        if (CollUtil.isNotEmpty(activeList)){
            return controlDeleteOrderMapper.queryControlDeleteOrderOther(page,controlDeleteOrderRequestDto,activeList,customsCodeList);
        }else {
            return controlDeleteOrderMapper.queryControlDeleteOrder(page, controlDeleteOrderRequestDto,customsCodeList);
        }
    }

    @Override
    public DataTopVo getControlDeleteOrderTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(controlDeleteOrderMapper.selectCount(
                    new LambdaQueryWrapper<ControlDeleteOrderEntity>()
                            .eq(ControlDeleteOrderEntity::getActive, 1)
            ));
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
        ControlDeleteOrderEntity controlDeleteOrderEntity = controlDeleteOrderMapper.selectById(problemId);

        AllCluesEntity allCluesEntityNew = new AllCluesEntity(controlDeleteOrderEntity.getCustomsCode(),controlDeleteOrderEntity.getActive(),modelCode, problemId, operateReason, handleTime, handlePerson);

        allCluesEntityNew.setIEFlag(controlDeleteOrderEntity.getIEFlag());
        allCluesEntityNew.setEntityName(controlDeleteOrderEntity.getEntryId());
        allCluesEntityNew.setEntityType(ParamsType.CUSTOMS_DECLARATION_NUMBER.getCode());
        allCluesEntityNew.setAscription(controlDeleteOrderEntity.getUserCode() + " " + controlDeleteOrderEntity.getUserName());
        allCluesEntityNew.setStartTime(controlDeleteOrderEntity.getOpTime());
        allCluesEntityNew.setEndTime(controlDeleteOrderEntity.getReleaseTime());

        return allCluesEntityNew;
    }

    @Override
    public ControlDeleteOrderDetailVo queryControlDeleteOrderDetail(CheckDetailRequestDto checkDetailRequestDto) {
        ControlDeleteOrderDetailVo controlDeleteOrderDetailVo = new ControlDeleteOrderDetailVo();

        ControlDeleteOrderEntity controlDeleteOrderEntity = controlDeleteOrderMapper.selectById(checkDetailRequestDto.getId());
        checkDetailRequestDto.setEntryId(controlDeleteOrderEntity.getEntryId());
        checkDetailRequestDto.setRecordNo(controlDeleteOrderEntity.getInspectionRecordNo());
        HeadManifestExam headManifestExam = checkFacadeService.selectControlDeleteOrderDetail(checkDetailRequestDto).getData();
        CheckDetailResponseVo checkDetailResponseVo = CheckDetailConvertor.INSTANCE.mapCheckDetailToVo(headManifestExam);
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
        controlDeleteOrderDetailVo.setManChkNotes(checkDetailResponseVo.getManChkNotes());
        controlDeleteOrderDetailVo.setManProcIdea(checkDetailResponseVo.getManProcIdea());
        controlDeleteOrderDetailVo.setMacCheckResult(checkDetailResponseVo.getMacCheckResult());
        controlDeleteOrderDetailVo.setMacCheckResult(checkDetailResponseVo.getMacCheckResult());
        controlDeleteOrderDetailVo.setRemark(checkDetailResponseVo.getRemark());
        return controlDeleteOrderDetailVo;
    }
}
