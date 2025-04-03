package cn.szhg.tduck.common.exception;

/**
 * @description: 业务异常
 * @author: smalljop
 * @create: 2018-09-13 10:19
 **/
public class BusinessException extends BaseException {
    private static final long serialVersionUID = 1L;
    private static final int CODE = 501;
    private String msg;


    public BusinessException(String msg) {
        super(msg, BusinessException.CODE);
    }
}
