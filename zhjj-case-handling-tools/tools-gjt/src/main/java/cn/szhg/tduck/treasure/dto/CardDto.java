package cn.szhg.tduck.treasure.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CardDto {

    private String name;

    private BigDecimal amount;

    private Long number;

    private String type;

    private List<String> locations; // 存储多个交易地点


    public CardDto(String name, BigDecimal amount, Long number, String type, String location) {
        this.name = name;
        this.amount = amount != null ? amount : BigDecimal.ZERO;
        this.number = number != null ? number : 0L;
        this.type = type;
        this.locations = new ArrayList<>();
        if (location != null && !location.isEmpty()) {
            this.locations.add(location);
        }
    }

    /**
     * 合并另一个 CardDto 的金额、次数和地点
     */
    public void merge(CardDto other) {
        if (other == null || !this.name.equals(other.name) || !this.type.equals(other.type)) {
            return;
        }
        this.amount = this.amount.add(other.amount);
        this.number += other.number;
        this.locations.addAll(other.locations);
    }

    /**
     * 获取去重后的地点字符串（逗号分隔）
     */
    public String getLocationString() {
        return String.join(",", locations);
    }
}
