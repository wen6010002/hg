package cn.szhg.oa.domain.entity.jdgz;


import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * 专项监督监督标签中间表
 */
@Data
@TableName(value = "sup_label_rel")
public class SuperviseLabelRelative  implements Serializable {

    /**
     * 主键
     */
    @TableId(type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 监督id
     */
    @TableField("sup_id")
    private String supId;

    /**
     * 标签id
     */
    @TableField("label_id")
    private String labelId;

    /**
     * 监督类型，0为日常/政治监督，1为专项监督
     */
    @TableField("type")
    private String type;
}
