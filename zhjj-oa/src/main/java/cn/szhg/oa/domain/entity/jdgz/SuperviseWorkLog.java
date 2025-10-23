package cn.szhg.oa.domain.entity.jdgz;

import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * 监督工作日志问题/提出意见表
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName(value = "sup_work_log")
public class SuperviseWorkLog extends BaseEntity implements Serializable {

    /**
     * 主表id
     */
    @TableField("main_id")
    private String mainId;

    /**
     * 0监督发现问题,1提出意见建议
     */
    @TableField("type")
    private String type;

    /**
     * 内容
     */
    @TableField("content")
    private String content;

}
