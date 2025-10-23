package cn.szhg.oa.domain.entity.xczg;

import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;


import java.io.Serializable;
import java.util.List;

@Data
@TableName(value = "sys_examine")
@EqualsAndHashCode(callSuper = true)
public class Examine extends BaseEntity implements Serializable {

    /**
     * 整改方案类型
     */
    @TableField(value = "type")
    private String type;

    /**
     * 整改方案状态
     */
    @TableField(value = "status")
    private Integer status;

    /**
     * 创建部门
     */
    @TableField(value = "dept_id")
    private String deptId;

    /**
     * 标题
     */
    @TableField(value = "title")
    private String title;

    /**
     * 整改方案描述
     */
    @TableField(value = "description")
    private String description;

    /**
     * 整改方案文件名
     */
    @TableField(value = "file_name")
    private String fileName;

    /**
     * minio中的文件名
     */
    @TableField(value = "minio_file_name")
    private String minioFileName;


    /**
     * 文件地址
     */
    @TableField(value = "url")
    private String url;

    /**
     * 预览链接
     */
    @TableField(exist = false)
    private String previewUrl;

    /**
     * 下载链接
     */
    @TableField(exist = false)
    private String downloadUrl;


    /**
     * 办结时间
     */
    @TableField(value = "final_time")
    private String finalTime;

    /**
     * 关联工作方案的id(民主生活会材料)
     */
    @TableField(value = "related_id")
    private String relatedId;

    /**
     * 创建者关号
     */
    @TableField(exist = false)
    private String createUsername;

    /**
     * 创建者姓名
     */
    @TableField(exist = false)
    private String createRealname;


    @TableField(exist = false)
    private List<String> checkDeptNameList;


    /**
     * 汇总时查询录入部门id的范围列表*
     */
    @TableField(exist = false)
    private List<String> rangeDeptIdList;

    /**
     * 打分部门id checkDeptIdList    checkDeptList
     */
//    @NotBlank(message = "监督部门不能为空")
    @TableField(value = "check_dept_list")
    private String checkDeptList;

}
