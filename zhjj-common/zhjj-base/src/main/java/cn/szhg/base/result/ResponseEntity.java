package cn.szhg.base.result;


import org.springframework.http.HttpStatus;

/**
 * @author wangtiefu
 * @description 数据返回体
 */
public class ResponseEntity<T> {

    /**
     * 状态码 200操作成功 500操作失败
     */
    private int status;

    /**
     * 返回信息
     */
    private Object message;

    /**
     * 数据
     */
    private T body;

    public static <T> ResponseEntity<T> ok() {
        ResponseEntity<T> responseEntity = new ResponseEntity<>();
        responseEntity.message = "操作成功";
        responseEntity.status = HttpStatus.OK.value();
        return responseEntity;
    }

    public static <T> ResponseEntity<T> ok(String message) {
        ResponseEntity<T> responseEntity = new ResponseEntity<>();
        responseEntity.message = message;
        responseEntity.status = HttpStatus.OK.value();
        return responseEntity;
    }

    public static <T> ResponseEntity<T> ok(T body) {
        ResponseEntity<T> responseEntity = new ResponseEntity<>();
        responseEntity.message = "操作成功";
        responseEntity.status = HttpStatus.OK.value();
        responseEntity.body = body;
        return responseEntity;
    }

    public static <T> ResponseEntity<T> error(HttpStatus httpCode, Object message) {
        ResponseEntity<T> responseEntity = new ResponseEntity<>();
        responseEntity.message = message;
        responseEntity.status = httpCode.value();
        return responseEntity;
    }

    public int getStatus() {
        return status;
    }

    public Object getMessage() {
        return message;
    }

    public T getBody() {
        return body;
    }
}
