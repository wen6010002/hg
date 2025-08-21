package cn.szhg.oa.domain.entity.dflj;

import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 档案流转人员信息表
 * @TableName dflj_table_person
 */
@Data
@TableName(value = "dflj_table_person")
public class DfljTablePerson extends BaseEntity implements Serializable {

    /**
     * 主键
     */
    @TableId(value = "id")
    private String id;

    /**
     * 表单ID
     */
    @TableField(value = "ljsh_id")
    private String ljshId;

    /**
     * 姓名
     */
    @TableField(value = "name")
    private String name;

    /**
     * 关号
     */
    @TableField(value = "customs_number")
    private String customsNumber;

    /**
     * 行政级别
     */
    @TableField(value = "administrative_level")
    private String administrativeLevel;

    /**
     * 关区
     */
    @TableField(value = "customs_area")
    private String customsArea;

    /**
     * 科室
     */
    @TableField(value = "dept")
    private String dept;

    /**
     * 创建时间（排序用）
     */
    @TableField(value = "create_date")
    private LocalDateTime createDate;

    /**
     * 职级
     */
    @TableField(value = "job_level")
    private String jobLevel;

    @Serial
    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}
