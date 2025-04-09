package cn.szhg.agent.facade;

import cn.gov.customs.casp.sdk.h4a.entity.OrganizationChildren;
import cn.gov.customs.casp.sdk.h4a.entity.UsersInGroups;
import cn.szhg.agent.exception.AgentRemoteCallException;
import cn.szhg.api.sync.request.EncryptRequest;
import cn.szhg.api.sync.request.UsersInfoGroupsRequestParam;
import cn.szhg.api.sync.response.EncryptResponse;
import cn.szhg.api.sync.service.DataFromEncryptService;
import cn.szhg.api.sync.service.DataFromService;
import cn.szhg.base.exception.ErrorCode;
import cn.szhg.crypt.CryptoUtils;
import cn.szhg.crypt.util.EncryptData;
import cn.szhg.rpc.facade.Facade;
import com.alibaba.fastjson2.JSON;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboService;
import org.apache.dubbo.remoting.RemotingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.security.GeneralSecurityException;

import static cn.szhg.base.exception.BizErrorCode.REMOTE_CALL_RESPONSE_IS_NULL;

/**
 * 数据来源加密服务
 *
 * @author 30597
 * @since 2025-02-06 0:43
 */
@Component
@DubboService(actives = 30, version = "1.0.0")
@Slf4j
public class DataFromEncryptServiceImpl implements DataFromEncryptService {

    @Autowired
    private DataFromService dataFromService;
    @Autowired
    private CryptoUtils.HybridEncryptor hybridEncryptor;
    @Autowired
    private CryptoUtils.HybridDecryptor hybridDecryptor;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    @Facade
    public EncryptResponse getBeanOrganizationChildren(EncryptRequest request) {
        log.info("==================>获取信息1" );

        // 对请求参数进行解密
        Object decryptedData;
        try {
            decryptedData = decrypt(request, Object.class);
        } catch (Exception e) {
            throw new AgentRemoteCallException(e.getMessage(), REMOTE_CALL_RESPONSE_IS_NULL);
        }
        //2. 获取数据
        OrganizationChildren[] beanOrganizationChildren = dataFromService.getBeanOrganizationChildren();
        log.info("加密前响应的长度：{}", JSON.toJSONString(beanOrganizationChildren).length());
        //3. 对返回值进行加密
        EncryptResponse response;
        try {
            response = encrypt(beanOrganizationChildren);
        } catch (GeneralSecurityException | JsonProcessingException e) {
            throw new AgentRemoteCallException(e.getMessage(), REMOTE_CALL_RESPONSE_IS_NULL);
        }
        log.info("加密后响应的长度：{}", JSON.toJSONString(response).length());
        return response;
    }

    @Override
    @Facade
    public EncryptResponse getBeanUsersInfoGroups(EncryptRequest request) {
        log.info("==================>获取信息2" );
        //1. 对请求参数进行解密
        UsersInfoGroupsRequestParam usersInfoGroupsRequestParam;
        try {
            usersInfoGroupsRequestParam = decrypt(request, UsersInfoGroupsRequestParam.class);
        } catch (Exception e) {
            throw new AgentRemoteCallException(e.getMessage(), REMOTE_CALL_RESPONSE_IS_NULL);
        }

        //2. 获取数据
        UsersInGroups[] beanUsersInfoGroups = dataFromService.getBeanUsersInfoGroups(usersInfoGroupsRequestParam);
        log.info("加密前响应的长度：{}", JSON.toJSONString(beanUsersInfoGroups).length());

        //4. 对返回值进行加密
        EncryptResponse response;
        try {
            response = encrypt(beanUsersInfoGroups);
        } catch (GeneralSecurityException | JsonProcessingException e) {
            throw new AgentRemoteCallException(e.getMessage(), REMOTE_CALL_RESPONSE_IS_NULL);
        }

        log.info("加密后响应的长度：{}", JSON.toJSONString(response).length());
        return response;
    }


    private EncryptResponse encrypt(Object data) throws JsonProcessingException, GeneralSecurityException {
        String jsonStr = "";
        // 对返回值进行加密
        if (data != null) {
            jsonStr = objectMapper.writeValueAsString(data);
        }
        EncryptData encryptData = hybridEncryptor.encrypt(jsonStr.getBytes());
        return new EncryptResponse(encryptData.getData(), encryptData.getKey(), encryptData.getSign());

    }

    private <T> T decrypt(EncryptRequest request, Class<T> clazz) throws GeneralSecurityException, JsonProcessingException {
        // 对返回值进行解密
        byte[] decryptedData = hybridDecryptor.decrypt(
                request.getData(),
                request.getKey(),
                request.getSign()
        );
        //
        if (decryptedData == null || decryptedData.length == 0) {
            return null;
        }
        return objectMapper.readValue(new String(decryptedData), clazz);
    }
}
