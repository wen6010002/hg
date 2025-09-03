package cn.szhg.profile.personal.vo.personal;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author jinwuang
 */
@Data
public class FamilyMemberInfoVO implements Serializable {
    @Serial
    private final static long serialVersionUID = 1L;

    /**
     * 与本人的关系
     */
    private String relation;

    /**
     * 家属姓名
     */
    private String familyMemberName;

    /**
     * 家属出生日期
     */
    private String familyMemberBirth;

    /**
     * 家属工作单位
     */
    private String familyMemberUnit;

    /**
     * 家属职务
     */
    private String familyMemberPost;

    /**
     * 家属政治面貌
     */
    private String familyMemberPolitical;

    /**
     * 家属现状
     */
    private String familyMemberSituation;

    /**
     * 家庭住址
     */
    private String homeAddress;
}
