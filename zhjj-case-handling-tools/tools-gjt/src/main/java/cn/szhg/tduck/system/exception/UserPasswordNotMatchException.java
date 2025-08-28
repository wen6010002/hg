package cn.szhg.tduck.system.exception;


import cn.szhg.tduck.common.exception.BaseException;

/**
 * 用户密码不正确或不符合规范异常类
 *
 * @author smalljop
 */
public class UserPasswordNotMatchException extends BaseException {

    public UserPasswordNotMatchException(String msg) {
        super(msg);
    }
}
