package cn.szhg.smartbrain.modeling.service.impl;

import cn.szhg.smartbrain.modeling.dto.politics.ProhibitedRestrictedGoodsRequestDto;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.ProhibitedRestrictedGoodsMapper;
import cn.szhg.smartbrain.modeling.service.ProhibitedRestrictedGoodsService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.politics.ProhibitedRestrictedGoodsVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@Slf4j
public class ProhibitedRestrictedGoodsServiceImpl implements ProhibitedRestrictedGoodsService {

    @Autowired
    private ProhibitedRestrictedGoodsMapper ProhibitedRestrictedGoodsMapper;

    @Override
    public Page<ProhibitedRestrictedGoodsVo> queryProhibitedRestrictedGoods(Page<ProhibitedRestrictedGoodsRequestDto> page, ProhibitedRestrictedGoodsRequestDto ProhibitedRestrictedGoodsRequestDto) {
        if (ProhibitedRestrictedGoodsRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return ProhibitedRestrictedGoodsMapper.queryProhibitedRestrictedGoodsOther(page,ProhibitedRestrictedGoodsRequestDto,activeList);
        } else if (ProhibitedRestrictedGoodsRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return ProhibitedRestrictedGoodsMapper.queryProhibitedRestrictedGoodsOther(page,ProhibitedRestrictedGoodsRequestDto,activeList);
        }else {
            return ProhibitedRestrictedGoodsMapper.queryProhibitedRestrictedGoods(page, ProhibitedRestrictedGoodsRequestDto);
        }
    }

    @Override
    public DataTopVo getProhibitedRestrictedGoodsTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(ProhibitedRestrictedGoodsMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(ProhibitedRestrictedGoodsMapper.selectCustomsNum());
            
            dataTopVoNew.setPersonNum(ProhibitedRestrictedGoodsMapper.selectPersonNum());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }
}
