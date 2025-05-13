//package cn.szhg.tduck.config;
//
//import com.fasterxml.jackson.annotation.JsonAutoDetect;
//import com.fasterxml.jackson.annotation.PropertyAccessor;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.fasterxml.jackson.databind.jsontype.impl.LaissezFaireSubTypeValidator;
//import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
//import jakarta.annotation.Resource;
//import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
////import org.springframework.data.redis.connection.RedisConnectionFactory;
////import org.springframework.data.redis.serializer.Jackson2JsonRedisSerializer;
////import org.springframework.data.redis.serializer.StringRedisSerializer;
//
///**
// * 内嵌redis配置
// *
// * @author WuChaoRun
// * @createTime 2024/3/7 10:41:31
// */
//@Configuration
//@ConditionalOnProperty(value = "spring.redis.embedded", havingValue = "true")
//public class RedisEmbeddedConfig {
//    /**
//     * 注入 RedisConnectionFactory
//     */
////    @Resource
////    RedisConnectionFactory redisConnectionFactory;
////
////    /**
////     * 实例化 RedisTemplate 对象
////     *
////     * @return RedisTemplate
////     */
////    @Bean
////    public RedisTemplate<String, Object> functionDomainRedisTemplate() {
////        RedisTemplate<String, Object> redisTemplate = new RedisTemplate<>();
////        initDomainRedisTemplate(redisTemplate, redisConnectionFactory);
////        return redisTemplate;
////    }
////
////    /**
////     * 设置数据存入 redis 的序列化方式
////     *
////     * @param redisTemplate redisTemplate对象
////     * @param factory       工厂
////     */
////    private void initDomainRedisTemplate(RedisTemplate<String, Object> redisTemplate, RedisConnectionFactory factory) {
////        redisTemplate.setConnectionFactory(factory);
////        redisTemplate.setValueSerializer(serializer());
////        StringRedisSerializer stringRedisSerializer = new StringRedisSerializer();
////        // 使用StringRedisSerializer来序列化和反序列化redis的key值
////        redisTemplate.setKeySerializer(stringRedisSerializer);
////        // hash的key也采用String的序列化方式
////        redisTemplate.setHashKeySerializer(stringRedisSerializer);
////        // hash的value序列化方式采用jackson
////        redisTemplate.setHashValueSerializer(serializer());
////        redisTemplate.afterPropertiesSet();
////    }
////
////    private Jackson2JsonRedisSerializer<Object> serializer() {
////        // 使用Jackson2JsonRedisSerializer来序列化和反序列化redis的value值
////        Jackson2JsonRedisSerializer<Object> jackson2JsonRedisSerializer = new Jackson2JsonRedisSerializer<>(Object.class);
////        ObjectMapper objectMapper = new ObjectMapper().registerModule(new JavaTimeModule());
////
////        // 指定要序列化的域，field,get和set,以及修饰符范围，ANY是都有包括private和public
////        objectMapper.setVisibility(PropertyAccessor.ALL, JsonAutoDetect.Visibility.ANY);
////
////        // 指定序列化输入的类型，类必须是非final修饰的，final修饰的类，比如String,Integer等会跑出异常
////        objectMapper.activateDefaultTyping(LaissezFaireSubTypeValidator.instance, ObjectMapper.DefaultTyping.NON_FINAL);
////
////        jackson2JsonRedisSerializer.setObjectMapper(objectMapper);
////        return jackson2JsonRedisSerializer;
////    }
////
////    /**
////     * 实例化 HashOperations 对象,可以使用 Hash 类型操作
////     *
////     * @param redisTemplate redisTemplate对象
////     * @return HashOperations<String, String, Object>
////     */
////    @Bean
////    public HashOperations<String, String, Object> hashOperations(RedisTemplate<String, Object> redisTemplate) {
////        return redisTemplate.opsForHash();
////    }
////
////    /**
////     * 实例化 ValueOperations 对象,可以使用 String 操作
////     *
////     * @param redisTemplate redisTemplate对象
////     * @return ValueOperations<String, Object>
////     */
////    @Bean
////    public ValueOperations<String, Object> valueOperations(RedisTemplate<String, Object> redisTemplate) {
////        return redisTemplate.opsForValue();
////    }
////
////    /**
////     * 实例化 ListOperations 对象,可以使用 List 操作
////     *
////     * @param redisTemplate redisTemplate对象
////     * @return ListOperations<String, Object>
////     */
////    @Bean
////    public ListOperations<String, Object> listOperations(RedisTemplate<String, Object> redisTemplate) {
////        return redisTemplate.opsForList();
////    }
////
////    /**
////     * 实例化 SetOperations 对象,可以使用 Set 操作
////     *
////     * @param redisTemplate redisTemplate对象
////     * @return SetOperations<String, Object>
////     */
////    @Bean
////    public SetOperations<String, Object> setOperations(RedisTemplate<String, Object> redisTemplate) {
////        return redisTemplate.opsForSet();
////    }
////
////    /**
////     * 实例化 ZSetOperations 对象,可以使用 ZSet 操作
////     *
////     * @param redisTemplate redisTemplate对象
////     * @return ZSetOperations<String, Object>
////     */
////    @Bean
////    public ZSetOperations<String, Object> zSetOperations(RedisTemplate<String, Object> redisTemplate) {
////        return redisTemplate.opsForZSet();
////    }
//}