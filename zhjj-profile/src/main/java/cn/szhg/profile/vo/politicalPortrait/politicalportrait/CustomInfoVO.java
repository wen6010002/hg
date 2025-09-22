package cn.szhg.profile.vo.politicalPortrait.politicalportrait;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

/**
 * 海关单位信息视图对象
 * 用于封装海关关区和部门的基础信息数据
 *
 * @author jinwuang
 */
@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomInfoVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 关区Id
     */
    private String customId;

    /**
     * 关区组Id
     */
    private String groupId;

    /**
     * 关区名称
     */
    private String customName;

    /**
     * 关区组名称
     */
    private String groupName;

    /**
     * 关区编号
     */
    private String customCode;

    /**
     * 简称
     */
    private String simpleGroupName;

    /**
     * 排序
     */
    private Integer sort;
}
