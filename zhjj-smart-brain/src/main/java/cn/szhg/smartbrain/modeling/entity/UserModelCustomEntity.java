package cn.szhg.smartbrain.modeling.entity;


import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;


@Data
@TableName("sys_user_model_custom")
public class UserModelCustomEntity {

    /** 关员用户*/
    private String userId;

    /** 当前授权模型id */
    private String id;

    /** 所属关区号 */
    private String customsCode;

}