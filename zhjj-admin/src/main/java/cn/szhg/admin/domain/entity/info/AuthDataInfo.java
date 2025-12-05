package cn.szhg.admin.domain.entity.info;

import lombok.Data;

import java.util.List;

@Data
public class AuthDataInfo {

    private String modelId;

    private List<String> selectedIds;
}
