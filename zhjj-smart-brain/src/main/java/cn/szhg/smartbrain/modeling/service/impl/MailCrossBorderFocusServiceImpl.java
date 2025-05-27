package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.lang.UUID;
import cn.szhg.smartbrain.modeling.dto.mail.MailCrossBorderFocusRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.entity.mail.MailCrossBorderFocusEntity;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.MailCrossBorderFocusMapper;
import cn.szhg.smartbrain.modeling.service.MailCrossBorderFocusService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.mail.MailCrossBorderFocusVo;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Service
@Slf4j
public class MailCrossBorderFocusServiceImpl implements MailCrossBorderFocusService {

    @Autowired
    private MailCrossBorderFocusMapper mailCrossBorderFocusMapper;

    @Override
    public Page<MailCrossBorderFocusVo> queryMailCrossBorderFocus(Page<MailCrossBorderFocusRequestDto> page, MailCrossBorderFocusRequestDto MailCrossBorderFocusRequestDto) {
        if (MailCrossBorderFocusRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return mailCrossBorderFocusMapper.queryMailCrossBorderFocusOther(page,MailCrossBorderFocusRequestDto,activeList);
        } else if (MailCrossBorderFocusRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return mailCrossBorderFocusMapper.queryMailCrossBorderFocusOther(page,MailCrossBorderFocusRequestDto,activeList);
        }else {
            return mailCrossBorderFocusMapper.queryMailCrossBorderFocus(page, MailCrossBorderFocusRequestDto);
        }
    }

    @Override
    public DataTopVo getMailCrossBorderFocusTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(mailCrossBorderFocusMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(mailCrossBorderFocusMapper.selectCustomsNum());
            
            dataTopVoNew.setPersonNum(mailCrossBorderFocusMapper.selectPersonNum());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createMailEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        AllCluesEntity allCluesEntityNew = new AllCluesEntity();

        QueryWrapper<MailCrossBorderFocusEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", problemId);
        MailCrossBorderFocusEntity mailCrossBorderFocusEntity = mailCrossBorderFocusMapper.selectOne(queryWrapper);
        allCluesEntityNew.setClueId(mailCrossBorderFocusEntity.getId());
        allCluesEntityNew.setIEFlag(mailCrossBorderFocusEntity.getIEFlag());
        allCluesEntityNew.setStatus(mailCrossBorderFocusEntity.getActive());
        allCluesEntityNew.setEntityName(mailCrossBorderFocusEntity.getMailObject());
        allCluesEntityNew.setEntityType("邮件");
        allCluesEntityNew.setModelCode(modelCode);
        allCluesEntityNew.setCustomCode(mailCrossBorderFocusEntity.getCustomsCode());
        allCluesEntityNew.setAscription(mailCrossBorderFocusEntity.getCheckMan());
        allCluesEntityNew.setStartTime(mailCrossBorderFocusEntity.getStartTime().toString());
        allCluesEntityNew.setEndTime(mailCrossBorderFocusEntity.getEndTime().toString());
        allCluesEntityNew.setRemark(operateReason);
        allCluesEntityNew.setId(UUID.randomUUID().toString().replace("-", ""));
        allCluesEntityNew.setCreateBy(handlePerson);

        allCluesEntityNew.setCreateTime(handleTime);

        return allCluesEntityNew;
    }
}
