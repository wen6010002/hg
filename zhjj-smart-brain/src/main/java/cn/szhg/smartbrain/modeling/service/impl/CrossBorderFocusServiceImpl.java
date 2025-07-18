package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.lang.UUID;
import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.cross.CrossDetailRequestDto;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.api.customsbusiness.service.CrossFacadeService;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.cross.CrossFocusDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.cross.CrossBorderFocusRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.cross.CrossBorderFocusEntity;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.entity.utils.AssignValuesBasedOnTimeUtils;
import cn.szhg.smartbrain.modeling.entity.utils.DropDuplicatesUtils;
import cn.szhg.smartbrain.modeling.entity.utils.EntityTypeMapperUtils;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.CrossBorderFocusMapper;
import cn.szhg.smartbrain.modeling.service.CrossBorderFocusService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckSplashedVo;
import cn.szhg.smartbrain.modeling.vo.cross.CrossBorderFocusVo;
import cn.szhg.smartbrain.modeling.vo.cross.overview.CrossCheckSplashedVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

import static cn.szhg.smartbrain.modeling.entity.utils.CheckStatisticsUtils.splitAndAddOnlyName;
import static cn.szhg.smartbrain.modeling.entity.utils.CheckStatisticsUtils.splitAndAddOnlyNameCross;


@Service
@Slf4j
public class CrossBorderFocusServiceImpl implements CrossBorderFocusService {

    @Autowired
    private CrossBorderFocusMapper crossBorderFocusMapper;
    @Autowired
    private CheckFacadeService checkFacadeService;
    @Autowired
    private CrossFacadeService crossFacadeService;

    @Override
    public Page<CrossBorderFocusVo> queryCrossBorderFocus(Page<CrossBorderFocusRequestDto> page, CrossBorderFocusRequestDto CrossBorderFocusRequestDto) {
        if (CrossBorderFocusRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return crossBorderFocusMapper.selectCrossBorderFocusOther(page,CrossBorderFocusRequestDto,activeList);
        } else if (CrossBorderFocusRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return crossBorderFocusMapper.selectCrossBorderFocusOther(page,CrossBorderFocusRequestDto,activeList);
        }else {
            return crossBorderFocusMapper.selectCrossBorderFocus(page,CrossBorderFocusRequestDto);
        }
    }

    @Override
    public DataTopVo getCrossBorderFocusTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(crossBorderFocusMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(crossBorderFocusMapper.selectCustomsNum());
            dataTopVoNew.setPersonNum( checkFacadeService.selectPersonName());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createBorderEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        AllCluesEntity allCluesEntityNew = new AllCluesEntity();

        CrossBorderFocusEntity crossBorderFocusEntity = crossBorderFocusMapper.selectById(problemId);
        allCluesEntityNew.setClueId(crossBorderFocusEntity.getId());
        allCluesEntityNew.setIEFlag(crossBorderFocusEntity.getIEFlag());
        allCluesEntityNew.setStatus(crossBorderFocusEntity.getActive());
        allCluesEntityNew.setEntityName(crossBorderFocusEntity.getRegulatoryObjectName());
        allCluesEntityNew.setEntityType(crossBorderFocusEntity.getRegulatoryObjectType());
        allCluesEntityNew.setModelCode(modelCode);
        allCluesEntityNew.setCustomCode(crossBorderFocusEntity.getCustomsCode());
        allCluesEntityNew.setAscription(crossBorderFocusEntity.getSupervisoryObjectName());
        allCluesEntityNew.setStartTime(crossBorderFocusEntity.getStartTime());
        allCluesEntityNew.setEndTime(crossBorderFocusEntity.getEndTime());
        allCluesEntityNew.setRemark(operateReason);
        allCluesEntityNew.setId(UUID.randomUUID().toString().replace("-", ""));
        allCluesEntityNew.setCreateBy(handlePerson);

        allCluesEntityNew.setCreateTime(handleTime);

        return allCluesEntityNew;
    }

    @Override
    public List<CrossFocusDetailResponseVo> queryCrossBorderFocusDetail(CrossDetailRequestDto crossDetailRequestDto) {
        crossDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(crossDetailRequestDto.getEntityType()));
        return crossFacadeService.selectCrossFocusDetail(crossDetailRequestDto);
    }

    @Override
    public CrossCheckSplashedVo queryCrossBorderFocusSplashed(CrossDetailRequestDto crossDetailRequestDto) {
        crossDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(crossDetailRequestDto.getEntityType()));
        List<CrossFocusDetailResponseVo> crossFocusDetailResponseVos = crossFacadeService.selectCrossFocusDetail(crossDetailRequestDto);
        if (!crossFocusDetailResponseVos.isEmpty()){
            /**按照报关号进行去重*/
            List<CrossFocusDetailResponseVo> uniqueEntryList = DropDuplicatesUtils.dropDuplicatesForBill(crossFocusDetailResponseVos);
            List<CrossFocusDetailResponseVo> crossFocusDetailResponseVoList = splitAndAddOnlyNameCross(uniqueEntryList);

            /**按照查验时间进行分配*/
            for (CrossFocusDetailResponseVo vo : crossFocusDetailResponseVoList) {
                vo.setScatterTime(vo.getCheckDate());
                vo.setScatterYaxis(vo.getCustomsCode()+"-"+vo.getDeptName()+"-"+vo.getOnlyPerson());
            }
            /**封装返回结果*/
            CrossCheckSplashedVo crossCheckSplashedVo = new CrossCheckSplashedVo();
            crossCheckSplashedVo.setDetailTimes(AssignValuesBasedOnTimeUtils.assignValuesBasedOnTimeCross(crossFocusDetailResponseVoList));
            crossCheckSplashedVo.setStartTime(crossDetailRequestDto.getStartTime());
            crossCheckSplashedVo.setEndTime(crossDetailRequestDto.getEndTime());

            return crossCheckSplashedVo;
        }else {
            log.info("查询数据为空！");
            return new CrossCheckSplashedVo();
        }
    }

}
