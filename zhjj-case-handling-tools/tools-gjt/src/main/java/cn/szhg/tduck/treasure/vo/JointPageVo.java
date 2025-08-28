package cn.szhg.tduck.treasure.vo;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class JointPageVo<T> {

    private List<T> records;
    private Integer total;
    private Long size;
    private Long current;
    private Long pages;
}
