package cn.szhg.crypt.util;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

/**
 * 加密请求参数
 *
 * @author 30597
 * @since 2025-01-12 21:11
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EncryptData implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    //加密后的数据
    private String data;
    //加密后的密钥
    private String key;
    //签名
    private String sign;
}
