package cn.szhg.profile.featureExtract.domain.entity;

import lombok.Data;

/**
 * 字段映射封装类
 */
@Data
public class FieldMapping {
    private final String codeField;
    private final String nameField;
    private final String timeField;
    private final String deptCodeField;
    private final String deptNameField;
    private final String result;

    // 全参构造（用于人员）
    public FieldMapping(String code, String name, String time, String deptCode, String deptName, String result) {
        this.codeField = code;
        this.nameField = name;
        this.timeField = time;
        this.deptCodeField = deptCode;
        this.deptNameField = deptName;
        this.result = result;
    }

    // 简化构造（用于单位/车辆等，无时间/部门）
    public FieldMapping(String code, String name) {
        this(code, name, null, null, null, null);
    }

    // 简化构造（用于单位/车辆等，无时间/部门）
    public FieldMapping(String code, String time, String result) {
        this(code, null, time, null, null, result);
    }
}