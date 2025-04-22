package cn.szhg.smartbrain.modeling.dto.check;


import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;


@Data
public class ModifyDistributionFocusRequestDto extends BaseEntity {

    /** 线索号*/
    @TableField(value = "id")
    private String id;


    /** 进出境标志 */
    @TableField(value = "i_e_flag")
    private String iEFlag;


    /** 监督主体*/
    private String personName;

    /** 监管主体*/
    @TableField(value = "entity_name")
    private String entityName;


    /** 监管对象主体 */
    @TableField(value = "entity_type")
    private String entityType;

    /** 问题开始时间 */
    @TableField(value = "start_time")
    private String startTime;

    /** 问题结束时间  */
    @TableField(value = "end_time")
    private String endTime;


    /** 集中度 */
    @TableField(value = "concentration")
    private String concentration;


    /** 所属关区代码 */
    @TableField(value = "customs_code")
    private String customsCode;


    /** 线索状态 */
    @TableField(value = "active")
    private Integer active;
}

