package cn.szhg.api.customsbusiness.service;


import cn.szhg.api.customsbusiness.domain.entity.CrossFocusDetail;
import cn.szhg.api.customsbusiness.dto.cross.CrossDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.cross.CrossGoodsDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.cross.CrossPrescriptionDetailResponse;
import cn.szhg.api.customsbusiness.vo.cross.CrossPrescriptionDetailResponseVo;
import cn.szhg.base.response.MultiResponse;
import cn.szhg.base.response.PageResponse;
import cn.szhg.base.response.SingleResponse;


/**
 * @author taosen
 */
public interface CrossFacadeService {


    /**
     * 获取跨境电商查验集中度模型详情数据
     */
    MultiResponse<CrossFocusDetail> selectCrossFocusDetail(CrossDetailRequestDto crossDetailRequestDto);


    /**
     * 获取跨境电商查验时效分析模型详情数据
     * return 详情列表 列表条数
     */
    SingleResponse<CrossPrescriptionDetailResponse> selectCrossPrescriptionDetail(CrossDetailRequestDto crossDetailRequestDto);


    /**
     * 获取跨境电商查验时效分析模型列表详情数据
     */
    PageResponse<CrossPrescriptionDetailResponseVo> selectCrossPrescriptionDetailPage(CrossDetailRequestDto crossDetailRequestDto);


    /**
     * 获取跨境电商商品列表详情数据
     */
    PageResponse<CrossGoodsDetailResponseVo> selectCrossGoodsDetail(CrossDetailRequestDto crossDetailRequestDto);

}
