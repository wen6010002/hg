package cn.szhg.smartbrain.modeling.service.impl;

import cn.szhg.smartbrain.modeling.dto.mail.MailCrossBorderFocusRequestDto;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.MailCrossBorderFocusMapper;
import cn.szhg.smartbrain.modeling.service.MailCrossBorderFocusService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.mail.MailCrossBorderFocusVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@Slf4j
public class MailCrossBorderFocusServiceImpl implements MailCrossBorderFocusService {

    @Autowired
    private MailCrossBorderFocusMapper MailCrossBorderFocusMapper;

    @Override
    public Page<MailCrossBorderFocusVo> queryMailCrossBorderFocus(Page<MailCrossBorderFocusRequestDto> page, MailCrossBorderFocusRequestDto MailCrossBorderFocusRequestDto) {
        if (MailCrossBorderFocusRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return MailCrossBorderFocusMapper.queryMailCrossBorderFocusOther(page,MailCrossBorderFocusRequestDto,activeList);
        } else if (MailCrossBorderFocusRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return MailCrossBorderFocusMapper.queryMailCrossBorderFocusOther(page,MailCrossBorderFocusRequestDto,activeList);
        }else {
            return MailCrossBorderFocusMapper.queryMailCrossBorderFocus(page, MailCrossBorderFocusRequestDto);
        }
    }

    @Override
    public DataTopVo getMailCrossBorderFocusTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(MailCrossBorderFocusMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(MailCrossBorderFocusMapper.selectCustomsNum());
            
            dataTopVoNew.setPersonNum(MailCrossBorderFocusMapper.selectPersonNum());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }
}
