package cn.szhg.auth.infrastructure.config;


import cn.gov.customs.casp.sdk.h4a.sso.IPassportSSO;
import cn.gov.customs.casp.sdk.h4a.sso.passport.Ticket;
import cn.szhg.auth.context.UseContext;
import cn.szhg.base.utils.IPUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
 * 集成三统一系统的登录功能
 */
@Slf4j
public class MyPassPortSSO implements IPassportSSO {
    private String gatewayURL;


    /**
     * 三统一系统登录成功后的回调接口
     *
     * @param ticket              三统一系统登录成功后返回的票据信息
     * @param httpServletRequest
     * @param httpServletResponse
     * @param s
     */
    @Override
    public void Login(Ticket ticket, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, String s) {
        System.out.println("======================自定义Login===================");
//        System.out.println("关号:" + ticket.getLn());
//        UseContext.setCurrentCustomsCode(ticket.getLn());

    }


    /**
     * 销毁三统一系统登录后的token信息
     *
     * @param httpServletRequest
     * @param httpServletResponse
     */
    @Override
    public void LogOut(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) {
        System.out.println("======================自定义LogOut===================");
    }

    /**
     * 获取真实的客户端IP
     * @param request 请求
     * @return 请求IP
     */
    @Override
    public String getRemoteAddr(HttpServletRequest request) {
        String ip = IPUtil.getIpAddress(request);
        log.warn("getRemoteAddr: 请求：{} ", ip);
        return IPUtil.getIpAddress(request);
    }

    /**
     * 重新设置请求的URL为网关地址
     * @param request
     * @return
     */
    @Override
    public String getRequestURL(HttpServletRequest request) {
        String requestURL = IPUtil.getRequestURL(request);
        log.warn("getRequestURL: 请求：{} ", requestURL);
        return requestURL;
    }
}
