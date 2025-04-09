package cn.szhg.tduck.treasure.vo;

import cn.szhg.tduck.treasure.entity.TreasureConditionEntity;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * ConditionVO
 *
 * @author WuChaoRun
 * @createTime 2024/10/8 10:02:02
 */
@Schema(description = "条件VO")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ExcelIgnoreUnannotated
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
public class ConditionVO {

    private static final long serialVersionUID = 1L;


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
     * 条件列表
     */
    List<TreasureConditionEntity> customValList;
}
