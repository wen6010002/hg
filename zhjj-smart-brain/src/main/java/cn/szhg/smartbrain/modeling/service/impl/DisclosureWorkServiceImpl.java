package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.lang.UUID;
import cn.szhg.smartbrain.modeling.dto.inspect.DisclosureWorkRequestDto;
import cn.szhg.smartbrain.modeling.dto.travel.detail.TravelDetailRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.entity.inspect.DisclosureWorkEntity;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.DisclosureWorkMapper;
import cn.szhg.smartbrain.modeling.service.DisclosureWorkService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.inspect.DisclosureWorkVo;
import cn.szhg.smartbrain.modeling.vo.inspect.detail.DisclosureWorkDetailVo;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Service
@Slf4j
public class DisclosureWorkServiceImpl implements DisclosureWorkService {

    @Autowired
    private DisclosureWorkMapper disclosureWorkMapper;

    @Override
    public Page<DisclosureWorkVo> queryDisclosureWork(Page<DisclosureWorkRequestDto> page, DisclosureWorkRequestDto DisclosureWorkRequestDto) {
        if (DisclosureWorkRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return disclosureWorkMapper.queryDisclosureWorkOther(page,DisclosureWorkRequestDto,activeList);
        } else if (DisclosureWorkRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return disclosureWorkMapper.queryDisclosureWorkOther(page,DisclosureWorkRequestDto,activeList);
        }else {
            return disclosureWorkMapper.queryDisclosureWork(page, DisclosureWorkRequestDto);
        }
    }

    @Override
    public DataTopVo getDisclosureWorkTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(disclosureWorkMapper.selectHandleNum());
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
        AllCluesEntity allCluesEntityNew = new AllCluesEntity();

        DisclosureWorkEntity disclosureWorkEntity = disclosureWorkMapper.selectById(problemId);
        allCluesEntityNew.setClueId(disclosureWorkEntity.getId());
        allCluesEntityNew.setIEFlag(" ");
        allCluesEntityNew.setStatus(disclosureWorkEntity.getActive());
        allCluesEntityNew.setEntityName(disclosureWorkEntity.getEtpsNm());
        allCluesEntityNew.setEntityType("经办企业");
        allCluesEntityNew.setModelCode(modelCode);
        allCluesEntityNew.setCustomCode(disclosureWorkEntity.getCustomsCode());
        allCluesEntityNew.setAscription(disclosureWorkEntity.getOperNo()+ " "+ disclosureWorkEntity.getOperNm());
        allCluesEntityNew.setStartTime(disclosureWorkEntity.getDisTime());
        allCluesEntityNew.setEndTime(disclosureWorkEntity.getEndTime());
        allCluesEntityNew.setRemark(operateReason);
        allCluesEntityNew.setId(UUID.randomUUID().toString().replace("-", ""));
        allCluesEntityNew.setCreateBy(handlePerson);

        allCluesEntityNew.setCreateTime(handleTime);

        return allCluesEntityNew;
    }

    @Override
    public DisclosureWorkDetailVo queryDisclosureWorkDetail(TravelDetailRequestDto travelDetailRequestDto) {
        return disclosureWorkMapper.queryDisclosureWorkDetail(travelDetailRequestDto.getId());
    }
}
