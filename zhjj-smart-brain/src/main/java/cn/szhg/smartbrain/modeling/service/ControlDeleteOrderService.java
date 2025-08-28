package cn.szhg.smartbrain.modeling.service;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.smartbrain.modeling.dto.check.ControlDeleteOrderRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.szhg.smartbrain.modeling.vo.check.ControlDeleteOrderDetailVo;
import cn.szhg.smartbrain.modeling.vo.check.ControlDeleteOrderVo;

import java.time.LocalDateTime;

public interface ControlDeleteOrderService {
    /**
     * 解控前删单列表页
     * @param page 分页参数
     * @param controlDeleteOrderRequestDto 解控前删单实体
     * @return  解控前删单模型回参
     */
    Page<ControlDeleteOrderVo> queryControlDeleteOrder(Page<ControlDeleteOrderRequestDto> page, ControlDeleteOrderRequestDto controlDeleteOrderRequestDto);

    /**
     * 解控前删单顶部数量统计
     * @return 模型顶部数量统计
     */
    DataTopVo getControlDeleteOrderTop();

    /**
     * 获取不同模型的具体实体，添加到总记录表中
     * @param modelCode 模型代码
     * @param problemId 问题Id
     * @param operateReason 操作理由
     * @param handleTime 提交时间
     * @param handlePerson 提交人
     * @return 模型实体
     */
    AllCluesEntity createConDelEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);

    /**
     * 解控删单详情页
     * @param checkDetailRequestDto 货运查验监督统一入参
     * @return 解控前删单回参
     */
    ControlDeleteOrderDetailVo queryControlDeleteOrderDetail(CheckDetailRequestDto checkDetailRequestDto);

}
