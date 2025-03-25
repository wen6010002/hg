package cn.szhg.schedule.dttnotice.log;


import java.lang.annotation.*;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface LogContentAnnotation {
    String content();
}
