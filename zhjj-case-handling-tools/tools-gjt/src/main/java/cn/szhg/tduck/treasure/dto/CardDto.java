package cn.szhg.tduck.treasure.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CardDto {

    private String name;
    private BigDecimal amount;
    private Long number;

    private String type;
}
