package cn.szhg.oa.domain.entity.dflj;

import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 党廉人员信息表实体类
 *
 * @author jin
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("df_person")
public class DfPerson extends BaseEntity {

    /**
     * 主表ID，外键
     */
    private String mainId;

    /**
     * 用户ID
     */
    private String userId;

    /**
     * 用户名
     */
    private String username;

    /**
     * 姓名
     */
    private String name;

    /**
     * 职级
     */
    private String jobLevel;

    /**
     * 行政级别
     */
    private String administrativeLevel;

    /**
     * 科室
     */
    private String dept;

    /**
     * 关区
     */
    private String customsArea;
}