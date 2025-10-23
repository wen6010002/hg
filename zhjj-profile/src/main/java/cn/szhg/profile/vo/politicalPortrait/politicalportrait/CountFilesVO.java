package cn.szhg.profile.vo.politicalPortrait.politicalportrait;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 统计会议材料数量VO
 *
 * @author jinwuang
 */
@Data
@AllArgsConstructor
public class CountFilesVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    /**
     * 民主生活会
     */
    private Integer democraticNum;

    /**
     * 会商会
     */
    private Integer consultativeNum;

    /**
     * 全面从严治党
     */
    private Integer partyNum;
}
