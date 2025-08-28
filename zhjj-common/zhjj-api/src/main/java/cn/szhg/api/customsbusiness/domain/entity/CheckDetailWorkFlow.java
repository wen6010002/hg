package cn.szhg.api.customsbusiness.domain.entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 查验流程日志统一回参
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CheckDetailWorkFlow implements Serializable {

    /** 任务类型 */
    private String taskType;

    /** 任务状态 */
    private String taskName;

    /** 任务操作 */
    private String actionName;

    /** 任务内容 */
    private String taskContent;

    /** 执行部门 */
    private String deptName;

    /** 执行人 */
    private String actionPerson;

    /** 执行时间 */
    private String createTime;


}

