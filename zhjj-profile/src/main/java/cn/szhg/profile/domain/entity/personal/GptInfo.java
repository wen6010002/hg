package cn.szhg.profile.domain.entity.personal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

/**
 * GPT信息
 *
 * @author jinwuang
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class GptInfo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private String instruction;

    private String dataJson;


}
