package cn.szhg.tduck.treasure.vo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * QueryConditionGroup 查询条件分组
 *
 * @author WuChaoRun
 * @createTime 2023/12/10 17:33:58
 */
@Schema(description = "授权信息")
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class QueryConditionGroupVO {
    /**
     * 条件逻辑，可选值为 【'AND','OR'】*
     * {@link com.tduck.cloud.treasure.constants.enums.QueryLogicEnum}
     */
    @Schema(description = "条件逻辑，可选值为 【'AND','OR'】")
    String logic;
    /**
     * 条件类型，可选值为 【'condition','group'】*
     * {@link com.tduck.cloud.treasure.constants.enums.QueryConditionTypeEnum}
     */
    @Schema(description = "条件类型，可选值为 【'condition','group'】")
    String type;
    /**
     * 条件字段*
     */
    @Schema(description = "条件字段")
    String field;
    /**
     * 条件符号*
     * {@link com.tduck.cloud.treasure.constants.enums.QueryMethodEnum}
     */
    @Schema(description = "条件符号，可选值为 【'FULL_EQ','FULL_NE','EQ','NE','GT','GE','LT','LE','INCLUDE','NOT_INCLUDE','IS_NULL','NOT_NULL','RANGE','TIME_RANGE','ERROR'】")
    String symbol;
    /**
     * 条件值*
     */
    @Schema(description = "条件值")
    Object value;
    /**
     * 条件列表*
     */
    @Schema(description = "条件列表")
    List<QueryConditionGroupVO> conditionList;
}
