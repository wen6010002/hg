package cn.szhg.profile.vo.politicalPortrait.supervise;

import lombok.Data;

/**
 * 政治画像监督办文视图对象
 * 用于封装公文办阅的相关信息和时效统计
 *
 * @author jinwuang
 */
@Data
public class BanWenVO {

    /**
     * 文件名称
     */
    private String subject;

    /**
     * 来文字号
     */
    private String snTitle;

    /**
     * 办阅人
     */
    private String receiverName;

    /**
     * 发文时间
     */
    private String operateTime;

    /**
     * 办阅时间
     */
    private String readDatetime;

    /**
     * 办阅时效
     */
    private String days;

    /**
     * 所在单位
     */
    private String receiverFullPathName;

    /**
     * 文件年份
     */
    private String snYear;

    /**
     * 文件编号
     */
    private String snNo;

    /**
     * 办阅时效（单位：秒）
     */
    private long seconds;
}
