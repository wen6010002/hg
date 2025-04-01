package cn.szhg.notice.log;

import cn.hutool.core.exceptions.ExceptionUtil;
import com.alibaba.fastjson.JSON;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Aspect
@Component
public class LogContentAspect {
    @Pointcut("@annotation(cn.szhg.notice.log.LogContentAnnotation)")
    public void pt(){}

    @Around(("pt()"))
    public Object doAround(ProceedingJoinPoint joinPoint) throws Throwable {
        Date d = new Date();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String date = simpleDateFormat.format(d);
        MethodSignature methodSignature = (MethodSignature)joinPoint.getSignature();
        Method method = methodSignature.getMethod();
        String class_method = method.getName();
        Object[] args = joinPoint.getArgs();
        String[] argNames = methodSignature.getParameterNames();//参数名
        // 获取注解
        String content = method.getAnnotation(LogContentAnnotation.class).content();

        long start = System.currentTimeMillis();
        Map map = new HashMap();
        map.put("class_method", class_method);
        map.put("content", content);
        Map<String, Object> params = new HashMap<>();
        for (int i = 0; i < argNames.length; i++) {
            String n = argNames[i];
            String v = "";
            if (args[i] != null) {
                v = (args[i]).toString();
            } else {
                v = "null";
            }
            params.put(n, v);
        }
        Object result = null;

        try {
            result = joinPoint.proceed();
        } catch (Throwable throwable) {
            map.put("exception", ExceptionUtil.getRootCauseMessage(throwable));
            throw throwable;
        } finally {
            map.put("cost", System.currentTimeMillis() - start);
            log.info(JSON.toJSONString(map));
        }
        return result;
    }
}
