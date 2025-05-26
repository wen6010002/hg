package cn.szhg.smartbrain.modeling.service.impl;

import cn.szhg.smartbrain.modeling.dto.tariff.GoodDiffPriceRequestDto;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.GoodDiffPriceMapper;
import cn.szhg.smartbrain.modeling.service.GoodDiffPriceService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.tariff.GoodDiffPriceVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@Slf4j
public class GoodDiffPriceServiceImpl implements GoodDiffPriceService {

    @Autowired
    private GoodDiffPriceMapper GoodDiffPriceMapper;

    @Override
    public Page<GoodDiffPriceVo> queryGoodDiffPrice(Page<GoodDiffPriceRequestDto> page, GoodDiffPriceRequestDto GoodDiffPriceRequestDto) {
        if (GoodDiffPriceRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return GoodDiffPriceMapper.queryGoodDiffPriceOther(page,GoodDiffPriceRequestDto,activeList);
        } else if (GoodDiffPriceRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return GoodDiffPriceMapper.queryGoodDiffPriceOther(page,GoodDiffPriceRequestDto,activeList);
        }else {
            return GoodDiffPriceMapper.queryGoodDiffPrice(page, GoodDiffPriceRequestDto);
        }
    }

    @Override
    public DataTopVo getGoodDiffPriceTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(GoodDiffPriceMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(GoodDiffPriceMapper.selectCustomsNum());
            
            dataTopVoNew.setPersonNum(GoodDiffPriceMapper.selectPersonNum());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }
}
