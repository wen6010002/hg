package cn.szhg.admin.domain.entity.request;

import cn.szhg.base.request.PageRequest;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class MenuPageQueryRequest extends PageRequest {

    /**
     * 菜单名称（模糊查询）
     */
    private String name;

    /**
     * 菜单类型
     */
    private String type;

}
