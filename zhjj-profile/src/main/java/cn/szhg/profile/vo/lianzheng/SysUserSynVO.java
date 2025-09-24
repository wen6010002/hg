package cn.szhg.profile.vo.lianzheng;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.io.Serial;
import java.io.Serializable;

/**
 * 廉政模块系统用户同步信息实体类
 * 用于封装海关关员的基本职务和部门信息
 *
 * @author jinwuang
 */
@Data
@TableName("sys_user_syn")
public class SysUserSynVO implements Serializable {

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
