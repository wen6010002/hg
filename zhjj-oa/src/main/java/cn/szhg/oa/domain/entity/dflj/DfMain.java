package cn.szhg.oa.domain.entity.dflj;

import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 党风廉政意见回复信息主表实体类
 *
 * @author jin
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("df_main")
public class DfMain extends BaseEntity {

    /**
     * 党廉编号
     */
    private Integer number;

    /**
     * 申请人关号
     */
    private String customsNumber;

    /**
     * 申请人ID
     */
    private Long appId;

    /**
     * 申请人部门名称(来函单位)
     */
    private String appDeptName;

    /**
     * 申请人部门ID
     */
    private Integer appDeptId;

    /**
     * 申请开始时间
     */
    private java.sql.Date startDate;

    /**
     * 申请结束时间
     */
    private LocalDateTime endDate;

    /**
     * 申请事由
     */
    private String applicationCause;

    /**
     * 申请依据
     */
    private String applicationBasis;

    /**
     * 状态
     */
    private Integer state;

    /**
     * 第一个审核人ID
     */
    private String auditId;

    /**
     * 第一个审核人姓名
     */
    private String auditName;

    /**
     * 初次审核时间
     */
    private LocalDateTime additDate;

    /**
     * 是否协查（0：否 1：是）
     */
    private String outStatus;

    /**
     * 辅助查询状态字段（1：隶属关办理中 2：监察室办理中 3：派驻组办理中 4：已办结）
     */
    private String checkResult;

    /**
     * 编号生成辅助字段，默认从1开始
     */
    private Integer numberTool;

    /**
     * 所属标志：0-隶属关，1-职能部门
     */
    private Integer belongFlag;

    /**
     * 人数信息
     */
    private Integer personNumber;

    /**
     * 内容
     */
    private String content;

    /**
     * 子表人员列表
     */
    @TableField(exist = false)
    private List<DfPerson> personList;
}