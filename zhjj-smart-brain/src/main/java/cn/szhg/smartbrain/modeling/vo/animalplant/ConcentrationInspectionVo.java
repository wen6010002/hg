package cn.szhg.smartbrain.modeling.vo.animalplant;


import cn.szhg.smartbrain.modeling.vo.ModelHomeVo;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

import java.time.LocalDateTime;


@Data
public class ConcentrationInspectionVo extends ModelHomeVo {

    /** 商品编码 */
    @TableField(value = "code_ts")
    private String codeTs;

    /** 商品名称 */
    @TableField(value = "code_name")
    private String codeName;

    /** 产销国 */
    @TableField(value = "country_cn")
    private String countryCn;

    /** 连续跟科天数 */
    @TableField(value = "continuous_days")
    private Integer continuousDays;


    /** 当班科室 */
    @TableField(value = "duty_dept")
    private String dutyDept;

    /** 主体名称 */
    @TableField(value = "entity_name")
    private String entityName;

    /** 主体类型 */
    @TableField(value = "entity_type")
    private String entityType;

    /** 开始时间*/
    @TableField(value = "problem_time")
    private String problemTime;

}

