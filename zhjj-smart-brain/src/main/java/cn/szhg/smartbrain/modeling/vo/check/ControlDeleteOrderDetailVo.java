package cn.szhg.smartbrain.modeling.vo.check;


import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

/**
 * 解控前删单回参
 */
@Data
public class ControlDeleteOrderDetailVo extends CheckDetailResponseVo {

    /** 解控时间*/
    @TableField(value = "release_time")
    private String releaseTime;

    /** 操作时间*/
    @TableField(value = "op_time")
    private String opTime;

    /** 操作人*/
    private String handelUserName;


}

