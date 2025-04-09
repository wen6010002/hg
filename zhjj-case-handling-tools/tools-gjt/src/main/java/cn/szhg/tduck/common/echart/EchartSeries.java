package cn.szhg.tduck.common.echart;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import lombok.experimental.FieldNameConstants;

import java.util.List;

/**
 * @author ZHIMENG
 */
@Schema(description = "图组件系列数据")
@Data
@FieldNameConstants
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
public class EchartSeries<T> {
    /**
     * 系列名称*
     */
    private String name;
    /**
     * 系列中的数据内容数组*
     */
    private List<T> data;

}
