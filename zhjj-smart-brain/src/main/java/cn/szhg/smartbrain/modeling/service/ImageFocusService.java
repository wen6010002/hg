package cn.szhg.smartbrain.modeling.service;


import cn.szhg.api.admin.response.data.UserInfo;
import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.api.smartbrain.vo.overview.CheckSplashedVo;
import cn.szhg.api.smartbrain.vo.overview.CheckStatisticsVo;
import cn.szhg.smartbrain.modeling.dto.image.ImageFocusRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.api.smartbrain.vo.executiveTrace.ImageDataVO;
import cn.szhg.smartbrain.modeling.vo.image.ImageFocusVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;
import java.util.List;

public interface ImageFocusService {
    /**
     * 审像查验集中度列表页
     * @param page 分页参数
     * @param ImageFocusRequestDto 审像查验集中度列表页入参
     * @return 审像查验集中度列表页回参
     */
    Page<ImageFocusVo> queryImageFocus(Page<ImageFocusRequestDto> page, ImageFocusRequestDto ImageFocusRequestDto);

    /**
     * 审像查验集中度顶部数量统计
     * @return 模型顶部数量统计
     */
    DataTopVo getImageFocusTop();

    /**
     *获取审像集中度模型的具体实体，添加到总记录表中
     * @param modelCode 模型代码
     * @param problemId 问题ID
     * @param operateReason 操作原因
     * @param handleTime 处理时间
     * @param handlePerson 处理人
     * @return 模型实体
     */
    AllCluesEntity createImageEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);

    /**
     * 审像查验集中度详情页
     * @param checkDetailRequestDto 货运查验监督统一入参
     * @return 货运查验统一回参
     */
    List<CheckDetailResponseVo> queryImageFocusDetail(CheckDetailRequestDto checkDetailRequestDto);

    /**
     * 审像集中度总览页-查验/审批统计
     * @param checkDetailRequestDto 货运查验监督统一入参
     * @return 货运查验审批信息统计
     */
    List<CheckStatisticsVo> queryImageFocusStatistics(CheckDetailRequestDto checkDetailRequestDto);

    /**
     * 审像集中度总览页-查验分布散点
     * @param checkDetailRequestDto 货运查验监督统一入参
     * @return 货运查验模型散点回参
     */
    CheckSplashedVo queryImageFocusSplashed(CheckDetailRequestDto checkDetailRequestDto);

    /**
     *获取关员信息
     * @return 关员信息
     */
    List<UserInfo> selectUserInfo();


    /**
     * 获取审像集中度总览页所需参数+总览页全部数据
     * @param id 线索号
     * @return 总览页参数
     */
    ImageDataVO getImageOverview(String id, String modelCode);
}
