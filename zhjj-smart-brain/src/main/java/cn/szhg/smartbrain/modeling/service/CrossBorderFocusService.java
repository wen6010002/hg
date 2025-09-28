package cn.szhg.smartbrain.modeling.service;


import cn.szhg.api.customsbusiness.dto.cross.CrossDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.cross.CrossFocusDetailResponseVo;
import cn.szhg.api.smartbrain.vo.overview.CrossCheckSplashedVo;
import cn.szhg.smartbrain.modeling.dto.cross.CrossBorderFocusRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.cross.CrossBorderFocusVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;
import java.util.List;

public interface CrossBorderFocusService {

    /**
     * 电商查验集中度列表页
     * @param page 分页参数
     * @param CrossBorderFocusRequestDto 电商查验集中度模型入参
     * @return 电商查验集中度模型回参
     */
    Page<CrossBorderFocusVo> queryCrossBorderFocus(Page<CrossBorderFocusRequestDto> page, CrossBorderFocusRequestDto CrossBorderFocusRequestDto);

    /**
     * 电商查验集中度顶部数量统计
     * @return 模型顶部数量统计
     */
    DataTopVo getCrossBorderFocusTop();

    /**
     *  获取电商查验模型的具体实体，添加到总记录表中
     * @param modelCode 模型代码
     * @param problemId  问题ID
     * @param operateReason 操作原因
     * @param handleTime 提交时间
     * @param handlePerson 提交人
     * @return 电商模型实体
     */
    AllCluesEntity createBorderEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);

    /**
     * 电商查验集中度详情页
     * @param crossDetailRequestDto 跨境电商监督统一入参
     * @return 跨境电商查验集中度详情回参
     */
    List<CrossFocusDetailResponseVo> queryCrossBorderFocusDetail(CrossDetailRequestDto crossDetailRequestDto);

    /**
     * 跨境电商查验集中度总览页-查验分布散点
     * @param crossDetailRequestDto 跨境电商监督统一入参
     * @return 跨境电商查验模型散点回参
     */
    CrossCheckSplashedVo queryCrossBorderFocusSplashed(CrossDetailRequestDto crossDetailRequestDto);


    /**
     * 获取电商集中度总览页所需参数
     * @param id 线索号
     * @return 总览页参数
     */
    CrossDetailRequestDto getBorderOverviewRequest(String id);
}
