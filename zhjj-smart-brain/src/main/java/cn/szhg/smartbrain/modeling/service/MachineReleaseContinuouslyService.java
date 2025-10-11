package cn.szhg.smartbrain.modeling.service;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.smartbrain.modeling.dto.image.MachineReleaseContinuouslyRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.api.smartbrain.vo.overview.CheckCustomInformationVo;
import cn.szhg.api.smartbrain.vo.overview.CheckSplashedVo;
import cn.szhg.api.smartbrain.vo.overview.MachineReleaseStatisticsVo;
import cn.szhg.api.smartbrain.vo.executiveTrace.ImageDataVO;
import cn.szhg.smartbrain.modeling.vo.image.MachineReleaseContinuouslyDetailVo;
import cn.szhg.smartbrain.modeling.vo.image.MachineReleaseContinuouslyVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;
import java.util.List;

public interface MachineReleaseContinuouslyService {
    /**
     *审像退改列表页
     * @param page 分页参数
     * @param MachineReleaseContinuouslyRequestDto 机检连续直放模型入参
     * @return 机检连续直放模型回参
     */
    Page<MachineReleaseContinuouslyVo> queryMachineReleaseContinuously(Page<MachineReleaseContinuouslyRequestDto> page, MachineReleaseContinuouslyRequestDto MachineReleaseContinuouslyRequestDto);

    /**
     * 审像退改顶部数量统计
     * @return 模型顶部数量统计
     */
    DataTopVo getMachineReleaseContinuouslyTop();

    /**
     *获取机检连续直放模型的具体实体，添加到总记录表中
     * @param modelCode 模型代码
     * @param problemId 问题ID
     * @param operateReason 操作原因
     * @param handleTime 处理时间
     * @param handlePerson 处理人
     * @return 模型实体
     */
    AllCluesEntity createMaReEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);

    /**
     * 机检连续直放详情页
     * @param id 线索号
     * @return 机检连续直放模型详细回参
     */
    List<MachineReleaseContinuouslyDetailVo> queryMachineReleaseContinuouslyDetail(String id);

    /**
     * 机检连续直放总览页-查验/审批统计
     * @param checkDetailRequestDto 货运查验监督统一入参
     * @return 机检连续直放查验审批信息统计
     */
    List<MachineReleaseStatisticsVo> queryMacReleaseStatistics(CheckDetailRequestDto checkDetailRequestDto);

    /**
     *机检连续直放总览页-查验分布散点
     * @param checkDetailRequestDto 货运查验监督统一入参
     * @return 货运查验模型散点回参
     */
    CheckSplashedVo queryMacReleaseSplashed(CheckDetailRequestDto checkDetailRequestDto);

    /**
     * 机检连续直放总览页-基础信息统计
     * @param checkDetailRequestDto 货运查验监督统一入参
     * @return 货运查验基础信息统计
     */
    CheckCustomInformationVo queryMacReleaseCustomInformation(CheckDetailRequestDto checkDetailRequestDto);

    /**
     * 获取机检连续直放总览页所需参数+总览页全部数据
     * @param id 线索号
     * @return 总览页参数
     */
    ImageDataVO getMaReOverview(String id, String modelCode);
}
