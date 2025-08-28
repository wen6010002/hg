package cn.szhg.api.customsbusiness.service;


import cn.szhg.api.customsbusiness.dto.cross.CrossDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.cross.CrossFocusDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.cross.CrossGoodsDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.cross.CrossPrescriptionDetailResponse;
import cn.szhg.api.customsbusiness.vo.cross.CrossPrescriptionDetailResponseVo;
import cn.szhg.base.response.PageResponse;

import java.util.List;

/**
 * @author taosen
 */
public interface CrossFacadeService {


    /**
     * 获取跨境电商查验集中度模型详情数据
     */
    List<CrossFocusDetailResponseVo> selectCrossFocusDetail(CrossDetailRequestDto crossDetailRequestDto);


    /**
     * 获取跨境电商查验时效分析模型详情数据
     * return 详情列表 列表条数
     */
    CrossPrescriptionDetailResponse selectCrossPrescriptionDetail(CrossDetailRequestDto crossDetailRequestDto);


    /**
     * 获取跨境电商查验时效分析模型列表详情数据
     */
    PageResponse<CrossPrescriptionDetailResponseVo> selectCrossPrescriptionDetailPageResponse(PageResponse<CrossDetailRequestDto> PageResponse, CrossDetailRequestDto crossDetailRequestDto);


    /**
     * 获取跨境电商商品列表详情数据
     */
    PageResponse<CrossGoodsDetailResponseVo> selectCrossGoodsDetail(PageResponse<CrossDetailRequestDto> PageResponse, CrossDetailRequestDto crossDetailRequestDto);

}
