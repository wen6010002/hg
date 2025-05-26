package cn.szhg.smartbrain.modeling.service.impl;

import cn.szhg.smartbrain.modeling.dto.check.CheckRecordAbnormalRequestDto;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.CheckRecordAbnormalMapper;
import cn.szhg.smartbrain.modeling.service.CheckRecordAbnormalService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.CheckRecordAbnormalVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@Slf4j
public class CheckRecordAbnormalServiceImpl implements CheckRecordAbnormalService {

    @Autowired
    private CheckRecordAbnormalMapper CheckRecordAbnormalMapper;

    @Override
    public Page<CheckRecordAbnormalVo> queryCheckRecordAbnormal(Page<CheckRecordAbnormalRequestDto> page, CheckRecordAbnormalRequestDto CheckRecordAbnormalRequestDto) {
        if (CheckRecordAbnormalRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return CheckRecordAbnormalMapper.queryCheckRecordAbnormalOther(page,CheckRecordAbnormalRequestDto,activeList);
        } else if (CheckRecordAbnormalRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return CheckRecordAbnormalMapper.queryCheckRecordAbnormalOther(page,CheckRecordAbnormalRequestDto,activeList);
        }else {
            return CheckRecordAbnormalMapper.queryCheckRecordAbnormal(page, CheckRecordAbnormalRequestDto);
        }
    }

    @Override
    public DataTopVo getCheckRecordAbnormalTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(CheckRecordAbnormalMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(CheckRecordAbnormalMapper.selectCustomsNum());
            dataTopVoNew.setPersonNum(CheckRecordAbnormalMapper.selectPersonNum());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }
}
