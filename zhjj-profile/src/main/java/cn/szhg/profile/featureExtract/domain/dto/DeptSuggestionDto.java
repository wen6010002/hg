package cn.szhg.profile.featureExtract.domain.dto;

import lombok.Data;

@Data
public class DeptSuggestionDto {
    private String cust;   // 海关简称
    private String code;   // 部门编号
    private String name;   // 部门名称

    // 用于最终拼接输出
    public String getCombined() {
        return (cust != null ? cust : "") +
               (name != null ? name : "") +
               "||" +
               (code != null ? code : "");
    }
}