package cn.szhg.admin.domain.entity.info;

import lombok.Data;

import java.util.List;

@Data
public class AuthRoleInfo {

    private String name;

    private List<String> selectedIds;
}