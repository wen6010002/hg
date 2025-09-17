package cn.szhg.api.customsbusiness.service;


import cn.szhg.base.response.SingleResponse;

/**
 * 审像小程序的服务接口
 * @author lichong
 */
public interface MachineFacadeService{

    /**
     * 获取经验企业信用等级
     * @return 货运查验统一回参
     */
    SingleResponse<Integer> getTradeNameCredit(String tradeName);



    /**
     * 获取申报企业信用等级
     * @return 货运查验统一回参
     */
    SingleResponse<Integer> getAgentNameCredit(String agentName);


}
