package cn.szhg.tduck.treasure.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ExcelHeadDto {

    //行数
    private Integer startCell;
    //行数list
    private List<Integer> startCellList;


    //表头行map
    private Map<String,Integer> excelHeadMap;

    //常量行map

    private Map<String,String> constantHeadMap;

    //常量行map 的list
    private List<Map<String,String>> constantHeadList;

    //是否匹配
    private Boolean isMatch;

    //规则
    private String ruleName;

    //真实数据从那张表开始
    private int sheetNum;



}
