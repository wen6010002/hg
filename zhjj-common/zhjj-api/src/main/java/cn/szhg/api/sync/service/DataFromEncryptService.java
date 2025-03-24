package cn.szhg.api.sync.service;


import cn.szhg.api.sync.request.EncryptRequest;
import cn.szhg.api.sync.response.EncryptResponse;

/**
 * 数据来源加密接口
 *
 * @author 30597
 * @since 2025-02-06 0:38
 */
public interface DataFromEncryptService {
    EncryptResponse getBeanOrganizationChildren(EncryptRequest request);

    EncryptResponse getBeanUsersInfoGroups(EncryptRequest request);

}
