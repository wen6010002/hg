package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.lang.UUID;
import cn.szhg.api.customsbusiness.domain.entity.convertor.CheckDetailConvertor;
import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.service.MailFacadeService;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.mail.MailDetailResponseLocalVo;
import cn.szhg.api.customsbusiness.vo.mail.MailDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.mail.MailFocusStatisticsVo;
import cn.szhg.smartbrain.modeling.dto.mail.MailCrossBorderFocusRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.entity.mail.MailCrossBorderFocusEntity;
import cn.szhg.smartbrain.modeling.entity.utils.AssignValuesBasedOnTimeUtils;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.MailCrossBorderFocusMapper;
import cn.szhg.smartbrain.modeling.service.MailCrossBorderFocusService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckSplashedVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckStatisticsVo;
import cn.szhg.smartbrain.modeling.vo.mail.MailCrossBorderFocusVo;
import cn.szhg.smartbrain.modeling.vo.mail.overview.MailCheckSplashedVo;
import cn.szhg.smartbrain.modeling.vo.travel.detail.DrivewayFocusDetailVo;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

import static cn.szhg.smartbrain.modeling.entity.utils.CheckStatisticsUtils.splitAndAddOnlyName;
import static cn.szhg.smartbrain.modeling.entity.utils.CheckStatisticsUtils.splitAndAddOnlyNameMail;


@Service
@Slf4j
public class MailCrossBorderFocusServiceImpl implements MailCrossBorderFocusService {

    @Autowired
    private MailCrossBorderFocusMapper mailCrossBorderFocusMapper;

    @Autowired
    private MailFacadeService mailFacadeService;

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

        MailCrossBorderFocusEntity mailCrossBorderFocusEntity = mailCrossBorderFocusMapper.selectById(problemId);
        allCluesEntityNew.setClueId(mailCrossBorderFocusEntity.getId());
        allCluesEntityNew.setIEFlag(mailCrossBorderFocusEntity.getIEFlag());
        allCluesEntityNew.setStatus(mailCrossBorderFocusEntity.getActive());
        allCluesEntityNew.setEntityName(mailCrossBorderFocusEntity.getMailObject());
        allCluesEntityNew.setEntityType("邮件");
        allCluesEntityNew.setModelCode(modelCode);
        allCluesEntityNew.setCustomCode(mailCrossBorderFocusEntity.getCustomsCode());
        allCluesEntityNew.setAscription(mailCrossBorderFocusEntity.getCheckMan());
        allCluesEntityNew.setStartTime(mailCrossBorderFocusEntity.getStartTime());
        allCluesEntityNew.setEndTime(mailCrossBorderFocusEntity.getEndTime());
        allCluesEntityNew.setRemark(operateReason);
        allCluesEntityNew.setId(UUID.randomUUID().toString().replace("-", ""));
        allCluesEntityNew.setCreateBy(handlePerson);

        allCluesEntityNew.setCreateTime(handleTime);

        return allCluesEntityNew;
    }

    @Override
    public List<MailDetailResponseVo> queryMailCrossBorderFocusDetail(CheckDetailRequestDto checkDetailRequestDto) {
        return mailFacadeService.selectMailFocusDetail(checkDetailRequestDto);
    }

    @Override
    public List<MailFocusStatisticsVo> queryMailFocusStatistics(CheckDetailRequestDto checkDetailRequestDto) {
        return mailFacadeService.selectMailFocusStatistics(checkDetailRequestDto);
    }

    @Override
    public MailCheckSplashedVo queryMailFocusSplashed(CheckDetailRequestDto checkDetailRequestDto) {
        List<MailDetailResponseVo> mailDetailResponseVos = mailFacadeService.selectMailFocusDetail(checkDetailRequestDto);
        if (!mailDetailResponseVos.isEmpty()){
            List<MailDetailResponseLocalVo> mailDetailResponseLocalVo = CheckDetailConvertor.INSTANCE.mapMailCheckDetailToVo(mailDetailResponseVos);
            List<MailDetailResponseLocalVo> mailDetailResponseLocalVoList = splitAndAddOnlyNameMail(mailDetailResponseLocalVo);

            /**按照查验时间进行分配*/
            for (MailDetailResponseLocalVo vo : mailDetailResponseLocalVoList) {
                vo.setScatterTime(vo.getCheckDate());
                vo.setScatterYaxis(vo.getDeclPort()+"-"+vo.getDeptName()+"-"+vo.getOnlyPerson());
            }

            /**封装返回结果*/
            MailCheckSplashedVo mailCheckSplashedVo = new MailCheckSplashedVo();
            mailCheckSplashedVo.setDetailTimes(AssignValuesBasedOnTimeUtils.assignValuesBasedOnTimeMail(mailDetailResponseLocalVoList));
            mailCheckSplashedVo.setStartTime(checkDetailRequestDto.getStartTime());
            mailCheckSplashedVo.setEndTime(checkDetailRequestDto.getEndTime());

            return mailCheckSplashedVo;

        }else {
            log.info("查询数据为空！");
            return new MailCheckSplashedVo();
        }
    }
}
