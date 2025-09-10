package cn.szhg.machine.producer.domain.entity;

import lombok.Data;

import java.util.List;

/**
 * 关键字传输对象
 * 返回给Python程序的数据格式
 *
 * @author szdx Hollis
 */
@Data
public class KeywordDTO {
    
    /**
     * 关键字类型
     */
    private String type;
    
    /**
     * 关键字列表
     */
    private List<String> keywords;
    
    public KeywordDTO() {
    }
    
    public KeywordDTO(String type, List<String> keywords) {
        this.type = type;
        this.keywords = keywords;
    }
}