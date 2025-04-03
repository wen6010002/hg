package cn.szhg.tduck.common.entity.security;


import com.baomidou.mybatisplus.annotation.OrderBy;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

/**
 * 系统部门vo*
 *
 * @author ZHIMENG
 */
@Data
public class SysDeptVO {

    private static final long serialVersionUID = 1L;

    private String id;
    /**
     * 父部门ID
     */
    private String parentId;

    /**
     * 祖级列表
     */
    private String parentIds;

    /**
     * 部门名称
     */
    private String deptName;

    /**
     * 显示顺序
     */
    @OrderBy(asc = true)
    private Integer sort;

    /**
     * 负责人
     */
    private String leader;

    /**
     * 联系电话
     */
    private String phone;

    /**
     * 邮箱
     */
    private String email;

    /**
     * 部门的状态:0正常,1停用
     */
    private String status;

    /**
     * 父部门名称
     */
    @TableField(exist = false)
    private String parentName;


}
