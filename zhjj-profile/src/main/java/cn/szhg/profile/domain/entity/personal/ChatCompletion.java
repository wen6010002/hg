package cn.szhg.profile.domain.entity.personal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.io.Serializable;
import java.util.List;


/**
 * 聊天内容
 *
 * @author jinwang
 */
@Data
@Builder
@Slf4j
@NoArgsConstructor(force = true)
@AllArgsConstructor
public class ChatCompletion implements Serializable {
    /**
     * 模型
     */
    private String model;

    /**
     * 提示
     */
    private String prompt;

    /**
     * 聊天内容
     */
    private List<ChatCompletionMessage> messages;

    private Boolean stream = false;

}


