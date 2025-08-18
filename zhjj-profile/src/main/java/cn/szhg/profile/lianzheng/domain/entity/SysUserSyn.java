package cn.szhg.profile.lianzheng.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.io.Serial;
import java.io.Serializable;

/**
 * 关原职务信息表
 */
@Data
@TableName("sys_user_syn")
public class SysUserSyn implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 关号
     */
    private String code;

    /**
     * 关员姓名
     */
    private String name;

    /**
     * 所在关口
     */
    private String area;

    /**
     * 关员职务
     */
    private String rank;

    /**
     * 所在科室
     */
    private String dept;

    /**
     * 部门路径
     */
    private String path;

}
