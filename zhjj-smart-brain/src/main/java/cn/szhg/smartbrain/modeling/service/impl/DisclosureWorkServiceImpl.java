package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.szhg.smartbrain.modeling.dto.inspect.DisclosureWorkRequestDto;
import cn.szhg.api.customsbusiness.dto.travel.TravelDetailRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.enums.ParamsType;
import cn.szhg.smartbrain.modeling.entity.inspect.DisclosureWorkEntity;
import cn.szhg.smartbrain.modeling.entity.utils.ActiveListByCodeUtils;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.DisclosureWorkMapper;
import cn.szhg.smartbrain.modeling.service.DisclosureWorkService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.inspect.DisclosureWorkVo;
import cn.szhg.api.smartbrain.vo.DisclosureWorkDetailVo;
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
public class DisclosureWorkServiceImpl implements DisclosureWorkService {

    private final DisclosureWorkMapper disclosureWorkMapper;
    private final ActiveListByCodeUtils activeListByCodeUtils;


    @Override
    public Page<DisclosureWorkVo> queryDisclosureWork(Page<DisclosureWorkRequestDto> page, DisclosureWorkRequestDto disclosureWorkRequestDto) {
        List<String> customsCodeList = activeListByCodeUtils.getCustomsAuth();
        List<String> activeList = activeListByCodeUtils.getActiveListByCode(disclosureWorkRequestDto.getActive());
        if (CollUtil.isNotEmpty(activeList)){
            return disclosureWorkMapper.queryDisclosureWorkOther(page,disclosureWorkRequestDto,activeList,customsCodeList);
        }else {
            return disclosureWorkMapper.queryDisclosureWork(page, disclosureWorkRequestDto,customsCodeList);
        }
    }

    @Override
    public DataTopVo getDisclosureWorkTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(disclosureWorkMapper.selectCount(
                    new LambdaQueryWrapper<DisclosureWorkEntity>()
                            .eq(DisclosureWorkEntity::getActive, 1)
            ));
            dataTopVoNew.setCustomsNum(disclosureWorkMapper.selectCustomsNum());
            
            dataTopVoNew.setPersonNum(disclosureWorkMapper.selectPersonNum());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createDisclosureEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        DisclosureWorkEntity disclosureWorkEntity = disclosureWorkMapper.selectById(problemId);

        AllCluesEntity allCluesEntityNew = new AllCluesEntity(disclosureWorkEntity.getCustomsCode(),disclosureWorkEntity.getActive(),modelCode, problemId, operateReason, handleTime, handlePerson);

        allCluesEntityNew.setEntityName(disclosureWorkEntity.getEtpsNm());
        allCluesEntityNew.setEntityType(ParamsType.HANDLING_ENTERPRISE.getCode());
        allCluesEntityNew.setAscription(disclosureWorkEntity.getOperNo()+ " "+ disclosureWorkEntity.getOperNm());
        allCluesEntityNew.setStartTime(disclosureWorkEntity.getDisTime());
        allCluesEntityNew.setEndTime(disclosureWorkEntity.getEndTime());
        return allCluesEntityNew;
    }

    @Override
    public DisclosureWorkDetailVo queryDisclosureWorkDetail(TravelDetailRequestDto travelDetailRequestDto) {
        return disclosureWorkMapper.queryDisclosureWorkDetail(travelDetailRequestDto.getId());
    }

    @Override
    public DisclosureWorkDetailVo getDisclosureOverview(String id) {
        TravelDetailRequestDto travelDetailRequestDto = new TravelDetailRequestDto();
        travelDetailRequestDto.setId(id);
        return queryDisclosureWorkDetail(travelDetailRequestDto);
    }
}
