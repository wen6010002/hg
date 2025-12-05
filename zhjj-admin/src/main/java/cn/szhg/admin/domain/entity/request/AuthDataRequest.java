package cn.szhg.admin.domain.entity.request;

import cn.szhg.admin.domain.entity.info.AuthDataInfo;
import lombok.Data;

import java.util.List;

@Data
public class AuthDataRequest {

    private String userId;

    /**
     * 公共部分：每个模块对应的选择列表
     */
    private List<AuthDataInfo> selectedIds;
}
