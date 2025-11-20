package cn.szhg.profile.domain.entity.personal;

import lombok.Data;
import lombok.ToString;
import java.io.Serializable;
import java.util.List;
import java.util.Optional;

/**
 * 聊天响应
 *
 * @author jin
 */
@Data
@ToString
public class ChatResponse implements Serializable {

    private String id;

    private String object;

    private String model;

    private String created;

    private List<Choice> choices;


    public ChatCompletionMessage getMessage() {
        return Optional.ofNullable(choices)
                .filter(choices -> !choices.isEmpty())
                .map(List::getFirst)
                .map(Choice::getMessage)
                .orElse(null);
    }


}
