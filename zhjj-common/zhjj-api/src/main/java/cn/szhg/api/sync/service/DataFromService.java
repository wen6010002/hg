package cn.szhg.api.sync.service;

import cn.gov.customs.casp.sdk.h4a.entity.OrganizationChildren;
import cn.gov.customs.casp.sdk.h4a.entity.UsersInGroups;
import cn.szhg.api.sync.request.UsersInfoGroupsRequestParam;

/**
 * 数据来源服务
 *
 * @author 数据来源服务
 * @since 2025-01-10 15:15
 */

public interface DataFromService {
    OrganizationChildren[] getBeanOrganizationChildren();

    UsersInGroups[] getBeanUsersInfoGroups(UsersInfoGroupsRequestParam request);

}
