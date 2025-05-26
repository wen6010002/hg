package cn.szhg.smartbrain.modeling.service.impl;

import cn.szhg.smartbrain.modeling.dto.check.GoodsShiftRequestDto;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.GoodsShiftMapper;
import cn.szhg.smartbrain.modeling.service.GoodsShiftService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.GoodsShiftVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@Slf4j
public class GoodsShiftServiceImpl implements GoodsShiftService {

    @Autowired
    private GoodsShiftMapper GoodsShiftMapper;

    @Override
    public Page<GoodsShiftVo> queryGoodsShift(Page<GoodsShiftRequestDto> page, GoodsShiftRequestDto GoodsShiftRequestDto) {
        if (GoodsShiftRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return GoodsShiftMapper.queryGoodsShiftOther(page,GoodsShiftRequestDto,activeList);
        } else if (GoodsShiftRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return GoodsShiftMapper.queryGoodsShiftOther(page,GoodsShiftRequestDto,activeList);
        }else {
            return GoodsShiftMapper.queryGoodsShift(page, GoodsShiftRequestDto);
        }
    }

    @Override
    public DataTopVo getGoodsShiftTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(GoodsShiftMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(GoodsShiftMapper.selectCustomsNum());
            
            dataTopVoNew.setPersonNum(GoodsShiftMapper.selectPersonNum());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }
}
