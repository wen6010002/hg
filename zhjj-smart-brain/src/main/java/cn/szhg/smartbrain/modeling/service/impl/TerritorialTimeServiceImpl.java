package cn.szhg.smartbrain.modeling.service.impl;

import cn.szhg.smartbrain.modeling.dto.check.TerritorialTimeRequestDto;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.TerritorialTimeMapper;
import cn.szhg.smartbrain.modeling.service.TerritorialTimeService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.TerritorialTimeVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@Slf4j
public class TerritorialTimeServiceImpl implements TerritorialTimeService {

    @Autowired
    private TerritorialTimeMapper TerritorialTimeMapper;

    @Override
    public Page<TerritorialTimeVo> queryTerritorialTime(Page<TerritorialTimeRequestDto> page, TerritorialTimeRequestDto TerritorialTimeRequestDto) {
        if (TerritorialTimeRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return TerritorialTimeMapper.queryTerritorialTimeOther(page,TerritorialTimeRequestDto,activeList);
        } else if (TerritorialTimeRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return TerritorialTimeMapper.queryTerritorialTimeOther(page,TerritorialTimeRequestDto,activeList);
        }else {
            return TerritorialTimeMapper.queryTerritorialTime(page, TerritorialTimeRequestDto);
        }
    }

    @Override
    public DataTopVo getTerritorialTimeTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(TerritorialTimeMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(TerritorialTimeMapper.selectCustomsNum());
            
            dataTopVoNew.setPersonNum(TerritorialTimeMapper.selectPersonNum());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }
}
