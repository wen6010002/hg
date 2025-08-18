package cn.szhg.profile.politicalPortrait.domain.enums.Supervise;

import cn.hutool.core.util.StrUtil;
import com.fasterxml.jackson.annotation.JsonCreator;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * FileTypeEnums 文件类型枚举
 *
 * @author WuChaoRun
 * &#064;createTime  2024/4/24 14:41:59
 */
@Getter
@AllArgsConstructor
public enum FileTypeEnums {
    /**
     * 监督建议书
     */
    JDJYS("jdjys", "监督建议书", "1"),
    /**
     * 监督建议函
     */
    JDJYH("jdjyh", "'监督建议函'", "3"),
    /**
     * 监督报告
     */
    JDBG("jdjys", "监督报告", "4"),
    /**
     * 主动约谈
     */
    ZDYT("zdyt", "主动约谈", "6"),
    /**
     * 第一种形态
     */
    DYZXT("dyzxt", "第一种形态", "7"),
    /**
     * 其他方式
     */
    QTFS("qtfs", "其他方式", "5");
    /**
     * 文件类型
     */
    private final String fileType;
    /**
     * 文件类型名称
     */
    private final String fileLabel;
    /**
     * 文件类型值
     */
    private final String fileValue;

    /**
     * 根据类型获取对应的值
     *
     * @param type 类型
     * @return 类型对应的值
     */
    @JsonCreator
    public static String getValueByType(String type) {
        for (FileTypeEnums typeEnums : FileTypeEnums.values()) {
            if (typeEnums.getFileType().equals(type)) {
                return typeEnums.getFileValue();
            }
        }
        return type;
    }

    /**
     * 根据类型获取对应的值
     *
     * @param type 类型
     * @return 类型对应的值
     */
    @JsonCreator
    public static String getValueByLikeType(String type) {
        if (StrUtil.isBlank(type)) {
            return type;
        }
        for (FileTypeEnums typeEnums : FileTypeEnums.values()) {
            if (type.contains(typeEnums.getFileType())) {
                return typeEnums.getFileValue();
            }
        }
        return type;
    }
}
