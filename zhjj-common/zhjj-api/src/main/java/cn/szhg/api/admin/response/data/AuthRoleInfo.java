package cn.szhg.api.admin.response.data;

import lombok.Data;

import java.util.List;

@Data
public class AuthRoleInfo {

    private String name;

    private List<String> selectedIds;
}