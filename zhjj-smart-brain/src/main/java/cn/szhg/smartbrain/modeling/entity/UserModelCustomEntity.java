package cn.szhg.smartbrain.modeling.entity;



import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * 关员拥有模型实体
 */
@Data
@TableName("sys_user_model_custom")
public class UserModelCustomEntity implements Serializable {

    /** 关员用户*/
    private String userId;

    /** 当前授权模型id */
    private String id;

    /** 所属关区号 */
    private String customsCode;

}