package cn.szhg.smartbrain.modeling.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

import java.io.Serializable;

/**
 * 模型顶部数量统计
 * */

@Data
public class DataTopVo implements Serializable {
    /** 处理数*/
    @TableField(value = "handle_num")
    private Long handleNum;


    /** 关区数 */
    @TableField(value = "customs_num")
    private Integer customsNum;

    /** 科室数 */
    @TableField(value = "dept_num")
    private Integer deptNum;


    /** 覆盖人数 */
    @TableField(value = "person_num")
    private Integer personNum;
}
