package cn.szhg.admin.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.Version;
import lombok.Data;
import java.sql.Timestamp;

@Data
@TableName("sys_user_model_customs")
public class SysUserModelCustoms {

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long userId;

    private Long modelId;

    private String customsList;

    @TableLogic
    private String delFlag;

    @Version
    private Long version;

    private Timestamp createTime;

    private Timestamp updateTime;

    private String createBy;

    private String updateBy;

    private String status;

    private String customsCode;
}
