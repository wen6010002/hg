package cn.szhg.profile.domain.service.personal;

import cn.szhg.profile.vo.personal.integrity.*;

import java.util.List;

/**
 * 数字画像-执纪监察情况-服务接口
 *
 * @author jinwuang
 */
public interface IntegrityService {

    /**
     * 数字画像-执纪监察情况
     *
     * @param code 关号
     */
    IntegrityNumVO getIntegrity(String code);

    /**
     * 信访举报详情
     */
    List<PetitionInfoVO> getPetitionInfo(String code);

    /**
     * 问题线索详情
     */
    List<ClueInfoVO> getClueInfo(String code);

    /**
     * 党纪处分详情
     */
    List<PunishVO> getTitleInfo(String code);


    /**
     * 党纪处分详情
     */
    List<PunishVO> listParty(String code);

    /**
     * 问责情况详情
     */
    List<AskDutyInfoVO> getAskDutyInfo(String code);
}
