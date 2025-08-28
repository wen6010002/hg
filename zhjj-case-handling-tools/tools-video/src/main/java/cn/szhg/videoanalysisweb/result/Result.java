package cn.szhg.videoanalysisweb.result;

import cn.szhg.videoanalysisweb.domain.constant.ResponseCodeConstants;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * @author wangtiefu
 * @description 数据返回体
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class Result<T> implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 状态码 （默认成功为200，异常为500）
     */

    private int code = ResponseCodeConstants.SUCCESS;
    /**
     * 信息
     */
    private String msg;
    /**
     * 数据
     */
    private T data;

    private boolean success;

    public static <T> Result<T> success() {
        return restResult(null, ResponseCodeConstants.SUCCESS, null, true);
    }


    public static <T> Result<T> success(T data) {
        return restResult(data, ResponseCodeConstants.SUCCESS, null, true);
    }

    public static <T> Result<T> success(T data, String msg) {
        return restResult(data, ResponseCodeConstants.SUCCESS, msg, true);
    }

    public static <T> Result<T> successMsg(String msg) {
        return restResult(null, ResponseCodeConstants.SUCCESS, msg, true);
    }

    public static <T> Result<T> isSuccess(boolean flag) {
        return flag ? success() : failed();
    }

    public static <T> Result<T> failed() {
        return restResult(null, ResponseCodeConstants.FAIL, null, false);
    }


    public static <T> Result<T> failed(int code, String msg) {
        return restResult(null, code, msg, false);
    }

    public static <T> Result<T> failed(String msg) {
        return restResult(null, ResponseCodeConstants.FAIL, msg, false);
    }

    public static <T> Result<Object> failed(IResultCode resultCode) {
        return restResult(null,Integer.valueOf(resultCode.getCode()), resultCode.getMsg(), false);
    }


    public static <T> Result<T> failed(String msg, T data) {
        return restResult(data, ResponseCodeConstants.FAIL, msg, false);
    }


    public static <T> Result<T> restResult(T data, Integer code, String msg, boolean success) {
        Result<T> apiResult = new Result<>();
        apiResult.setCode(code);
        apiResult.setData(data);
        apiResult.setMsg(msg);
        apiResult.setSuccess(success);
        return apiResult;
    }

}
