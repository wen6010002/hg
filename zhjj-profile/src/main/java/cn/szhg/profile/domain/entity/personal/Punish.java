package cn.szhg.profile.domain.entity.personal;

import com.alibaba.fastjson.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @author jin
 * @TableName punish
 */
@TableName(value ="punish")
@Data
public class Punish implements Serializable {
    /**
     * 
     */
    @JSONField(serialize = false)
    private String id;

    /**
     * 
     */
    @JSONField(serialize = false)
    private String code;

    /**
     * 
     */
    private String name;

    /**
     * 
     */
    private String punishDate;

    /**
     * 
     */
    private String punishName;

    /**
     * 
     */
    private String punishApproveUnit;

    /**
     * 
     */
    private String punishApproveNo;

    /**
     * 
     */
    private String punishReason;

    /**
     * 
     */
    private String approveUnitLevel;

    /**
     * 
     */
    private String punishLiftDate;

    /**
     * 
     */
    private String punishLiftApproveUnit;

    /**
     * 
     */
    private String punishLiftApproveNo;

    /**
     * 
     */
    private String tipmsg;

    /**
     * 
     */
    @JSONField(serialize = false)
    private String createUser;

    /**
     * 
     */
    @JSONField(serialize = false)
    private Date createTime;

    /**
     * 
     */
    @JSONField(serialize = false)
    private String updateUser;

    /**
     * 
     */
    @JSONField(serialize = false)
    private Date updateTime;

    /**
     * 
     */
    @JSONField(serialize = false)
    private Long status;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}