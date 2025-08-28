package cn.szhg.tduck.exception;

import cn.hutool.core.exceptions.ValidateException;

import cn.szhg.tduck.common.constant.ResponseCodeConstants;
import cn.szhg.tduck.common.exception.AuthorizationException;
import cn.szhg.tduck.common.exception.BaseException;
import cn.szhg.tduck.common.exception.FileException;
import cn.szhg.tduck.common.util.Result;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.poifs.filesystem.OfficeXmlFileException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.NoHandlerFoundException;

/**
 * 异常处理器
 *
 * @author smalljop
 */
@RestControllerAdvice
@Slf4j
public class BaseExceptionHandler {

    @ExceptionHandler(NoHandlerFoundException.class)
    public Result<?> handlerNoFoundException(NoHandlerFoundException e) {
        log.error(e.getMessage(), e);
        return Result.failed(ResponseCodeConstants.NOT_FOUND, "路径不存在，请检查路径是否正确");
    }

    @ExceptionHandler(AuthorizationException.class)
    public Result<?> handlerAuthorizationException(AuthorizationException e) {
        log.error(e.getMessage(), e);
        return Result.failed(ResponseCodeConstants.UNAUTHORIZED, "登录状态过期");
    }

    @ExceptionHandler(DuplicateKeyException.class)
    public Result<?> handleDuplicateKeyException(DuplicateKeyException e) {
        log.error(e.getMessage(), e);
        return Result.failed("数据库中已存在该记录");
    }

    @ExceptionHandler({ValidateException.class})
    public Result<?> handleValidateException(ValidateException e) {
        log.error(e.getMessage(), e);
        return Result.failed(e.getMessage());
    }

    @ResponseBody
    @ExceptionHandler(value = MissingServletRequestParameterException.class)
    public Object handleMissingServletRequestParameterException(MissingServletRequestParameterException e) {
        log.error("System Exception:{}", e.getMessage());
        return Result.failed(e.getMessage());
    }

    @ExceptionHandler(value = DataIntegrityViolationException.class)
    public Object handleDataIntegrityViolationException(DataIntegrityViolationException e) {
        log.error("System Exception:{}", e.getMessage());
        return Result.failed(e.getMessage());
    }

    /**
     * 方法参数未通过校验
     *
     * @param e 方法参数
     */
    @ExceptionHandler(value = MethodArgumentNotValidException.class)
    public Result<?> handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {
        log.error("params error", e);
        return Result.failed("params error");
    }

    /**
     * 处理微信异常
     * 没有配置错误也不返回500给前端 降低使用配置
     */
//    @ExceptionHandler(WxErrorException.class)
//    public Result<?> handleWxException(WxErrorException e) {
//        log.error(e.getMessage(), e);
//        return Result.success(e.getMessage());
//    }

    /**
     * 基础异常
     */
    @ExceptionHandler(BaseException.class)
    public Result<?> handleBaseException(BaseException e) {
        return Result.restResult(null, e.getCode(), e.getMessage());
    }

    @ExceptionHandler(Exception.class)
    public Result<?> handleException(Exception e) {
        log.error(e.getMessage(), e);
        e.printStackTrace();
        return Result.failed(e.getMessage());
    }




    /**
     * 文件格式异常
     */
    @ExceptionHandler(value = FileException.class)
    public Result<?> handleFileException(FileException e) {
        log.error(e.getMessage(), e);
        return Result.failed("文件解析错误！");
    }

    /**
     * excel版本异常
     */
    @ExceptionHandler(value = OfficeXmlFileException.class)
    public Result<?> handleExcelVersionException(OfficeXmlFileException e) {
        log.error(e.getMessage(), e);
        return Result.failed("excel版本异常(xlsx,xls)，请修改文件格式！");
    }



}
