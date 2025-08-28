//package cn.szhg.tduck.config;
//
//import com.anji.captcha.service.CaptchaCacheService;
//import jakarta.annotation.Resource;
//import org.springframework.beans.factory.annotation.Qualifier;
//
//
//
///**
// * Captcha滑动验证码服务*
// *
// * @author smalljop
// */
//public class CaptchaCacheServiceProvider  {
//
//    /**
//     * 缓存类型
//     */
//    private static final String REDIS = "redis";
//
////    @Resource
////    @Qualifier("redisTemplate")
////    private RedisTemplate<String, String> redisTemplate;
////
////    @Override
////    public void set(String key, String value, long expiresInSeconds) {
////        redisTemplate.opsForValue().set(key, value, expiresInSeconds, TimeUnit.SECONDS);
////    }
////
////    @Override
////    public boolean exists(String key) {
////        return Boolean.TRUE.equals(redisTemplate.hasKey(key));
////    }
////
////    @Override
////    public void delete(String key) {
////        redisTemplate.delete(key);
////    }
////
////    @Override
////    public String get(String key) {
////        return redisTemplate.opsForValue().get(key);
////    }
////
////    @Override
////    public String type() {
////        return REDIS;
////    }
//
//}