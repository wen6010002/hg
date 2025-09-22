package cn.szhg.profile.domain.service.personal;

import cn.szhg.profile.vo.personal.integrity.*;

import java.util.List;

/**
 * 数字画像-执纪监察情况-服务接口
 * 定义了个人廉政档案中执纪监察相关数据的查询接口
 *
 * @author jinwuang
 */
public interface IntegrityService {

    /**
     * 获取个人执纪监察情况统计信息
     * 包括信访举报、问题线索、党纪处分、问责情况等综合数据
     *
     * @param code 关员编号
     * @return 执纪监察情况统计信息
     */
    IntegrityNumVO getIntegrity(String code);

    /**
     * 获取信访举报详情列表
     * 查询指定关员的所有信访举报记录详情
     *
     * @param code 关员编号
     * @return 信访举报详情列表
     */
    List<PetitionInfoVO> getPetitionInfo(String code);

    /**
     * 获取问题线索详情列表
     * 查询指定关员的所有问题线索记录详情
     *
     * @param code 关员编号
     * @return 问题线索详情列表
     */
    List<ClueInfoVO> getClueInfo(String code);

    /**
     * 获取党纪处分详情列表
     * 查询指定关员的所有党纪处分记录详情
     *
     * @param code 关员编号
     * @return 党纪处分详情列表
     */
    List<PunishVO> getTitleInfo(String code);

    /**
     * 获取党纪处分详情列表（另一种分类）
     * 查询指定关员的党纪处分记录详情，可能按不同维度分类
     *
     * @param code 关员编号
     * @return 党纪处分详情列表
     */
    List<PunishVO> listParty(String code);

    /**
     * 获取问责情况详情列表
     * 查询指定关员的所有问责记录详情
     *
     * @param code 关员编号
     * @return 问责情况详情列表
     */
    List<AskDutyInfoVO> getAskDutyInfo(String code);
}
