package cn.szhg.smartbrain.modeling.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

import java.io.Serializable;


/**
* 模型列表页通用vo
* */
@Data
public class ModelHomeVo implements Serializable {


    /** 线索号 */
    @TableField(value = "id")
    private String id;


    /** 进出境标志 */
    @TableField(value = "i_e_flag")
    private String iEFlag;

    /** 线索创建时间 */
    @TableField(value = "create_time")
    private String createTime;

    /** 所属关区代码 */
    @TableField(value = "customs_code")
    private String customsCode;

    /** 开始时间 */
    private String startTime;

    /** 结束时间  */
    private String endTime;

    /** 处理人*/
    @TableField(value = "operator")
    private String operator;

    /** 线索状态 */
    @TableField(value = "active")
    private Integer active;

}
