package cn.szhg.tduck.treasure.vo;

import cn.szhg.tduck.treasure.entity.manage.TreasureRuleFilterEntity;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * RuleFilterVO
 *
 * @author WuChaoRun
 * @createTime 2024/10/8 10:02:02
 */
@Schema(description = "过滤规则VO")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ExcelIgnoreUnannotated
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
public class RuleFilterVO {

    private static final long serialVersionUID = 1L;

    /**
     * 所属专案id
     */
    @Schema(description = "所属专案id")
    private String caseId;


    /**
     * id
     */
    @Schema(description = "id")
    private String id;


    /**
     * 分组名称
     */
    @Schema(description = "分组名称")
    private String groupName;

    /**
     * 过滤类型
     */
    @Schema(description = "过滤类型")
    private String filterType;

    /**
     * 备注
     */
    @Schema(description = "备注")
    private String groupRemarks;

    /**
     * 备注区域
     */

    @Schema(description = "备注区域")
    private String remarks;

    /**
     * 表名
     */
    @Schema(description = "表名")
    private String tableName;


    /**
     * logic
     */
    @Schema(description = "逻辑")
    private String logic;



    /**
     * 过滤规则列表
     */
    List<TreasureRuleFilterEntity> customValList;
}
