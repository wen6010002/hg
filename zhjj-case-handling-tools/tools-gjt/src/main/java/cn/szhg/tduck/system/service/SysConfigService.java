package cn.szhg.tduck.system.service;


import cn.szhg.tduck.system.entity.SysConfigEntity;
import com.baomidou.mybatisplus.extension.service.IService;


import java.util.List;

/**
 * 参数配置 服务层
 *
 * @author smalljop
 */
public interface SysConfigService extends IService<SysConfigEntity> {

    /**
     * 根据key获取配置值
     *
     * @param configKey configKey
     * @return Value
     */
    String getConfigValueByKey(String configKey);

    /**
     * 根据key获取配置
     *
     * @param configKey configKey
     * @return 配置
     */
    SysConfigEntity getConfigByKey(String configKey);

    /**
     * 保存配置
     *
     * @param config 配置
     * @return 保存结果
     */
    int saveConfig(SysConfigEntity config);

    /**
     * 更新配置
     *
     * @param config 配置
     * @return 更新结果
     */
    int updateConfig(SysConfigEntity config);

    /**
     * 删除配置
     *
     * @param configIds 配置id
     */
    void deleteConfigByIds(List<String> configIds);

    /**
     * 加载参数缓存数据
     */
    void loadingConfigCache();

    /**
     * 清空参数缓存数据
     */
    void clearConfigCache();

    /**
     * 重置参数缓存数据
     */
    void resetConfigCache();

    /**
     * 校验参数键名是否唯一
     *
     * @param config 参数信息
     * @return 结果
     */
    String checkConfigKeyUnique(SysConfigEntity config);


}
