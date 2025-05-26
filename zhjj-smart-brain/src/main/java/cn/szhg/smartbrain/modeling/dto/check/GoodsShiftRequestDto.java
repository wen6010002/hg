package cn.szhg.smartbrain.modeling.dto.check;


import com.baomidou.mybatisplus.annotation.TableField;
import jakarta.validation.constraints.NotNull;
import lombok.Data;


@Data
public class GoodsShiftRequestDto {


    /** 线索号 */
    private String id;

    /** 关员 */
    private String person;

    /** 企业类型 */
    private String entityType;

    /** 企业名称 */
    private String entityName;

    /** 前口岸代码 */
    private String oldCustomsCode;


    /** 所属关区代码 */
    private String customsCode;


    /** 线索状态 */
    @NotNull(message = "线索状态不能为空")
    private Integer active;
}


