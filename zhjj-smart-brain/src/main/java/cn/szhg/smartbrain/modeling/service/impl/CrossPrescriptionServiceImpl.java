package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.szhg.api.customsbusiness.dto.cross.CrossDetailRequestDto;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.api.customsbusiness.service.CrossFacadeService;
import cn.szhg.api.customsbusiness.vo.cross.CrossGoodsDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.cross.CrossPrescriptionDetailResponse;
import cn.szhg.api.customsbusiness.vo.cross.CrossPrescriptionDetailResponseVo;
import cn.szhg.base.response.PageResponse;
import cn.szhg.smartbrain.modeling.dto.cross.CrossPrescriptionRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.cross.CrossPrescriptionEntity;
import cn.szhg.smartbrain.modeling.entity.enums.ParamsType;
import cn.szhg.smartbrain.modeling.entity.utils.ActiveListByCodeUtils;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.CrossPrescriptionMapper;
import cn.szhg.smartbrain.modeling.service.CrossPrescriptionService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.cross.CrossPrescriptionVo;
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
public class CrossPrescriptionServiceImpl implements CrossPrescriptionService {

    private final CrossPrescriptionMapper crossPrescriptionMapper;
    private final CheckFacadeService checkFacadeService;
    private final CrossFacadeService crossFacadeService;
    private final ActiveListByCodeUtils activeListByCodeUtils;



    @Override
    public Page<CrossPrescriptionVo> queryCrossPrescription(Page<CrossPrescriptionRequestDto> page, CrossPrescriptionRequestDto crossPrescriptionRequestDto) {
        List<String> customsCodeList = activeListByCodeUtils.getCustomsAuth();
        List<String> activeList = activeListByCodeUtils.getActiveListByCode(crossPrescriptionRequestDto.getActive());
        if (CollUtil.isNotEmpty(activeList)){
            return crossPrescriptionMapper.selectCrossPrescriptionOther(page,crossPrescriptionRequestDto,activeList,customsCodeList);
        }else {
            return crossPrescriptionMapper.selectCrossPrescription(page,crossPrescriptionRequestDto,customsCodeList);
        }
    }

    @Override
    public DataTopVo getCrossPrescriptionTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(crossPrescriptionMapper.selectCount(
                    new LambdaQueryWrapper<CrossPrescriptionEntity>()
                            .eq(CrossPrescriptionEntity::getActive, 1)
            ));
            dataTopVoNew.setCustomsNum(crossPrescriptionMapper.selectCustomsNum());
            dataTopVoNew.setPersonNum( checkFacadeService.selectPersonName().getData());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createPrescriptionEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        CrossPrescriptionEntity crossPrescriptionEntity = crossPrescriptionMapper.selectById(problemId);

        AllCluesEntity allCluesEntityNew = new AllCluesEntity(crossPrescriptionEntity.getCustomsCode(),crossPrescriptionEntity.getActive(),modelCode, problemId, operateReason, handleTime, handlePerson);

        allCluesEntityNew.setIEFlag(ParamsType.EXIT.getCode());
        allCluesEntityNew.setEntityName(crossPrescriptionEntity.getBillNo());
        allCluesEntityNew.setEntityType(ParamsType.DELIVERY_NUMBERS.getCode());
        allCluesEntityNew.setAscription(crossPrescriptionEntity.getChkDeptName());
        allCluesEntityNew.setStartTime(crossPrescriptionEntity.getArrivalTime());
        allCluesEntityNew.setEndTime(crossPrescriptionEntity.getCheckDate());

        return allCluesEntityNew;
    }

    @Override
    public CrossPrescriptionDetailResponse queryCrossPrescriptionDetail(CrossDetailRequestDto crossDetailRequestDto) {
        return crossFacadeService.selectCrossPrescriptionDetail(crossDetailRequestDto).getData();
    }

    @Override
    public PageResponse<CrossPrescriptionDetailResponseVo> pageCrossPrescriptionDetail(CrossDetailRequestDto crossDetailRequestDto) {
        return crossFacadeService.selectCrossPrescriptionDetailPage(crossDetailRequestDto);
    }

    @Override
    public PageResponse<CrossGoodsDetailResponseVo> pageCrossGoodsDetail(CrossDetailRequestDto crossDetailRequestDto) {
        return crossFacadeService.selectCrossGoodsDetail(crossDetailRequestDto);
    }

    @Override
    public PageResponse<CrossPrescriptionDetailResponseVo> getCrossModelOverview(String id) {
        CrossPrescriptionEntity crossPrescriptionEntity = crossPrescriptionMapper.selectById(id);
        if (ObjectUtil.isNull(crossPrescriptionEntity)) {
            log.info("获取电商查验时效总览数据为空！");
            return null;
        }
        CrossDetailRequestDto dto = new CrossDetailRequestDto();
        dto.setEntityName(crossPrescriptionEntity.getLogisticsName());
        dto.setBillNO(crossPrescriptionEntity.getBillNo());
        dto.setCustomsCode(crossPrescriptionEntity.getCustomsCode());
        return pageCrossPrescriptionDetail(dto);
    }

}
