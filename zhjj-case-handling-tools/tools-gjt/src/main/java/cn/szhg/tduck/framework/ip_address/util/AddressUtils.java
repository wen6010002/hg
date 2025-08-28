//package cn.szhg.tduck.framework.ip_address.util;
//
//import cn.hutool.core.net.NetUtil;
//import cn.hutool.core.util.StrUtil;
//import cn.hutool.http.HtmlUtil;
//
//import cn.szhg.tduck.framework.ip_address.core.Ip2regionSearcher;
//import cn.szhg.tduck.framework.ip_address.core.IpInfo;
//import cn.szhg.tduck.framework.ip_address.impl.Ip2regionSearcherImpl;
//import lombok.AccessLevel;
//import lombok.NoArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//
///**
// * 获取地址类
// *
// * @author Lion Li
// */
//@Slf4j
//@NoArgsConstructor(access = AccessLevel.PRIVATE)
//public class AddressUtils {
//    // 未知地址
//    public static final String UNKNOWN = "XX XX";
//    private static final Ip2regionSearcher searcher = new Ip2regionSearcherImpl();
//
//    public static String getRealAddressByIP(String ip) {
//        if (StrUtil.isBlank(ip)) {
//            return UNKNOWN;
//        }
//        // 内网不查询
//        ip = "0:0:0:0:0:0:0:1".equals(ip) ? "127.0.0.1" : HtmlUtil.cleanHtmlTag(ip);
//        if (NetUtil.isInnerIP(ip)) {
//            return "内网IP";
//        }
//        IpInfo ipInfo = searcher.memorySearch(ip);
//        if (ipInfo == null) {
//            return StrUtil.EMPTY;
//        }
//        return String.format("%s-%s", ipInfo.getProvince(), ipInfo.getCity());
//    }
//}
