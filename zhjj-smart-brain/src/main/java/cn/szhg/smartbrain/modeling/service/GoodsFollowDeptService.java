package cn.szhg.smartbrain.modeling.service;

import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.check.GoodsFollowDeptRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckCustomInformationVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.GoodsFollowDeptCustomStatisticsVo;
import cn.szhg.smartbrain.modeling.vo.check.GoodsFollowDeptVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckSplashedVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;
import java.util.List;


public interface GoodsFollowDeptService {
    /**
     * 连续跟科列表页
     * @param page 分页参数
     * @param goodsFollowDeptRequestDto 连续跟科模型入参
     * @return 连续跟科模型出参
     */
    Page<GoodsFollowDeptVo> queryGoodsFollowDept(Page<GoodsFollowDeptRequestDto> page, GoodsFollowDeptRequestDto goodsFollowDeptRequestDto);

    /**
     * 连续跟科顶部数量统计
     * @return 模型数量
     */
    DataTopVo getGoodsFollowDeptTop();

    /**
     * 获取连续跟科模型的具体实体，添加到总记录表中
     * @param modelCode 模型编号
     * @param problemId 问题ID
     * @param operateReason 操作原因
     * @param handleTime 提交时间
     * @param handlePerson 提交人
     * @return 模型实体
     */
    AllCluesEntity createGoodsEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime,String handlePerson);

    /**
     * 连续跟科详情页
     * @param checkDetailRequestDto 货运查验监督统一入参
     * @return 货运查验统一回参
     */
    List<CheckDetailResponseVo> queryGoodsFollowDeptDetail(CheckDetailRequestDto checkDetailRequestDto);

    /**
     * 连续跟科总览页-通关统计
     * @param checkDetailRequestDto 货运查验监督统一入参
     * @return  连续跟科模型
     */
    List<GoodsFollowDeptCustomStatisticsVo> queryGoodsFollowDeptCustomStatistics(CheckDetailRequestDto checkDetailRequestDto);

    /**
     * 连续跟科总览页-通关分布散点
     * @param checkDetailRequestDto 货运查验监督统一入参
     * @return 货运查验模型散点回参
     */
    CheckSplashedVo queryGoodsFollowDeptSplashed(CheckDetailRequestDto checkDetailRequestDto);

    /**
     * 连续跟科总览页-基础信息统计
     * @param checkDetailRequestDto 货运查验监督统一入参
     * @return 货运查验基础信息统计
     */
    CheckCustomInformationVo queryGoodsFollowDeptCustomInformation(CheckDetailRequestDto checkDetailRequestDto);
}
