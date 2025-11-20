package cn.szhg.oa.domain.entity.jdgz;

import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 规范性文件实体类
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName(value = "sup_standardize_documents")
public class NormativeFile extends BaseEntity {

    /**
     * 文号
     */
    @TableField("file_no")
    private String fileNo;

    /**
     * 标题
     */
    @TableField("title")
    private String title;

    /**
     * 等级
     * -0 : 署级
     * -1 : 关级
     */
    @TableField("file_grade")
    private String level;


    /**
     * 文件路径
     */
    private String url;

    /**
     * 重命名
     */
    private String minioFileName;

}
