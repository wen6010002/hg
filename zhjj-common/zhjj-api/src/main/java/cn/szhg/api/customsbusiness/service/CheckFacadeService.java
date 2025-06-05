package cn.szhg.api.customsbusiness.service;



import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;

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
     * @return
     */
     List<CheckDetailResponseVo>selectGoodsFollowDetail(CheckDetailRequestDto checkDetailRequestDto);


}
