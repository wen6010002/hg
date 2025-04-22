package cn.szhg.smartbrain.modeling.vo.check;


import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;



@Data
public class GoodsFollowDeptVo {

    /** 线索号*/
    @TableField(value = "id")
    private String id;


    /** 进出境标志 */
    @TableField(value = "i_e_flag")
    private String iEFlag;

    /** 问题主体类型 */
    private String entityType;

    /** 问题起止时间 */
    private String problemTime;

    /** 创建时间 */
    @TableField(value = "start_time")
    private String createTime;


    /** 问题主体中文 */
    private String entityName;

    /** 监管主体中文 */
    private String personName;

    /** 归属海关 */
    @TableField(value = "customs_code")
    private String customsCode;


    /** 线索状态 */
    @TableField(value = "active")
    private String active;

    /** 处理人*/
    @TableField(value = "operator")
    private String operator;

    /** 连续跟科次数 */
    @TableField(value = "rcount")
    private String rCount;


}

