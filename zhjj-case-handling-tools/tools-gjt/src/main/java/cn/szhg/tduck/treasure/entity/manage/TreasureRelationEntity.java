package cn.szhg.tduck.treasure.entity.manage;


import cn.szhg.tduck.common.entity.TreasureBaseEntity;
import com.baomidou.mybatisplus.annotation.TableName;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.text.Collator;
import java.util.Arrays;
import java.util.Locale;
import java.util.Optional;

/**
 * 人员关系对象 treasure_relation
 *
 * @author tduck
 * @date 2024-02-05 14:18:58
 */
@Schema(description = "关纪通人员关系对象")
@Data
@TableName("treasure_relation")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
public class TreasureRelationEntity extends TreasureBaseEntity<TreasureRelationEntity> {

    @Serial
    private static final long serialVersionUID = 1L;


    /**
     * 关系名称
     */
    @Schema(description = "关系名称")
    private String relation;
    /**
     * 备注
     */
    @Schema(description = "备注")
    private String remarks;
    /**
     * 所属专案id
     */
    @Schema(description = "所属专案id")
    private String caseId;

    /**
     * 名称
     */
    @Schema(description = "名称")
    public String name;
    /**
     * 交易对方名称
     */
    @Schema(description = "交易对方名称")
    public String tradingCounterpartyName;

    /**
     * 名称组合（通过排序后将名称组合用于连表查询，索引）
     */
    @Schema(description = "名称组合")
    public String groupName;


    public void buildGroupName() {
        String name = this.name;
        String counterParty = this.tradingCounterpartyName;
        if (name != null && counterParty != null && !(name.isEmpty() || counterParty.isEmpty())){
            String[] chineseArray = {name, counterParty};
            Collator collator = Collator.getInstance(Locale.CHINA);
            Arrays.sort(chineseArray, collator::compare);
            this.groupName = String.join("-", chineseArray);
        }

    }


}
