package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.szhg.api.customsbusiness.domain.entity.HeadManifestExam;
import cn.szhg.api.customsbusiness.domain.entity.convertor.CheckDetailConvertor;
import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.politics.ProhibitedRestrictedGoodsRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.enums.ParamsType;
import cn.szhg.smartbrain.modeling.entity.politics.ProhibitedRestrictedGoodsEntity;
import cn.szhg.smartbrain.modeling.entity.utils.ActiveListByCodeUtils;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.ProhibitedRestrictedGoodsMapper;
import cn.szhg.smartbrain.modeling.service.ProhibitedRestrictedGoodsService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.politics.ProhibitedRestrictedGoodsVo;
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
public class ProhibitedRestrictedGoodsServiceImpl implements ProhibitedRestrictedGoodsService {

    private final ProhibitedRestrictedGoodsMapper prohibitedRestrictedGoodsMapper;
    private final CheckFacadeService checkFacadeService;
    private final ActiveListByCodeUtils activeListByCodeUtils;



    @Override
    public Page<ProhibitedRestrictedGoodsVo> queryProhibitedRestrictedGoods(Page<ProhibitedRestrictedGoodsRequestDto> page, ProhibitedRestrictedGoodsRequestDto prohibitedRestrictedGoodsRequestDto) {
        List<String> customsCodeList = activeListByCodeUtils.getCustomsAuth();
        List<String> activeList = activeListByCodeUtils.getActiveListByCode(prohibitedRestrictedGoodsRequestDto.getActive());
        if (CollUtil.isNotEmpty(activeList)){
            return prohibitedRestrictedGoodsMapper.queryProhibitedRestrictedGoodsOther(page,prohibitedRestrictedGoodsRequestDto,activeList,customsCodeList);
        }else {
            return prohibitedRestrictedGoodsMapper.queryProhibitedRestrictedGoods(page, prohibitedRestrictedGoodsRequestDto,customsCodeList);
        }
    }

    @Override
    public DataTopVo getProhibitedRestrictedGoodsTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(prohibitedRestrictedGoodsMapper.selectCount(
                    new LambdaQueryWrapper<ProhibitedRestrictedGoodsEntity>()
                            .eq(ProhibitedRestrictedGoodsEntity::getActive, 1)
            ));
            dataTopVoNew.setCustomsNum(prohibitedRestrictedGoodsMapper.selectCustomsNum());
            
            dataTopVoNew.setPersonNum(prohibitedRestrictedGoodsMapper.selectCount(null));

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createProhibGoodsEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        ProhibitedRestrictedGoodsEntity prohibitedRestrictedGoodsEntity = prohibitedRestrictedGoodsMapper.selectById(problemId);

        AllCluesEntity allCluesEntityNew = new AllCluesEntity(prohibitedRestrictedGoodsEntity.getCustomsCode(),prohibitedRestrictedGoodsEntity.getActive(),modelCode, problemId, operateReason, handleTime, handlePerson);

        allCluesEntityNew.setIEFlag(prohibitedRestrictedGoodsEntity.getIEFlag());
        allCluesEntityNew.setEntityName(prohibitedRestrictedGoodsEntity.getEntryId());
        allCluesEntityNew.setEntityType(ParamsType.CUSTOMS_DECLARATION_NUMBER.getCode());

        return allCluesEntityNew;
    }

    @Override
    public CheckDetailResponseVo queryProhibitedRestrictedGoodsDetail(CheckDetailRequestDto checkDetailRequestDto) {
        HeadManifestExam headManifestExams = checkFacadeService.selectPoliticsCheckFocusDetail(checkDetailRequestDto).getData();
        return CheckDetailConvertor.INSTANCE.mapCheckDetailToVo(headManifestExams);
    }
}
