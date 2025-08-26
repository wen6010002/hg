package cn.szhg.profile.featureExtract.domain.entity;

import cn.hutool.core.util.StrUtil;
import cn.szhg.profile.featureExtract.domain.dto.CheckDataDTO;
import lombok.Getter;

import java.util.Arrays;
import java.util.Optional;
import java.util.function.Predicate;

@Getter
public enum ConsistencyFilterType {

    /**
     * 初审 ≠ 复审
     */
    FIRST_SECOND_INCONSISTENT("初审复审不一致") {
        @Override
        public Predicate<CheckDataDTO> predicate() {
            return row -> {
                String first = row.getCheckFirstResult();
                String second = row.getCheckSecondResult();
                return !StrUtil.equals(first, second);
            };
        }
    },

    /**
     * 科长 ≠ 初审 且 科长 ≠ 复审
     */
    CHIEF_INCONSISTENT("科长审批不一致") {
        @Override
        public Predicate<CheckDataDTO> predicate() {
            return row -> {
                String first = row.getCheckFirstResult();
                String second = row.getCheckSecondResult();
                String chief = row.getCheckChiefResult();
                return !StrUtil.equals(first, chief) && !StrUtil.equals(second, chief);
            };
        }
    },

    /**
     * 三次审批一致
     */
    ALL_CONSISTENT("三次审批一致") {
        @Override
        public Predicate<CheckDataDTO> predicate() {
            return row -> {
                String first = row.getCheckFirstResult();
                String second = row.getCheckSecondResult();
                String chief = row.getCheckChiefResult();
                return StrUtil.equals(first, second) && StrUtil.equals(second, chief);
            };
        }
    };

    private final String description;

    ConsistencyFilterType(String description) {
        this.description = description;
    }

    /**
     * 每个枚举定义自己的过滤逻辑
     */
    public abstract Predicate<CheckDataDTO> predicate();

    /**
     * 根据描述文本查找枚举（用于从 request 参数匹配）
     */
    public static Optional<ConsistencyFilterType> fromDescription(String description) {
        return Arrays.stream(values())
                .filter(type -> type.description.equals(description.trim()))
                .findFirst();
    }
}