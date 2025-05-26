package cn.szhg.smartbrain.modeling.dto.image;


import cn.szhg.mysql.entity.BaseEntity;
import cn.szhg.smartbrain.modeling.dto.ModelHomeDto;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import jakarta.validation.constraints.NotNull;
import lombok.Data;


@Data
public class MachineRevertRequestDto {

    /** 审核人员 */
    private String personName;

    /** 开始时间 */
    private String startTime;

    /** 结束时间  */
    private String endTime;

    /** 问题主体 */
    private String entityName;

    /** 线索号 */
    private String id;

    /** 线索号 */
    private String customsCode;

    /** 线索状态 */
    @NotNull(message = "线索状态不能为空")
    private Integer active;
}

