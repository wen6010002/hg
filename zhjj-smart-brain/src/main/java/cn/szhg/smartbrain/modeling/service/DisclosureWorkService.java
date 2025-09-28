package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.dto.inspect.DisclosureWorkRequestDto;
import cn.szhg.api.customsbusiness.dto.travel.TravelDetailRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.inspect.DisclosureWorkVo;
import cn.szhg.api.smartbrain.vo.DisclosureWorkDetailVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;

public interface DisclosureWorkService {

    /**
     * 主动披露稽查列表页
     * @param page  分页参数
     * @param DisclosureWorkRequestDto 主动披露入参
     * @return 主动披露回参
     */
    Page<DisclosureWorkVo> queryDisclosureWork(Page<DisclosureWorkRequestDto> page, DisclosureWorkRequestDto DisclosureWorkRequestDto);

    /**
     * 主动披露稽查顶部数量统计
     * @return  模型顶部数量统计
     */
    DataTopVo getDisclosureWorkTop();

    /**
     * 取主动披露稽查分析模型的具体实体，添加到总记录表中
     * @param modelCode 模型代码
     * @param problemId 问题Id
     * @param operateReason 操作理由
     * @param handleTime 提交时间
     * @param handlePerson 提交人
     * @return 主动披露模型实体
     */
    AllCluesEntity createDisclosureEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);

    /**
     * 主动披露稽查详情页
     * @param travelDetailRequestDto  旅检监督统一入参
     * @return 主动披露稽查分析模型回参
     */
    DisclosureWorkDetailVo queryDisclosureWorkDetail(TravelDetailRequestDto travelDetailRequestDto);


    /**
     * 主动披露详情页参数所需参数
     * @param id 线索号
     * @return 详情数据
     */
    TravelDetailRequestDto getDisclosureOverviewRequest(String id);
}
