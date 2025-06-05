package cn.szhg.api.customsbusiness.service;



import cn.szhg.api.entity.CheckDetailGoodsVo;
import cn.szhg.api.entity.CheckDetailRequestDto;

import java.util.List;

/**
 * @author taosen
 */
public interface CheckFacadeService {


    /**
     *固定查询模型监管人数
     * @return 人数
     */
    Integer selectPersonName();

    /**
     * 连续跟科详情页
     *
     * @return
     */
     List<CheckDetailGoodsVo>   getDetail(CheckDetailRequestDto checkDetailRequestDto);


}
