package cn.szhg.auth.infrastructure.config;


import cn.gov.customs.casp.sdk.h4a.sso.IPassportSSO;
import cn.gov.customs.casp.sdk.h4a.sso.passport.Ticket;
import cn.szhg.auth.context.UseContext;
import cn.szhg.base.utils.IPUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * 集成三统一系统的登录功能
 */
public class MyPassPortSSO implements IPassportSSO {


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
        System.out.println("关号:" + ticket.getLn());
        UseContext.setCurrentCustomsCode(ticket.getLn());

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

    @Override
    public String getRemoteAddr(HttpServletRequest request) {
        return IPUtil.getIpAddress(request);
    }
}
