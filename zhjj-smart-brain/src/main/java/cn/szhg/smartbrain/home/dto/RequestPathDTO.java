package cn.szhg.smartbrain.home.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 拦截请求的入参对象
 *
 * @author bwx
 * @date 2025-04-15 13:41:39
 */
@Data
public class RequestPathDTO {

    /**
     * 请求路径:必填
     */
    @NotBlank( message = "请求路径不能为空")
    private String requestPath;
}
