package cn.szhg.profile.vo.politicalPortrait.supervise;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.util.Objects;

/**
 * 政治画像监督办文视图对象
 * 用于封装公文办阅的相关信息和时效统计
 *
 * @author jinwuang
 */
@Data
@TableName("yueban")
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

    private String snYear;

    private String snNo;

    private long seconds;

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        BanWenVO banWenVO = (BanWenVO) o;
        return Objects.equals(subject, banWenVO.subject) &&
                Objects.equals(snTitle, banWenVO.snTitle) &&
                Objects.equals(receiverName, banWenVO.receiverName) &&
                Objects.equals(operateTime, banWenVO.operateTime) &&
                Objects.equals(readDatetime, banWenVO.readDatetime) &&
                Objects.equals(days, banWenVO.days) &&
                Objects.equals(receiverFullPathName, banWenVO.receiverFullPathName) &&
                Objects.equals(snYear, banWenVO.snYear) &&
                Objects.equals(snNo, banWenVO.snNo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(subject, snTitle, receiverName, readDatetime, operateTime, days, receiverFullPathName, snYear, snNo);
    }
}
