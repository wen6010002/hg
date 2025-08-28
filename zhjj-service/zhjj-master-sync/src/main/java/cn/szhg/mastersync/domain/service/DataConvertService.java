package cn.szhg.mastersync.domain.service;

import cn.gov.customs.casp.sdk.h4a.entity.OrganizationChildren;
import cn.gov.customs.casp.sdk.h4a.entity.UsersInGroups;
import cn.szhg.mastersync.domain.constant.ApprovalDeptType;
import cn.szhg.mastersync.domain.entity.master.SysUserDept;
import cn.szhg.mastersync.domain.entity.sync.SyncApprovalInfo;
import cn.szhg.mastersync.domain.entity.sync.SyncDeptInfo;
import cn.szhg.mastersync.domain.entity.sync.SyncUserAndUserDept;

import java.util.List;
import java.util.Map;

/**
 * Description
 *
 * @author 30597
 * @since 2025-02-28 16:01
 */
public interface DataConvertService {

    /**
     * 获取不同类型下的所有组织机构信息
     *
     * @return 组织机构信息
     */
    Map<String, List<OrganizationChildren>> getAllOrganizationChildren();

    /**
     * 同部门下的所有用户信息同
     *
     * @param type 1:派驻纪检组信息部门 2:领导部门，3所有部门
     * @return 用户信息和用户组信息
     */
    Map<String, List<UsersInGroups>> getAllUserInfoGroups(Map<String, List<OrganizationChildren>> groupInfos, ApprovalDeptType type);

    /**
     * 将组织机构信息转换为用户信息 以及用户部门信息
     *
     * @return 用户信息 以及用户部门信息
     */
    List<SyncUserAndUserDept> convertToUserAndUserDept(Map<String, List<OrganizationChildren>> groupInfos);

    /**
     * 将组织机构信息转换为部门信息
     *
     * @return 部门信息
     */
    List<SyncDeptInfo> convertToDeptInfo(Map<String, List<OrganizationChildren>> groupInfos);

    /**
     * 将组织机构信息转换为派驻纪检组信息
     *
     * @return 派驻纪检用户信息
     */
    List<SyncApprovalInfo> convertToPaizhuApprovalInfo(Map<String, List<OrganizationChildren>> groupInfos, Map<String, List<UsersInGroups>> userInfoMap);

    /**
     * 将组织机构信息转换为数据审批用户信息
     *
     * @return 数据审批用户信息
     */
    List<SyncApprovalInfo> converToDataApprovalInfo(Map<String, List<OrganizationChildren>> groupInfos, Map<String, List<UsersInGroups>> userInfoMap);

}
