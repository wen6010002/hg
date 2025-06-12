package cn.szhg.schedule.grant.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("sys_user_model_customs")
public class SysUserModelCustoms {

    /**
     * 主键  字符串，推荐为雪花算法
     */

    @TableId(type = IdType.ASSIGN_ID)
    private Long id;


    private String userId;

    //其实是menu_id
    private String modelId;

    private String customsCode;

    private String delFlag;

    private String createBy;

}
