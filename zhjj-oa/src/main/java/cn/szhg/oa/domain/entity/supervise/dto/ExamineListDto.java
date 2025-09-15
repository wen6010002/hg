package cn.szhg.oa.domain.entity.supervise.dto;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 量化评估打分列表DTO
 */
@Data
public class ExamineListDto implements Serializable {

    /**
     * ID
     */
    private String id;

    /**
     * 名称
     */
    private String name;

    /**
     * 用户名
     */
    private String userName;

    /**
     * 创建时间
     */
    private String createTime;

    @Serial
    private static final long serialVersionUID = 1L;
}