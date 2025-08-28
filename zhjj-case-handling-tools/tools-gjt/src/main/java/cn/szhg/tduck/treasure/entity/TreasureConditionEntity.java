package cn.szhg.tduck.treasure.entity;


import cn.szhg.tduck.common.entity.TreasureBaseEntity;
import com.baomidou.mybatisplus.annotation.TableName;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

@Schema(description = "关纪通-条件对象")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@TableName("treasure_condition")
public class TreasureConditionEntity extends TreasureBaseEntity<TreasureConditionEntity> {


    /**
     * 选项名称
     */
    @Schema(description = "选项名称")
     private String optionName;


    /**
     * 选项状态
     */
    @Schema(description = "选项状态")
    private String optionStatus;


    /**
     * 选项备注
     *
     */
    @Schema(description = "选项备注")
    private String optionRemarks;


    /**
     * 前几天
     */
    @Schema(description = "前几天")
    private Integer otherDay;


    /**
     * 后几天
     */

    @Schema(description = "后几天")
    private Integer afterDay;

    /**
     * 系统自定义
     */
    @Schema(description = "系统自定义")
    private String systemShow;


    /**
     * 分组ID
     */
    @Schema(description = "分组ID")
    private String groupId;

    /**
     * 排序参数
     */
    @Schema(description = "排序参数")
    private Integer optionSort;


    /**
     * 开始日期
     */
    @Schema(description = "开始日期")
    private LocalDateTime beginTime;

    /**
     * 结束日期
     */
    @Schema(description = "结束日期")
    private LocalDateTime endTime;







}
