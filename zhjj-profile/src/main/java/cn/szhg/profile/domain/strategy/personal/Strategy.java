package cn.szhg.profile.domain.strategy.personal;

import cn.szhg.profile.domain.entity.personal.GptInfo;

/**
 * GPT信息获取策略接口
 * 定义获取GPT分析信息的策略模式接口，用于处理不同类型的GPT信息获取逻辑
 *
 * @author jin
 */
public interface Strategy {

    /**
     * 获取GPT分析信息
     * 根据关区编码和不良标志获取对应的GPT分析信息
     *
     * @param customsCode 关区编码
     * @param badFlag 不良标志（是否为不良记录）
     * @return GPT分析信息对象
     */
    GptInfo getGptInfo(String customsCode, Boolean badFlag);
}