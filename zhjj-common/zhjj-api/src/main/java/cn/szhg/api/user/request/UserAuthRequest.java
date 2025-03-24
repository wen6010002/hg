package cn.szhg.api.user.request;

import cn.szhg.base.request.BaseRequest;
import lombok.*;

/**
 * @author szdx Hollis
 */
@Setter
@Getter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class UserAuthRequest extends BaseRequest {

    private Long userId;
    private String realName;
    private String idCard;

}
