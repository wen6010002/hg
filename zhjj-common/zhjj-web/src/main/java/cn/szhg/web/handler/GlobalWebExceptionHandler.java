package cn.szhg.web.handler;


import cn.szhg.base.exception.BizException;
import cn.szhg.base.exception.SystemException;
import cn.szhg.web.vo.Result;
import com.google.common.collect.Maps;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.method.annotation.HandlerMethodValidationException;

import java.util.Map;

import static cn.szhg.base.response.ResponseCode.SYSTEM_ERROR;

/**
 * @author szdx Hollis
 */
@ControllerAdvice
@Slf4j
public class GlobalWebExceptionHandler {

    /**
     * 自定义方法参数校验异常处理器
     *
     * @param ex  异常信息
     * @return 错误信息
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ResponseBody
    public Map<String, String> handleValidationExceptions(MethodArgumentNotValidException ex) {
        log.error("MethodArgumentNotValidException occurred.", ex);
        Map<String, String> errors = Maps.newHashMapWithExpectedSize(1);
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        return errors;
    }

    /**
     * 自定义方法参数校验异常处理器
     *
     * @param ex 方法参数校验异常
     * @return 错误信息
     */
    @ExceptionHandler(HandlerMethodValidationException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ResponseBody
    public Result<String> handlerMethodValidationException(HandlerMethodValidationException ex) {
        log.error("MethodArgumentNotValidException occurred.", ex);
        Result<String> result = new Result<>();
        String errorMessage = StringUtils.join(ex.getDetailMessageArguments(), ",");
        result.setCode("METHOD_VALIDATION_EXCEPTION");
        result.setMessage(errorMessage);
        result.setSuccess(false);
        return result;
    }

    /**
     * 自定义业务异常处理器
     *
     * @param bizException 业务异常
     * @return            错误信息
     */
    @ExceptionHandler(BizException.class)
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    public Result<String> exceptionHandler(BizException bizException) {
        log.error("bizException occurred.", bizException);
        Result<String> result = new Result<>();
        result.setCode(bizException.getErrorCode().getCode());
        if (bizException.getMessage() == null) {
            result.setMessage(bizException.getErrorCode().getMessage());
        } else {
            result.setMessage(bizException.getMessage());
        }
        result.setSuccess(false);
        return result;
    }

    /**
     * 自定义系统异常处理器
     *
     * @param systemException 系统异常
     * @return 错误信息
     */
    @ExceptionHandler(SystemException.class)
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    public Result<String> systemExceptionHandler(SystemException systemException) {
        log.error("systemException occurred.", systemException);
        Result<String> result = new Result<>();
        result.setCode(systemException.getErrorCode().getCode());
        if (systemException.getMessage() == null) {
            result.setMessage(systemException.getErrorCode().getMessage());
        } else {
            result.setMessage(systemException.getMessage());
        }
        result.setSuccess(false);
        return result;
    }

    /**
     * 自定义系统异常处理器
     *
     * @param throwable 系统异常
     * @return 错误信息
     */
    @ExceptionHandler(Throwable.class)
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    public Result<String> throwableHandler(Throwable throwable) {
        log.error("throwable occurred.", throwable);
        Result<String> result = new Result<>();
        result.setCode(SYSTEM_ERROR.name());
        result.setMessage("哎呀，当前网络比较拥挤，请您稍后再试~");
        result.setSuccess(false);
        return result;
    }
}
