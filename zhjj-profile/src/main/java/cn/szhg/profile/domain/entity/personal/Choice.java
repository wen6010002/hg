package cn.szhg.profile.domain.entity.personal;

import lombok.Data;
import lombok.ToString;

/**
 * Description
 *
 * @author jinwuang
 */
@Data
@ToString
public class Choice {
    private Integer index;

    private ChatCompletionMessage message;
}
