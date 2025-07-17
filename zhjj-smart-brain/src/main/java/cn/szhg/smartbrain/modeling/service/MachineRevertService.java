package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.dto.image.MachineRevertRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.image.MachineRevertDetailVo;
import cn.szhg.smartbrain.modeling.vo.image.MachineRevertVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;
import java.util.List;

public interface MachineRevertService {
    /**
     * 审像退改列表页
     * @param page 分页参数
     * @param MachineRevertRequestDto 审像退改入参
     * @return 审像退改回参
     */
    Page<MachineRevertVo> queryMachineRevert(Page<MachineRevertRequestDto> page, MachineRevertRequestDto MachineRevertRequestDto);

    /**
     * 审像退改顶部数量统计
     * @return 模型顶部数量统计
     */
    DataTopVo getMachineRevertTop();

    /**
     *获取审像退改模型的具体实体，添加到总记录表中
     * @param modelCode 模型代码
     * @param problemId 问题ID
     * @param operateReason 操作原因
     * @param handleTime 处理时间
     * @param handlePerson 处理人
     * @return 模型实体
     */
    AllCluesEntity createMaupEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);

    /**
     * 审像退改详情页
     * @param id 线索号
     * @return 审像退改详细回参
     */
    List<MachineRevertDetailVo> queryMachineRevertDetail(String id);
}
