package cn.szhg.smartbrain.modeling.service;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.check.FinalClearanceRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.FinalClearanceVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;
import java.util.List;

public interface FinalClearanceService {
    /**
     * 结关放行列表页
     * @param page 分页详情
     * @param FinalClearanceRequestDto 报告未出结关放行模型入参
     * @return 报告未出结关放行模型出参
     */
    Page<FinalClearanceVo> queryFinalClearance(Page<FinalClearanceRequestDto> page, FinalClearanceRequestDto FinalClearanceRequestDto);

    /**
     * 结关放行顶部数量统计
     * @return 模型顶部数量统计
     */
    DataTopVo getFinalClearanceTop();

    /**
     * 获取报告未出结关放行模型的具体实体，添加到总记录表中
     * @param modelCode 模型编码
     * @param problemId 问题ID
     * @param operateReason 操作原因
     * @param handleTime 处理时间
     * @param handlePerson 处理人
     * @return 报告未出结关放行模型实体
     */
    AllCluesEntity createFinalEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);

    /**
     * 结关放行详情页
     * @param checkDetailRequestDto 货运查验监督统一入参
     * @return 货运查验统一回参
     */
    List<CheckDetailResponseVo> queryFinalClearanceDetail(CheckDetailRequestDto checkDetailRequestDto);
}
