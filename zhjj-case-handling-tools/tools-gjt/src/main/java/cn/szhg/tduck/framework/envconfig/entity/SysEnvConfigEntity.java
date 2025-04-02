package cn.szhg.tduck.framework.envconfig.entity;

import cn.szhg.tduck.common.entity.SysBaseEntity;
import cn.szhg.tduck.common.handler.JacksonTypeHandler;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;


import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.Map;

/**
 * 系统环境配置对象 sys_env_config
 *
 * @author tduck-gen
 * @date 2021-12-28 15:06:17
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = true)
@TableName(value = "sys_env_config", autoResultMap = true)
public class SysEnvConfigEntity extends SysBaseEntity {


    /**
     * 配置key
     */
    @NotBlank(message = "配置key不能为空")
    private String envKey;

    /**
     * 参数键值
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private Map<String, Object> envValue;


}
