package cn.szhg.smartbrain.modeling.entity.travel;


import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 物品处置模型实体
 */
@Data
@TableName("travel_goods_disposal_clue")
public class GoodsHandleEntity extends BaseEntity {

    /** 科室*/
    @TableField(value = "dept_name")
    private String deptName;


    /** 问题主体 */
    @TableField(value = "problem_entity")
    private String problemEntity;

    /** 结束日期 */
    @TableField(value = "end_date")
    private LocalDateTime endDate;

    /** 开始日期 */
    @TableField(value = "start_date")
    private LocalDateTime startDate;


    /** 旅检查验人员信息*/
    @TableField(value = "check_chief_code")
    private String checkChiefCode;


    /** 旅检查验部门 */
    @TableField(value = "examiner_dept")
    private String examinerDept;

    /** 记录单创建时间 */
    @TableField(value = "gen_time")
    private LocalDateTime genTime;

    /** 归属海关 */
    @TableField(value = "customs_code")
    private String customsCode;

    /** 操作人 */
    @TableField(value = "operator")
    private String operator;

    /** 线索状态 */
    @TableField(value = "active")
    private Integer active;

}

