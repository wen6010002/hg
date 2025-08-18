package cn.szhg.profile.lianzheng.domain.dto;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.io.Serial;
import java.io.Serializable;

/**
 * 关原职务信息表DTO
 */
@Data
@TableName("sys_user_syn")
public class SysUserSynDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 关号
     */
    private String code;

    /**
     * 部门路径
     */
    private String path;
}
