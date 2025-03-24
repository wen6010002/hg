package cn.szhg.api.sync.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;

/**
 * Description
 *
 * @author 30597
 * @since 2025-02-17 11:01
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class EncryptResponse implements java.io.Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    //加密后的数据
    private String data;
    //加密后的密钥
    private String key;
    //签名
    private String sign;
}
