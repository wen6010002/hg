package cn.szhg.smartbrain.modeling.service.impl;

import cn.szhg.smartbrain.modeling.dto.tariff.GoodDiffCodeRequestDto;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.GoodDiffCodeMapper;
import cn.szhg.smartbrain.modeling.service.GoodDiffCodeService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.tariff.GoodDiffCodeVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@Slf4j
public class GoodDiffCodeServiceImpl implements GoodDiffCodeService {

    @Autowired
    private GoodDiffCodeMapper GoodDiffCodeMapper;

    @Override
    public Page<GoodDiffCodeVo> queryGoodDiffCode(Page<GoodDiffCodeRequestDto> page, GoodDiffCodeRequestDto GoodDiffCodeRequestDto) {
        if (GoodDiffCodeRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return GoodDiffCodeMapper.queryGoodDiffCodeOther(page,GoodDiffCodeRequestDto,activeList);
        } else if (GoodDiffCodeRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return GoodDiffCodeMapper.queryGoodDiffCodeOther(page,GoodDiffCodeRequestDto,activeList);
        }else {
            return GoodDiffCodeMapper.queryGoodDiffCode(page, GoodDiffCodeRequestDto);
        }
    }

    @Override
    public DataTopVo getGoodDiffCodeTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(GoodDiffCodeMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(GoodDiffCodeMapper.selectCustomsNum());
            
            dataTopVoNew.setPersonNum(GoodDiffCodeMapper.selectPersonNum());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }
}
