package cn.szhg.smartbrain.modeling.service;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.check.ModifyDistributionFocusRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.ModifyDistributionFocusVo;
import cn.szhg.api.smartbrain.vo.overview.CheckCustomInformationVo;
import cn.szhg.api.smartbrain.vo.overview.CheckInsApprovalVo;
import cn.szhg.api.smartbrain.vo.overview.CheckSplashedVo;
import cn.szhg.api.smartbrain.vo.overview.VirtualLocalVo;
import cn.szhg.api.smartbrain.vo.executiveTrace.CheckFocusDataVO;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;
import java.util.List;

public interface ModifyDistributionFocusService {

    /**
     *查验改派集中度列表页
     * @param page 分页参数
     * @param modifyDistributionFocusRequestDto 查验改派集中度模型入参
     * @return 查验改派集中度模型出参
     */
    Page<ModifyDistributionFocusVo> queryModifyDistributionFocus(Page<ModifyDistributionFocusRequestDto> page, ModifyDistributionFocusRequestDto modifyDistributionFocusRequestDto);

    /**
     *查验改派集中度顶部数量统计
     * @return  模型顶部数量统计
     */
    DataTopVo getModifyDistributionFocusTop();

    /**
     *获取查验改派集中度模型的具体实体，添加到总记录表中
     * @param modelCode 模型代码
     * @param problemId 问题ID
     * @param operateReason 操作原因
     * @param handleTime 处理时间
     * @param handlePerson 处理人
     * @return 模型实体
     */
    AllCluesEntity createModifyEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);

    /**
     * 查验集中度改派详情页
     * @param checkDetailRequestDto 货运查验监督统一入参
     * @return 货运查验统一回参
     */
    List<CheckDetailResponseVo> queryModifyDistributionFocusDetail(CheckDetailRequestDto checkDetailRequestDto);

    /**
     * 查验集中度改派总览页-虚拟实体信息（若存在）
     * @param checkDetailRequestDto 货运查验监督统一入参
     * @return 虚拟实体统一回参
     */
    List<VirtualLocalVo> queryModifyDistributionFocusVirtual(CheckDetailRequestDto checkDetailRequestDto);

    /**
     *查验集中度改派总览页-查验分布散点
     * @param checkDetailRequestDto 货运查验监督统一入参
     * @return 货运查验模型散点回参
     */
    CheckSplashedVo queryModifyDistributionFocusSplashed(CheckDetailRequestDto checkDetailRequestDto);

    /**
     * 查验集中度改派总览页-基础信息统计
     * @param checkDetailRequestDto 货运查验监督统一入参
     * @return 货运查验基础信息统计
     */
    CheckCustomInformationVo queryModifyDistributionFocusCustomInformation(CheckDetailRequestDto checkDetailRequestDto);

    /**
     * 查验集中度改派总览页-查验审批分布
     * @param checkDetailRequestDto 货运查验监督统一入参
     * @return 货运查验审批分布统计
     */
    List<CheckInsApprovalVo> queryModifyDistributionFocusInsApproval(CheckDetailRequestDto checkDetailRequestDto);


    /**
     * 获取查验改派集中度总览页所需参数+总览页全部数据
     * @param id 线索号
     * @return 总览页参数
     */
    CheckFocusDataVO getModifyOverview(String id, String modelCode);
}
