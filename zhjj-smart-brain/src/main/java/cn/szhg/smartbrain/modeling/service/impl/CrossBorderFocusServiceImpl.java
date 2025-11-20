package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.szhg.api.customsbusiness.domain.entity.CrossFocusDetail;
import cn.szhg.api.customsbusiness.domain.entity.convertor.CrossDetailConvertor;
import cn.szhg.api.customsbusiness.dto.cross.CrossDetailRequestDto;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.api.customsbusiness.service.CrossFacadeService;
import cn.szhg.api.customsbusiness.vo.cross.CrossFocusDetailResponseVo;
import cn.szhg.api.smartbrain.vo.overview.CrossCheckSplashedVo;
import cn.szhg.smartbrain.modeling.dto.cross.CrossBorderFocusRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.cross.CrossBorderFocusEntity;
import cn.szhg.smartbrain.modeling.entity.utils.ActiveListByCodeUtils;
import cn.szhg.smartbrain.modeling.entity.utils.AssignValuesBasedOnTimeUtils;
import cn.szhg.smartbrain.modeling.entity.utils.DropDuplicatesUtils;
import cn.szhg.smartbrain.modeling.entity.utils.EntityTypeMapperUtils;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.CrossBorderFocusMapper;
import cn.szhg.smartbrain.modeling.service.CrossBorderFocusService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.cross.CrossBorderFocusVo;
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
    private final ActiveListByCodeUtils activeListByCodeUtils;



    @Override
    public Page<CrossBorderFocusVo> queryCrossBorderFocus(Page<CrossBorderFocusRequestDto> page, CrossBorderFocusRequestDto crossBorderFocusRequestDto) {
        List<String> customsCodeList = activeListByCodeUtils.getCustomsAuth();
        List<String> activeList = activeListByCodeUtils.getActiveListByCode(crossBorderFocusRequestDto.getActive());
        if (CollUtil.isNotEmpty(activeList)){
            return crossBorderFocusMapper.selectCrossBorderFocusOther(page,crossBorderFocusRequestDto,activeList,customsCodeList);
        }else {
            return crossBorderFocusMapper.selectCrossBorderFocus(page,crossBorderFocusRequestDto,customsCodeList);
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
            dataTopVoNew.setPersonNum( checkFacadeService.selectPersonName().getData());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createBorderEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        CrossBorderFocusEntity crossBorderFocusEntity = crossBorderFocusMapper.selectById(problemId);

        AllCluesEntity allCluesEntityNew = new AllCluesEntity(crossBorderFocusEntity.getCustomsCode(),crossBorderFocusEntity.getActive(),modelCode, problemId, operateReason, handleTime, handlePerson);

        allCluesEntityNew.setIEFlag(crossBorderFocusEntity.getIEFlag());
        allCluesEntityNew.setEntityName(crossBorderFocusEntity.getRegulatoryObjectName());
        allCluesEntityNew.setEntityType(crossBorderFocusEntity.getRegulatoryObjectType());
        allCluesEntityNew.setAscription(crossBorderFocusEntity.getSupervisoryObjectName());
        allCluesEntityNew.setStartTime(crossBorderFocusEntity.getStartTime());
        allCluesEntityNew.setEndTime(crossBorderFocusEntity.getEndTime());

        return allCluesEntityNew;
    }

    @Override
    public List<CrossFocusDetailResponseVo> queryCrossBorderFocusDetail(CrossDetailRequestDto crossDetailRequestDto) {
        crossDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(crossDetailRequestDto.getEntityType()));
        List<CrossFocusDetail> crossFocusDetails = crossFacadeService.selectCrossFocusDetail(crossDetailRequestDto).getDatas();

        return CrossDetailConvertor.INSTANCE.mapCheckFocusDetailToVo(crossFocusDetails);
    }

    @Override
    public CrossCheckSplashedVo queryCrossBorderFocusSplashed(CrossDetailRequestDto crossDetailRequestDto) {
        crossDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(crossDetailRequestDto.getEntityType()));
        List<CrossFocusDetail> crossFocusDetails = crossFacadeService.selectCrossFocusDetail(crossDetailRequestDto).getDatas();
        List<CrossFocusDetailResponseVo> crossFocusDetailResponseVos = CrossDetailConvertor.INSTANCE.mapCheckFocusDetailToVo(crossFocusDetails);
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

    @Override
    public CrossCheckSplashedVo getBorderOverview(String id) {
        CrossBorderFocusEntity crossBorderFocusEntity = crossBorderFocusMapper.selectById(id);
        if (ObjectUtil.isNull(crossBorderFocusEntity)) {
            log.info("获取电商集中度总览数据为空！");
            return new CrossCheckSplashedVo();
        }
        CrossDetailRequestDto dto = new CrossDetailRequestDto();
        dto.setEntityName(crossBorderFocusEntity.getRegulatoryObjectName());
        dto.setEntityType(crossBorderFocusEntity.getRegulatoryObjectType());
        dto.setFlag(crossBorderFocusEntity.getIEFlag());
        dto.setStartTime(crossBorderFocusEntity.getStartTime());
        dto.setEndTime(crossBorderFocusEntity.getEndTime());
        dto.setCustomsCode(crossBorderFocusEntity.getCustomsCode());
        return queryCrossBorderFocusSplashed(dto);
    }

}
