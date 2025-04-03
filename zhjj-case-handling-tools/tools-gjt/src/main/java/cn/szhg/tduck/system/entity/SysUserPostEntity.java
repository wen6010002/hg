package cn.szhg.tduck.system.entity;

import cn.szhg.tduck.common.entity.SysBaseEntity;
import com.baomidou.mybatisplus.annotation.TableName;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 用户和岗位关联 sys_user_post
 *
 * @author smalljop
 */
@Data
@TableName("sys_user_post")
@EqualsAndHashCode(callSuper = false)
public class SysUserPostEntity extends SysBaseEntity<SysUserPostEntity> {

    private static final long serialVersionUID = 1L;

    /**
     * 用户ID
     */
    private String userId;

    /**
     * 岗位ID
     */
    private String postId;


}
