package cn.szhg.api.sync.request;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * Description
 *
 * @author 30597
 * @since 2025-01-13 16:57
 */
@Data
public class UsersInfoGroupsRequestParam implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    private String groupValues;
}
