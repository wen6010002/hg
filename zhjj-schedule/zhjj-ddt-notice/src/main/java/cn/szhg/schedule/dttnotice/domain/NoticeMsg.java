package cn.szhg.schedule.dttnotice.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 发送信息
 *
 * @author 30597
 * @since 2025-07-31 10:46
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class NoticeMsg {

    private String modelCode;
    private String count;
    private String customsCode;
    private String status;
    private String modelName;
    // 待发送信息
    private List<Map<String, String>> notices;

}
