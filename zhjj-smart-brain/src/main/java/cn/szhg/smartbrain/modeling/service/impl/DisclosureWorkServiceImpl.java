package cn.szhg.smartbrain.modeling.service.impl;

import cn.szhg.smartbrain.modeling.dto.inspect.DisclosureWorkRequestDto;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.DisclosureWorkMapper;
import cn.szhg.smartbrain.modeling.service.DisclosureWorkService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.inspect.DisclosureWorkVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@Slf4j
public class DisclosureWorkServiceImpl implements DisclosureWorkService {

    @Autowired
    private DisclosureWorkMapper DisclosureWorkMapper;

    @Override
    public Page<DisclosureWorkVo> queryDisclosureWork(Page<DisclosureWorkRequestDto> page, DisclosureWorkRequestDto DisclosureWorkRequestDto) {
        if (DisclosureWorkRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return DisclosureWorkMapper.queryDisclosureWorkOther(page,DisclosureWorkRequestDto,activeList);
        } else if (DisclosureWorkRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return DisclosureWorkMapper.queryDisclosureWorkOther(page,DisclosureWorkRequestDto,activeList);
        }else {
            return DisclosureWorkMapper.queryDisclosureWork(page, DisclosureWorkRequestDto);
        }
    }

    @Override
    public DataTopVo getDisclosureWorkTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(DisclosureWorkMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(DisclosureWorkMapper.selectCustomsNum());
            
            dataTopVoNew.setPersonNum(DisclosureWorkMapper.selectPersonNum());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }
}
