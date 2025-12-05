package cn.szhg.admin.domain.entity.vo;

import cn.szhg.api.admin.response.data.UserModelCustomInfo;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;
@Data
public class UserModelCustomVO implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    private String modelId;

    private List<UserModelCustomInfo> list;

    private List<String> selectedIds;

}
