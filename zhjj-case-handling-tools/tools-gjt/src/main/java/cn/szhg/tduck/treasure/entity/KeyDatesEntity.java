package cn.szhg.tduck.treasure.entity;


import cn.szhg.tduck.common.entity.TreasureBaseEntity;
import com.baomidou.mybatisplus.annotation.TableName;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.time.LocalDate;

@Schema(description = "关纪通-重点日期对象")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@TableName("key_dates")
public class KeyDatesEntity extends TreasureBaseEntity<KeyDatesEntity> {


    /**
     * 开始时间
     */
    @Schema(description = "开始时间")
    private LocalDate startDate;


    /**
     * 结束时间
     */

    @Schema(description = "结束时间")
    private LocalDate endDate;


    /**
     * 节日名称
     */
    @Schema(description = "节日名称")
    private String festivalName;


}
