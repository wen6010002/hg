package cn.szhg.profile.domain.strategy.personal;

import cn.szhg.profile.domain.entity.personal.GptInfo;

/**
 * 策略接口
 *
 * @author jin
 */
public interface Strategy {
    GptInfo getGptInfo(String customsCode, Boolean badFlag);
}