package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.dto.inspect.CheckExceptionOperateRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.inspect.CheckExceptionOperateVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;

public interface CheckExceptionOperateService {

    /**
     * 检查异常操作页
     * @param page 分页参数
     * @param CheckExceptionOperateRequestDto   检查实体
     * @return   检查实体
     */
    Page<CheckExceptionOperateVo> queryCheckExceptionOperate(Page<CheckExceptionOperateRequestDto> page, CheckExceptionOperateRequestDto CheckExceptionOperateRequestDto);

    /**
     * 稽查异常操作顶部数量统计
     * @return  模型顶部数量
     */
    DataTopVo getCheckExceptionOperateTop();

    /**
     * 获取不同模型的具体实体，添加到总记录表中
     * @param modelCode  模型代码
     * @param problemId  问题Id
     * @param operateReason 操作理由
     * @param handleTime   提交时间
     * @param handlePerson  提交人
     * @return 线索实体
     */
    AllCluesEntity createExceptionEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);
}
