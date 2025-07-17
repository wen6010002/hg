package cn.szhg.smartbrain.modeling.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

import java.io.Serializable;

/**
 * 线索处理回参
 */
@Data
public class OperateRecordVo implements Serializable {

    /** 线索状态*/
    @TableField(value = "state")
    private String state;

    /** 线索备注*/
    @TableField(value = "operate_reason")
    private String operateReason;

    /** 操作人*/
    @TableField(value = "operate")
    private String operate;

    /** 关区名称*/
    @TableField(value = "operate_time")
    private String operateTime;
}
