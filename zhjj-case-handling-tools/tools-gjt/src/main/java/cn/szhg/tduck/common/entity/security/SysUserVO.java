package cn.szhg.tduck.common.entity.security;

import cn.hutool.core.date.DatePattern;
import cn.szhg.tduck.common.util.SecurityUtils;
import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 用户vo*
 *
 * @author ZHIMENG
 */
@Data
public class SysUserVO {

    private static final long serialVersionUID = 1L;

    /**
     * 用户ID
     */
    private String id;

    /**
     * 部门ID
     */
    private String deptId;

    /**
     * 用户账号
     */
    private String username;

    /**
     * 用户姓名
     */
    private String realname;

    /**
     * 用户邮箱
     */
    private String email;

    /**
     * 手机号码
     */
    private String phone;

    /**
     * 用户性别
     */
    private String sex;

    /**
     * 用户头像
     */
    private String portrait;

    /**
     * 密码
     */
    private String password;

    /**
     * 账号的状态（0正常 1停用）
     */
    private String status;

    /**
     * 最后登录IP
     */
    private String loginIp;

    /**
     * 最后登录时间
     */
    private LocalDateTime loginDate;

    /**
     * 部门对象
     */
    private SysDeptVO dept;

    /**
     * 角色对象
     */
    @TableField(exist = false)
    private List<SysRoleVO> roles;

    /**
     * 角色组
     */
    private List<String> roleIds;

    /**
     * 岗位组
     */
    private List<String> postIds;

    /**
     * 创建时间
     */
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private LocalDateTime updateTime;

    /**
     * 是否为管理员
     *
     * @return 结果
     */
    @JsonIgnore
    public boolean isAdmin() {
        return SecurityUtils.isAdmin(this.getId());
    }

}
