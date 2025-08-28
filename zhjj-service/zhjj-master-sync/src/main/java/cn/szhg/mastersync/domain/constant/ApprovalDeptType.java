package cn.szhg.mastersync.domain.constant;

import lombok.Getter;

import java.util.List;
import java.util.stream.Stream;

/**
 * Description
 *
 * @author 30597
 * @since 2025-03-03 16:05
 */
@Getter
public enum ApprovalDeptType {
    /**
     * 派驻纪检组信息部门
     */
    PAIZHU("派驻纪检组信息部门", List.of("派驻纪检组单位领导组", "派驻纪检组部门收发", "派驻纪检组部门管理员", "派驻纪检组部门负责人")),
    /**
     * 领导部门
     */
    LEADER("领导部门", List.of("总关关领导", "总关部门负责人", "单位领导组", "总关部门科室负责人", "总关部门中层领导", "三级机构负责人", "三级机构单位领导组", "三级机构科室负责人", "三级机构中层领导", "隶属关负责人", "隶属关科室负责人", "隶属关中层领导", "事业单位领导组", "事业单位负责人", "事业单位科室负责人", "事业单位中层领导", "单位副局长组")),
    /**
     * 所有部门
     */
    ALL("所有部门", Stream.of(PAIZHU, LEADER).flatMap(approvalDeptType -> approvalDeptType.getDeptList().stream()).toList());

    private final String desc;

    private final List<String> deptList;

    ApprovalDeptType(String desc, List<String> deptList) {
        this.desc = desc;
        this.deptList = deptList;
    }
}
