package cn.szhg.machine.producer.domain.entity;

import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 关键字实体类
 *
 * @author szdx Hollis
 */
@Data
@TableName(value = "keyword")
public class Keyword extends BaseEntity {


    /**
     * 关键字类型 (cheat, country, remarks)
     */
    private String type;

    /**
     * 关键字内容
     */
    private String keywords;


    /**
     * 描述
     */
    private String describes;

}
