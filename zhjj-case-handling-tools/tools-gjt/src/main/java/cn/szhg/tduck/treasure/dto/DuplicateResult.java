package cn.szhg.tduck.treasure.dto;

import lombok.Data;

@Data
public class DuplicateResult {
    private String codeStr;
    private String ids; // GROUP_CONCAT 结果

}
