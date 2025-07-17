package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.lang.UUID;
import cn.szhg.api.customsbusiness.dto.cross.CrossDetailRequestDto;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.api.customsbusiness.service.CrossFacadeService;
import cn.szhg.api.customsbusiness.vo.cross.CrossFocusDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.cross.CrossBorderFocusRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.cross.CrossBorderFocusEntity;
import cn.szhg.smartbrain.modeling.entity.utils.AssignValuesBasedOnTimeUtils;
import cn.szhg.smartbrain.modeling.entity.utils.DropDuplicatesUtils;
import cn.szhg.smartbrain.modeling.entity.utils.EntityTypeMapperUtils;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.CrossBorderFocusMapper;
import cn.szhg.smartbrain.modeling.service.CrossBorderFocusService;
import cn.szhg.smartbrain.modeling.service.ModelPublicService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.cross.CrossBorderFocusVo;
import cn.szhg.smartbrain.modeling.vo.cross.overview.CrossCheckSplashedVo;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import static cn.szhg.smartbrain.modeling.entity.utils.CheckStatisticsUtils.splitAndAddOnlyNameCross;


@Service
@Slf4j
@RequiredArgsConstructor
public class CrossBorderFocusServiceImpl implements CrossBorderFocusService {

    private final CrossBorderFocusMapper crossBorderFocusMapper;
    private final CheckFacadeService checkFacadeService;
    private final CrossFacadeService crossFacadeService;
    private final ModelPublicService modelPublicService;


    @Override
    public Page<CrossBorderFocusVo> queryCrossBorderFocus(Page<CrossBorderFocusRequestDto> page, CrossBorderFocusRequestDto crossBorderFocusRequestDto) {
        List<String> activeList = modelPublicService.getActiveListByCode(crossBorderFocusRequestDto.getActive());
        if (CollUtil.isNotEmpty(activeList)){
            return crossBorderFocusMapper.selectCrossBorderFocusOther(page,crossBorderFocusRequestDto,activeList);
        }else {
            return crossBorderFocusMapper.selectCrossBorderFocus(page,crossBorderFocusRequestDto);
        }
    }

    @Override
    public DataTopVo getCrossBorderFocusTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(crossBorderFocusMapper.selectCount(
                    new LambdaQueryWrapper<CrossBorderFocusEntity>()
                            .eq(CrossBorderFocusEntity::getActive, 1)
            ));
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
        if (CollUtil.isNotEmpty(crossFocusDetailResponseVos)){
            /*按照报关号进行去重*/
            List<CrossFocusDetailResponseVo> uniqueEntryList = DropDuplicatesUtils.dropDuplicatesForBill(crossFocusDetailResponseVos);
            List<CrossFocusDetailResponseVo> crossFocusDetailResponseVoList = splitAndAddOnlyNameCross(uniqueEntryList);

            /*按照查验时间进行分配*/
            for (CrossFocusDetailResponseVo vo : crossFocusDetailResponseVoList) {
                vo.setScatterTime(vo.getCheckDate());
                vo.setScatterYaxis(vo.getCustomsCode()+"-"+vo.getDeptName()+"-"+vo.getOnlyPerson());
            }
            /*封装返回结果*/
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
