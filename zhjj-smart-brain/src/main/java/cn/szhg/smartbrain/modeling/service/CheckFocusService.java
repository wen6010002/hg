package cn.szhg.smartbrain.modeling.service;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.api.smartbrain.vo.overview.*;
import cn.szhg.smartbrain.modeling.dto.check.CheckFocusRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.CheckFocusVo;
import cn.szhg.api.smartbrain.vo.executiveTrace.CheckFocusDataVO;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;
import java.util.List;

public interface CheckFocusService {


    /**
     * 查验集中度列表页
     * @param page 分页参数
     * @param checkFocusRequestDto 监管实体
     * @return 关区查验
     */
    Page<CheckFocusVo> queryCheckFocus(Page<CheckFocusRequestDto> page, CheckFocusRequestDto checkFocusRequestDto);

    /**
     * 查验集中度数量统计
     * @return 模型顶部数量统计
     */
    DataTopVo getCheckFocusTop();

    /**
     * 获取不同模型的具体实体，添加到总记录表中
     * @param modelCode 模型代码
     * @param problemId 问题ID
     * @param operateReason   操作理由
     * @param handleTime    提交时间
     * @param handlePerson  提交人
     * @return 线索实体
     */
    AllCluesEntity createCheckEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime,String handlePerson);

    /**
     * 查验集中度详情页
     * @param checkDetailRequestDto 货运监督查验统一入参
     * @return 货运查验统一回参
     */
    List<CheckDetailResponseVo> queryCheckFocusDetail(CheckDetailRequestDto checkDetailRequestDto);

    List<VirtualLocalVo> queryCheckFocusVirtual(CheckDetailRequestDto checkDetailRequestDto);

    List<CheckStatisticsVo> queryCheckStatistics(CheckDetailRequestDto checkDetailRequestDto);

    CheckSplashedVo queryCheckFocusSplashed(CheckDetailRequestDto checkDetailRequestDto);

    CheckCustomInformationVo queryCheckFocusCustomInformation(CheckDetailRequestDto checkDetailRequestDto);

    CheckReassignmentVo queryReassignment(CheckDetailRequestDto checkDetailRequestDto);

    List<CheckInsApprovalVo>  queryCheckFocusInsApproval(CheckDetailRequestDto checkDetailRequestDto);

    /**
     * 获取查验集中度总览页所需参数+总览页数据
     * @param id 线索号
     * @return 总览页参数
     */
    CheckFocusDataVO getCheckOverview(String id, String modelCode);
}
