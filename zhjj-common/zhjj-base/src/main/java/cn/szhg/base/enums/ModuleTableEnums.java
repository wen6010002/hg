package cn.szhg.base.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * ModuleTableEnums
 *
 * @author WuChaoRun
 * @createTime 2024/4/23 09:50:06
 */
@Getter
@AllArgsConstructor
public enum ModuleTableEnums {
    /**
     * 专项监督
     */
    ZXJD("zxjd_lx_01", "bus_zzjd_zxjd_project_approval"),
    /**
     * 政治监督
     */
    ZZJD("zzjd_lx_01", "bus_jdgz_zzjd_logs_message");


    /**
     * 模块名称
     */
    private final String module;
    /**
     * 表名*
     */
    private final String tableName;

    /**
     * 根据模块名称获取对应表名*
     *
     * @param module 模块
     * @return 表名
     */
    @JsonCreator
    public static String getTableByModule(String module) {
        for (ModuleTableEnums tableEnums : ModuleTableEnums.values()) {
            if (tableEnums.getModule().equals(module)) {
                return tableEnums.getTableName();
            }
        }
        return module;
    }

}
