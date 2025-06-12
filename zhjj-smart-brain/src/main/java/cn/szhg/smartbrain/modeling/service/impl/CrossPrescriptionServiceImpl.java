package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.lang.UUID;
import cn.szhg.api.customsbusiness.dto.cross.CrossDetailRequestDto;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.api.customsbusiness.service.CrossFacadeService;
import cn.szhg.api.customsbusiness.vo.cross.CrossGoodsDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.cross.CrossPrescriptionDetailResponse;
import cn.szhg.api.customsbusiness.vo.cross.CrossPrescriptionDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.cross.CrossPrescriptionRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.cross.CrossPrescriptionEntity;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.CrossPrescriptionMapper;
import cn.szhg.smartbrain.modeling.service.CrossPrescriptionService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.cross.CrossPrescriptionVo;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Service
@Slf4j
public class CrossPrescriptionServiceImpl implements CrossPrescriptionService {

    @Autowired
    private CrossPrescriptionMapper crossPrescriptionMapper;

    @Autowired
    private CheckFacadeService checkFacadeService;

    @Autowired
    private CrossFacadeService crossFacadeService;

    @Override
    public Page<CrossPrescriptionVo> queryCrossPrescription(Page<CrossPrescriptionRequestDto> page, CrossPrescriptionRequestDto CrossPrescriptionRequestDto) {
        if (CrossPrescriptionRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return crossPrescriptionMapper.selectCrossPrescriptionOther(page,CrossPrescriptionRequestDto,activeList);
        } else if (CrossPrescriptionRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return crossPrescriptionMapper.selectCrossPrescriptionOther(page,CrossPrescriptionRequestDto,activeList);
        }else {
            return crossPrescriptionMapper.selectCrossPrescription(page,CrossPrescriptionRequestDto);
        }
    }

    @Override
    public DataTopVo getCrossPrescriptionTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(crossPrescriptionMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(crossPrescriptionMapper.selectCustomsNum());
            dataTopVoNew.setPersonNum( checkFacadeService.selectPersonName());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createPrescriptionEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        AllCluesEntity allCluesEntityNew = new AllCluesEntity();

        CrossPrescriptionEntity crossPrescriptionEntity = crossPrescriptionMapper.selectById(problemId);
        allCluesEntityNew.setClueId(crossPrescriptionEntity.getId());
        allCluesEntityNew.setIEFlag("E");
        allCluesEntityNew.setStatus(crossPrescriptionEntity.getActive());
        allCluesEntityNew.setEntityName(crossPrescriptionEntity.getBillNo());
        allCluesEntityNew.setEntityType("提运单号");
        allCluesEntityNew.setModelCode(modelCode);
        allCluesEntityNew.setCustomCode(crossPrescriptionEntity.getCustomsCode());
        allCluesEntityNew.setAscription(crossPrescriptionEntity.getChkDeptName());
        allCluesEntityNew.setStartTime(crossPrescriptionEntity.getArrivalTime());
        allCluesEntityNew.setEndTime(crossPrescriptionEntity.getCheckDate());
        allCluesEntityNew.setRemark(operateReason);
        allCluesEntityNew.setId(UUID.randomUUID().toString().replace("-", ""));
        allCluesEntityNew.setCreateBy(handlePerson);

        allCluesEntityNew.setCreateTime(handleTime);

        return allCluesEntityNew;
    }

    @Override
    public CrossPrescriptionDetailResponse queryCrossPrescriptionDetail(CrossDetailRequestDto crossDetailRequestDto) {
        return crossFacadeService.selectCrossPrescriptionDetail(crossDetailRequestDto);
    }

    @Override
    public Page<CrossPrescriptionDetailResponseVo> pageCrossPrescriptionDetail(Page<CrossDetailRequestDto> page, CrossDetailRequestDto crossDetailRequestDto) {
        return crossFacadeService.selectCrossPrescriptionDetailPage(page,crossDetailRequestDto);
    }

    @Override
    public Page<CrossGoodsDetailResponseVo> pageCrossGoodsDetail(Page<CrossDetailRequestDto> page, CrossDetailRequestDto crossDetailRequestDto) {
        return crossFacadeService.selectCrossGoodsDetail(page,crossDetailRequestDto);
    }

}
