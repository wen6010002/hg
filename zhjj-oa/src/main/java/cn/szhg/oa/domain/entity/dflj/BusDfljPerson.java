package cn.szhg.oa.domain.entity.dflj;


import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * dflj子表
 *
 * @author jin
 */
@Data
@TableName("dflj_person")
public class BusDfljPerson implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    /**
     * 主键
     */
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
     * 创建时间
     */
    @TableField(value = "create_date", fill = FieldFill.INSERT)
    private Date createDate;

    @TableField(exist = false)
    /** 临时的人员id,用于在页面上显示区分 */
    private String tempId;

    @TableField(exist = false)
    private List<XfProblem> problemList = new ArrayList<>();

    @TableField(exist = false)
    private boolean hasProblem;

}
