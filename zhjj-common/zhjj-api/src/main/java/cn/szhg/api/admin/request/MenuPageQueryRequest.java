package cn.szhg.api.admin.request;

import cn.szhg.base.request.PageRequest;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class MenuPageQueryRequest extends PageRequest {

    private String name;

}
