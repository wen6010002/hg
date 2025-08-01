package cn.szhg.tduck.personnel.entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Map;

@Data
@Accessors(chain = true)
@AllArgsConstructor
@NoArgsConstructor
public class PersonnelRuleEntity implements Serializable {

    private Integer sort;

    private String name;

    private Map<String,String> ruleMap;
}
