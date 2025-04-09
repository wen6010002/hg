package cn.szhg.tduck.common.echart;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import lombok.experimental.FieldNameConstants;

/**
 * EchartSeriesData
 *
 * @author WuChaoRun
 * @createTime 2024/2/29 09:44:05
 */
@Schema(description = "图组件系列数据-数据")
@Data
@FieldNameConstants
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
public class EchartSeriesData<T> {
    /**
     * 系列名称*
     */
    private String name;
    /**
     * 系列中的数据内容*
     */
    private T value;
}
