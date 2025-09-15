package cn.szhg.oa.domain.entity.supervise;

import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.io.Serializable;

/**
 * 政治监督-日常监督日志问题表
 * @TableName bus_zzjd_rcjd_logs_issue
 */
@Data
@TableName(value = "bus_zzjd_rcjd_logs_issue")
@EqualsAndHashCode(callSuper = true)
public class ZzjdRcjdLogsIssue extends BaseEntity implements Serializable {

    @TableField(value = "m_id")
    private String mId;

    @TableField(value = "issue_type")
    private String issueType;

    @TableField(value = "issue_content")
    private String issueContent;

    @TableField(value = "flag")
    private String flag;

    @TableField(value = "attribute01")
    private String attribute01;

    @TableField(value = "attribute02")
    private String attribute02;

    @TableField(value = "attribute03")
    private String attribute03;

    @TableField(value = "attribute04")
    private String attribute04;

    @TableField(value = "attribute05")
    private String attribute05;

    @TableField(value = "del_flag")
    private String delFlag;

    @Serial
    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}