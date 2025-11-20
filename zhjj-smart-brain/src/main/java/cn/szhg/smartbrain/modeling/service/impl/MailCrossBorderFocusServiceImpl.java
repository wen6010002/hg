package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.szhg.api.customsbusiness.domain.entity.convertor.CheckDetailConvertor;
import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.service.MailFacadeService;
import cn.szhg.api.customsbusiness.vo.mail.MailDetailResponseLocalVo;
import cn.szhg.api.customsbusiness.vo.mail.MailDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.mail.MailFocusStatisticsVo;
import cn.szhg.api.smartbrain.vo.executiveTrace.MailDataVO;
import cn.szhg.api.smartbrain.vo.overview.MailCheckSplashedVo;
import cn.szhg.smartbrain.modeling.dto.mail.MailCrossBorderFocusRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.enums.ParamsType;
import cn.szhg.smartbrain.modeling.entity.mail.MailCrossBorderFocusEntity;
import cn.szhg.smartbrain.modeling.entity.utils.ActiveListByCodeUtils;
import cn.szhg.smartbrain.modeling.entity.utils.AssignValuesBasedOnTimeUtils;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.MailCrossBorderFocusMapper;
import cn.szhg.smartbrain.modeling.service.MailCrossBorderFocusService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.mail.MailCrossBorderFocusVo;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

import static cn.szhg.smartbrain.modeling.entity.utils.CheckStatisticsUtils.splitAndAddOnlyNameMail;


@Service
@Slf4j
@RequiredArgsConstructor
public class MailCrossBorderFocusServiceImpl implements MailCrossBorderFocusService {

    private final MailCrossBorderFocusMapper mailCrossBorderFocusMapper;
    private final MailFacadeService mailFacadeService;
    private final ActiveListByCodeUtils activeListByCodeUtils;


    @Override
    public Page<MailCrossBorderFocusVo> queryMailCrossBorderFocus(Page<MailCrossBorderFocusRequestDto> page, MailCrossBorderFocusRequestDto mailCrossBorderFocusRequestDto) {
        List<String> customsCodeList = activeListByCodeUtils.getCustomsAuth();
        List<String> activeList = activeListByCodeUtils.getActiveListByCode(mailCrossBorderFocusRequestDto.getActive());
        if (CollUtil.isNotEmpty(activeList)){
            return mailCrossBorderFocusMapper.queryMailCrossBorderFocusOther(page,mailCrossBorderFocusRequestDto,activeList,customsCodeList);
        }else {
            return mailCrossBorderFocusMapper.queryMailCrossBorderFocus(page, mailCrossBorderFocusRequestDto,customsCodeList);
        }
    }

    @Override
    public DataTopVo getMailCrossBorderFocusTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(mailCrossBorderFocusMapper.selectCount(
                    new LambdaQueryWrapper<MailCrossBorderFocusEntity>()
                            .eq(MailCrossBorderFocusEntity::getActive, 1)
            ));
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
        MailCrossBorderFocusEntity mailCrossBorderFocusEntity = mailCrossBorderFocusMapper.selectById(problemId);

        AllCluesEntity allCluesEntityNew = new AllCluesEntity(mailCrossBorderFocusEntity.getCustomsCode(),mailCrossBorderFocusEntity.getActive(),modelCode, problemId, operateReason, handleTime, handlePerson);

        allCluesEntityNew.setIEFlag(mailCrossBorderFocusEntity.getIEFlag());
        allCluesEntityNew.setEntityName(mailCrossBorderFocusEntity.getMailObject());
        allCluesEntityNew.setEntityType(ParamsType.MAIL.getCode());
        allCluesEntityNew.setAscription(mailCrossBorderFocusEntity.getCheckMan());
        allCluesEntityNew.setStartTime(mailCrossBorderFocusEntity.getStartTime());
        allCluesEntityNew.setEndTime(mailCrossBorderFocusEntity.getEndTime());

        return allCluesEntityNew;
    }

    @Override
    public List<MailDetailResponseLocalVo> queryMailCrossBorderFocusDetail(CheckDetailRequestDto checkDetailRequestDto) {
        return CheckDetailConvertor.INSTANCE.mapMailCheckDetailToVo(mailFacadeService.selectMailFocusDetail(checkDetailRequestDto).getDatas());
    }

    @Override
    public List<MailFocusStatisticsVo> queryMailFocusStatistics(CheckDetailRequestDto checkDetailRequestDto) {
        return mailFacadeService.selectMailFocusStatistics(checkDetailRequestDto).getDatas();
    }

    @Override
    public MailCheckSplashedVo queryMailFocusSplashed(CheckDetailRequestDto checkDetailRequestDto) {
        List<MailDetailResponseVo> mailDetailResponseVos = mailFacadeService.selectMailFocusDetail(checkDetailRequestDto).getDatas();
        if (CollUtil.isNotEmpty(mailDetailResponseVos)){
            List<MailDetailResponseLocalVo> mailDetailResponseLocalVo = CheckDetailConvertor.INSTANCE.mapMailCheckDetailToVo(mailDetailResponseVos);
            List<MailDetailResponseLocalVo> mailDetailResponseLocalVoList = splitAndAddOnlyNameMail(mailDetailResponseLocalVo);

            /* 按照查验时间进行分配*/
            for (MailDetailResponseLocalVo vo : mailDetailResponseLocalVoList) {
                vo.setScatterTime(vo.getCheckDate());
                vo.setScatterYaxis(vo.getDeclPort()+"-"+vo.getDeptName()+"-"+vo.getOnlyPerson());
            }

            /* 封装返回结果*/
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

    @Override
    public MailDataVO getMailOverview(String id, String modelCode) {
        MailCrossBorderFocusEntity mailCrossBorderFocusEntity = mailCrossBorderFocusMapper.selectById(id);
        if (ObjectUtil.isNull(mailCrossBorderFocusEntity)) {
            log.info("获取邮件查验集中度总览数据为空！");
            return new MailDataVO();
        }
        CheckDetailRequestDto checkDetailRequestDto = new CheckDetailRequestDto(mailCrossBorderFocusEntity.getMailObject(),null,
                null,null,mailCrossBorderFocusEntity.getIEFlag(),
                mailCrossBorderFocusEntity.getCheckDept(),null,mailCrossBorderFocusEntity.getCustomsCode(),
                mailCrossBorderFocusEntity.getStartTime(),mailCrossBorderFocusEntity.getEndTime(),modelCode);
        MailDataVO mailDataVO = new MailDataVO();
        mailDataVO.setMailFocusStatisticsVos(queryMailFocusStatistics(checkDetailRequestDto));
        mailDataVO.setMailCheckSplashedVo(queryMailFocusSplashed(checkDetailRequestDto));
        return mailDataVO;
    }
}
