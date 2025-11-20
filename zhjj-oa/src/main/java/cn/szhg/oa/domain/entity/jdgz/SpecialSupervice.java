package cn.szhg.oa.domain.entity.jdgz;

import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.List;

/**
 * 专项监督主表
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName(value = "")
public class SpecialSupervice extends BaseEntity implements Serializable {

    /**
     * 录入部门名称
     */
    @TableField(value = "dept_name")
    private String deptName;

    /**
     * 创建人姓名
     */
    @TableField(value = "create_name")
    private String createName;

    /**
     * 专项监督名称
     */
    @TableField(value = "zxjd_name")
    private String zxjdName;

    /**
     * 专项监督类型
     * { label: '党委纪检组专项监督', value: '0' },
     * { label: '派驻纪检组专项监督', value: '1' }
     */
    @TableField(value = "zxjd_type")
    private String zxjdType;

    /**
     * 标签名称
     */
    @TableField(value = "label_name")
    private String labelName;

    /**
     * 标签描述
     */
    @TableField(value = "labelDescription")
    private String labelDescription;
    /**
     * 监督开始时间
     */
    @TableField(value = "imple_start_date")
    private String impleStartDate;
    /**
     * 监督结束时间
     */
    @TableField(value = "imple_end_date")
    private String impleEndDate;
    /**
     * 监督主体名称
     */
    @TableField(value = "subject_person_names")
    private String subjectPersonNames;
    /**
     * 监督主体id(一般为部门id列表)
     */
    @TableField(value = "subject_person_ids")
    private String subjectPersonIds;

    /**
     * 监督重点
     */
    @TableField(value = "zxjd_emphasis")
    private String zxjdEmphasis;

    /**
     * 附件文件id
     */
    @TableField(value = "fileId")
    private String fileId;

    /**
     * 状态
     */
    @TableField(value = "status")
    private String status;
    /**
     * 监督来源
     */
    @TableField(value = "zxjd_source")
    private String zxjdSource;
    /**
     * 监督来源附件
     */
//    @TableField(value = "zxjd_source_files")
//    private String zxjdSourceFiles;


    /**
     * 组织id
     */
    @TableField(value = "org_id")
    private String orgId;
    /**
     * 组织名称
     */
    @TableField(value = "org_name")
    private String orgName;
    /**
     * 部门id
     */
    @TableField(value = "dept_id")
    private String deptId;

    /**
     * remarks
     */
    @TableField(value = "remarks")
    private String remarks;

    /**
     * 审批状态（0:未审批1审批中:2:审批完结) 审批流回写
     */
    @TableField(value = "app_type")
    private String appType;
    /**
     * 审批结果 0不通过1通过
     */
    @TableField(value = "app_result")
    private String appResult;
    /**
     * 审批意见
     */
    @TableField(value = "app_idea")
    private String appIdea;
    /**
     * 最初始审批人员id
     */
    @TableField(value = "new_assessing_id")
    private String newAssessingId;
    /**
     * 最初始审批人员名称
     */
    @TableField(value = "new_assessing_name")
    private String newAssessingName;
    /**
     * 审批初始化状态
     */
    @TableField(value = "app_type_init")
    private String appTypeInit;
    /**
     * 驳回人
     */
    @TableField(value = "accept_name")
    private String acceptName;
    /**
     * 驳回人id
     */
    @TableField(value = "accept_id")
    private String acceptId;
    /**
     * 驳回时间
     */
    @TableField(value = "accept_date")
    private String acceptDate;
    /**
     * 驳回原因
     */
    @TableField(value = "accept_reason")
    private String acceptReason;
    /**
     * 数据标识
     */
    @TableField(value = "fillout_flag")
    private String filloutFlag;
    /***/
    @TableField(value = "rollback_flag")
    private String rollbackFlag;

    /**
     * 监督类型
     * { label: '重大决策监督', value: '0' },
     * { label: '四风监督', value: '1' },
     * { label: '巡视巡察监督', value: '2' },
     * { label: '其他专项监督', value: '3' }
     */
    @TableField(value = "attribute01")
    private String attribute01;
    /**
     * 是否发送通知
     */
    @TableField(value = "attribute02")
    private String attribute02;
    /**
     * 备用3
     */
    @TableField(value = "attribute03")
    private String attribute03;
    /**
     * 备用4
     */
    @TableField(value = "attribute04")
    private String attribute04;
    /**
     * 备用5
     */
    @TableField(value = "attribute05")
    private String attribute05;

//    /**
//     * 文件原名
//     **/
//    @TableField(exist = false)
//    private String fileName;
//    /**
//     * 文件地址
//     **/
//    @TableField(exist = false)
//    private String url;

    /**
     * 审批结果 ( 0:创建，1: 通过 ,2: 不通过, 3: 流转给上级部门)
     */
    @TableField(exist = false)
    private Integer result;
    /**
     * 审批意见信息
     */
    @TableField(exist = false)
    private String opinion;
    /**
     * 反馈意见
     */
    @TableField(exist = false)
    private String feedback;
    /**
     * 下一个审批对象id
     **/
    @TableField(exist = false)
    private String nextCheckObjectId;
    /**
     * 下一个审批对象名称
     **/
    @TableField(exist = false)
    private String nextCheckObjectName;
    /**
     * 监督开始时间
     **/
    @TableField(exist = false)
    private String superviseBeginDate;
    /**
     * 监督结束时间
     **/
    @TableField(exist = false)
    private String superviseEndDate;
    /**
     * 办理明细填写人数
     **/
    @TableField(exist = false)
    private Integer detailCount;
    /**
     * 汇总时查询录入部门id的范围列表*
     */
    @TableField(exist = false)
    private List<String> rangeDeptIdList;
}
