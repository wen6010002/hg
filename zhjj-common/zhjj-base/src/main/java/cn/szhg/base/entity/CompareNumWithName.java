package cn.szhg.base.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class CompareNumWithName<T extends Number> {

    private String name;

    private T number;


}
