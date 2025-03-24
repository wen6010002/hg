package cn.szhg.sync.infrastructure.config;

import cn.gov.customs.casp.sdk.h4a.entity.OrganizationChildren;
import cn.gov.customs.casp.sdk.h4a.entity.UsersInGroups;
import cn.szhg.api.sync.request.EncryptRequest;
import cn.szhg.api.sync.request.UsersInfoGroupsRequestParam;
import cn.szhg.api.sync.response.EncryptResponse;
import cn.szhg.api.sync.service.DataFromEncryptService;
import cn.szhg.api.sync.service.DataFromService;
import cn.szhg.base.exception.BizErrorCode;
import cn.szhg.base.exception.RemoteCallException;
import cn.szhg.crypt.CryptoUtils;
import cn.szhg.crypt.util.EncryptData;
import com.alibaba.fastjson2.JSON;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.security.GeneralSecurityException;

/**
 * Description
 *
 * @author 30597
 * @since 2025-02-06 0:56
 */
@AllArgsConstructor
@Slf4j
public class DataFromServerConsumerImpl implements DataFromService {

    @Setter
    private DataFromEncryptService dataFromEncryptInterface;

    @Setter
    private CryptoUtils.HybridEncryptor hybridEncryptor;
    @Setter
    private CryptoUtils.HybridDecryptor hybridDecryptor;


    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public OrganizationChildren[] getBeanOrganizationChildren() {
        //构建请求参数
        EncryptRequest request;
        try {
            request = encrypt(null);

            //调用加密接口
            EncryptResponse response = dataFromEncryptInterface.getBeanOrganizationChildren(request);
            if (response == null) {
                throw new RemoteCallException("response is null", BizErrorCode.REMOTE_CALL_RESPONSE_IS_FAILED);
            }
            //解密返回值
            return decrypt(response, OrganizationChildren[].class);
        } catch (Exception e) {
            throw new RemoteCallException(e.getMessage(), BizErrorCode.REMOTE_CALL_RESPONSE_IS_FAILED);
        }
    }

    @Override
    public UsersInGroups[] getBeanUsersInfoGroups(UsersInfoGroupsRequestParam request) {
        //1.构建请求参数
        EncryptRequest encryptRequest;
        try {
            encryptRequest = encrypt(request);

            //2.调用加密接口
            EncryptResponse response = dataFromEncryptInterface.getBeanUsersInfoGroups(encryptRequest);

            if (response == null) {
                throw new RemoteCallException("response is null", BizErrorCode.REMOTE_CALL_RESPONSE_IS_FAILED);
            }
            //解密返回值
            return decrypt(response, UsersInGroups[].class);
        } catch (Exception e) {
            throw new RemoteCallException(e.getMessage(), BizErrorCode.REMOTE_CALL_RESPONSE_IS_FAILED);
        }
    }


    /**
     * 解密参数
     *
     * @param data
     * @return
     * @throws JsonProcessingException
     * @throws GeneralSecurityException
     */
    private EncryptRequest encrypt(Object data) throws JsonProcessingException, GeneralSecurityException {
        String jsonStr = "";
        // 对返回值进行加密
        if (data != null) {
            jsonStr = objectMapper.writeValueAsString(data);
        }
        EncryptData encryptData = hybridEncryptor.encrypt(jsonStr.getBytes());
        return new EncryptRequest(encryptData.getData(), encryptData.getKey(), encryptData.getSign());
    }

    private <T> T decrypt(EncryptResponse data, Class<T> clazz) throws GeneralSecurityException, JsonProcessingException {
        // 对返回值进行解密
        byte[] decryptedData = hybridDecryptor.decrypt(
                data.getData(),
                data.getKey(),
                data.getSign()
        );
        //

        //
        if (decryptedData == null || decryptedData.length == 0) {
            return null;
        }
        return objectMapper.readValue(new String(decryptedData), clazz);
    }
}
