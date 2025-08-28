//package cn.szhg.tduck.framework.datapermission.helper;
//
//import cn.hutool.core.util.ObjectUtil;
//import lombok.AccessLevel;
//import lombok.NoArgsConstructor;
//import org.springframework.web.context.request.RequestAttributes;
//import org.springframework.web.context.request.RequestContextHolder;
//
//import java.util.HashMap;
//import java.util.Map;
//
///**
// * 数据权限助手
// *
// * @author tduck
// * @version 3.5.0
// */
//@NoArgsConstructor(access = AccessLevel.PRIVATE)
//@SuppressWarnings("unchecked cast")
//public class DataPermissionHelper {
//
//    private static final String DATA_PERMISSION_KEY = "data:permission";
//
//    public static <T> T getVariable(String key) {
//        Map<String, Object> context = getContext();
//        return (T) context.get(key);
//    }
//
//
//    public static void setVariable(String key, Object value) {
//        Map<String, Object> context = getContext();
//        context.put(key, value);
//    }
//
//    public static Map<String, Object> getContext() {
//        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
//        Object attribute = requestAttributes.getAttribute(DATA_PERMISSION_KEY, RequestAttributes.SCOPE_REQUEST);
//        if (ObjectUtil.isNull(attribute)) {
//            requestAttributes.setAttribute(DATA_PERMISSION_KEY, new HashMap<>(), RequestAttributes.SCOPE_REQUEST);
//            attribute = requestAttributes.getAttribute(DATA_PERMISSION_KEY, RequestAttributes.SCOPE_REQUEST);
//        }
//        if (attribute instanceof Map) {
//            return (Map<String, Object>) attribute;
//        }
//        throw new NullPointerException("data permission context type exception");
//    }
//}
