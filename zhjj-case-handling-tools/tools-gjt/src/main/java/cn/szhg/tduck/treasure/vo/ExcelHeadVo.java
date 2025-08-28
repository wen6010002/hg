package cn.szhg.tduck.treasure.vo;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ExcelHeadVo {
    List<String> modelHead;
    List<String> excelHead;
}
