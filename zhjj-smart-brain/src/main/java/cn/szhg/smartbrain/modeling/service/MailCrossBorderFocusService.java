package cn.szhg.smartbrain.modeling.service;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.mail.MailDetailResponseLocalVo;
import cn.szhg.api.customsbusiness.vo.mail.MailFocusStatisticsVo;
import cn.szhg.api.smartbrain.vo.overview.MailCheckSplashedVo;
import cn.szhg.smartbrain.modeling.dto.mail.MailCrossBorderFocusRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.api.smartbrain.vo.executiveTrace.MailDataVO;
import cn.szhg.smartbrain.modeling.vo.mail.MailCrossBorderFocusVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;
import java.util.List;

public interface MailCrossBorderFocusService {
    /**
     * 邮件查验集中度列表页
     * @param page 分页参数
     * @param MailCrossBorderFocusRequestDto 邮件查验集中度模型入参
     * @return 邮件查验集中度模型出参
     */
    Page<MailCrossBorderFocusVo> queryMailCrossBorderFocus(Page<MailCrossBorderFocusRequestDto> page, MailCrossBorderFocusRequestDto MailCrossBorderFocusRequestDto);

    /**
     * 邮件查验集中度顶部数量统计
     * @return 模型顶部数量统计
     */
    DataTopVo getMailCrossBorderFocusTop();

    /**
     *获取邮件查验集中度模型的具体实体，添加到总记录表中
     * @param modelCode 模型代码
     * @param problemId 问题ID
     * @param operateReason 操作原因
     * @param handleTime 处理时间
     * @param handlePerson 处理人
     * @return 模型实体
     */
    AllCluesEntity createMailEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);

    /**
     *邮件查验集中度详情页
     * @param checkDetailRequestDto 货运查验监督统一入参
     * @return 邮件查验回参
     */
    List<MailDetailResponseLocalVo> queryMailCrossBorderFocusDetail(CheckDetailRequestDto checkDetailRequestDto);

    /**
     * 邮件查验集中度总览页-查验/审批统计
     * @param checkDetailRequestDto 货运查验监督统一入参
     * @return 邮件查验审批信息统计
     */
    List<MailFocusStatisticsVo> queryMailFocusStatistics(CheckDetailRequestDto checkDetailRequestDto);

    /**
     *邮件查验集中度总览页-查验分布散点
     * @param checkDetailRequestDto 货运查验监督统一入参
     * @return 邮件查验模型散点回参
     */
    MailCheckSplashedVo queryMailFocusSplashed(CheckDetailRequestDto checkDetailRequestDto);


    /**
     * 获取邮件查验集中度总览页所需参数+总览页全部数据
     * @param id 线索号
     * @return 总览页参数
     */
    MailDataVO getMailOverview(String id, String modelCode);
}
