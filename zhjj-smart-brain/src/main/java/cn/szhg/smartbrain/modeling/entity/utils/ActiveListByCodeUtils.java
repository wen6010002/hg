package cn.szhg.smartbrain.modeling.entity.utils;

import java.util.List;

public interface ActiveListByCodeUtils {
    /**
     *根据状态码返回不同的状态
     * @param activeCode 状态码
     * @return 状态列表
     */
    List<String> getActiveListByCode(Integer activeCode);
}
