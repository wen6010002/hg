package cn.szhg.tduck.treasure.entity.manage;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.tduck.common.entity.TreasureBaseEntity;
import cn.szhg.tduck.common.util.JsonUtils;
import com.baomidou.mybatisplus.annotation.OrderBy;
import com.baomidou.mybatisplus.annotation.TableName;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 系统转换规则对象 treasure_rule_transform
 *
 * @author tduck
 * @date 2024-01-02 15:18:39
 */
@Schema(description = "关纪通转换规则对象")
@Data
@TableName("treasure_rule_transform")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
public class TreasureRuleTransformEntity extends TreasureBaseEntity<TreasureRuleTransformEntity> {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 转换规则json字符串
     */
    @Schema(description = "转换规则json字符串")
    private String rule;

    /**
     * 转换规则保存名称
     */
    @Schema(description = "转换规则保存名称")
    private String name;

    /**
     * 显示顺序
     */
    @OrderBy(asc = true)
    @Schema(description = "显示顺序")
    private Integer sort;

    /**
     * 备注
     */
    @Schema(description = "备注")
    private String remarks;

    @SuppressWarnings("unchecked")
    public Map<String, String> getRuleDict() {
        Map<String, String> ruleDict = JsonUtils.jsonToObj(this.getRule(), Map.class);
        if (CollUtil.isNotEmpty(ruleDict)) {
            return ruleDict.entrySet()
                    .stream()
                    .filter(entry -> StrUtil.isNotBlank(entry.getValue()))
                    .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
        }
        return null;
    }
}
