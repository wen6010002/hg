package cn.szhg.smartbrain.modeling.entity.utils;

import java.util.List;

public interface ActiveListByCodeUtils {
    /**
     *根据状态码返回不同的状态
     * @param activeCode 状态码
     * @return 状态列表
     */
    List<String> getActiveListByCode(Integer activeCode);



    /**
     *根据用户id返回不同的关区数据权限
     * @return 关区代码
     */
    List<String> getCustomsAuth();
}
