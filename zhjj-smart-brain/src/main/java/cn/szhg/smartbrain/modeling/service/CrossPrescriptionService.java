package cn.szhg.smartbrain.modeling.service;


import cn.szhg.api.customsbusiness.dto.cross.CrossDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.cross.CrossGoodsDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.cross.CrossPrescriptionDetailResponse;
import cn.szhg.api.customsbusiness.vo.cross.CrossPrescriptionDetailResponseVo;
import cn.szhg.base.response.PageResponse;
import cn.szhg.smartbrain.modeling.dto.cross.CrossPrescriptionRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.cross.CrossPrescriptionVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;

public interface CrossPrescriptionService {

    /**
     * 电商查验时效列表页
     * @param page 分页参数
     * @param CrossPrescriptionRequestDto 电商查验时效分析模型入参
     * @return 电商查验时效分析模型回参
     */
    Page<CrossPrescriptionVo> queryCrossPrescription(Page<CrossPrescriptionRequestDto> page, CrossPrescriptionRequestDto CrossPrescriptionRequestDto);

    /**
     * 电商查验时效顶部数量统计
     * @return 模型顶部数量统计
     */
    DataTopVo getCrossPrescriptionTop();

    /**
     * 获取电商查验时效分析模型的具体实体，添加到总记录表中
     * @param modelCode 模型代码
     * @param problemId 问题Id
     * @param operateReason 操作原因
     * @param handleTime 提交时间
     * @param handlePerson 提交人
     * @return 电商查验时效模型实体
     */
    AllCluesEntity createPrescriptionEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);

    /**
     * 电商查验时效详情页
     * @param crossDetailRequestDto 跨境电商监督统一入参
     * @return 跨境电商查验时效详情回参
     */
    CrossPrescriptionDetailResponse queryCrossPrescriptionDetail(CrossDetailRequestDto crossDetailRequestDto);

    /**
     * 电商查验时效列表详情页
     * @param crossDetailRequestDto  跨境电商监督统一入参
     * @return 跨境电商查验时效详情回参
     */
    PageResponse<CrossPrescriptionDetailResponseVo> pageCrossPrescriptionDetail(CrossDetailRequestDto crossDetailRequestDto);

    /**
     * 电商商品详情页
     * @param crossDetailRequestDto 跨境电商监督统一入参
     * @return 跨境电商查验时效详情回参
     */
    PageResponse<CrossGoodsDetailResponseVo> pageCrossGoodsDetail(CrossDetailRequestDto crossDetailRequestDto);


    /**
     * 获取电商查验时效总览页所需参数+总览页数据
     * @param id 线索号
     * @return 总览页参数
     */
    PageResponse<CrossPrescriptionDetailResponseVo> getCrossModelOverview(String id);
}
