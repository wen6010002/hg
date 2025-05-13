//package cn.szhg.tduck.config;
//
//
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.boot.context.event.ApplicationReadyEvent;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.context.event.EventListener;
//
//import java.io.IOException;
//
///**
// * AutoRunWeb
// *
// * @author WuChaoRun
// * @createTime 2024/9/10 13:58:01
// */
//@Configuration
//public class AutoRunWeb {
//
//    @Value("${server.port}")
//    private String port;
//
//
//
//   // @EventListener({ApplicationReadyEvent.class})
//    void applicationReadyEvent() {
//        System.out.println("应用已经准备就绪");
//        String url="http://localhost:"+port+"/tduck-api/dist/index.html";
//        Runtime runtime = Runtime.getRuntime();
//        try {
//            // rundll32 url.dll,FileProtocolHandler是Windows系统下用来打开默认浏览器并访问指定URL的命令
//            runtime.exec("rundll32 url.dll,FileProtocolHandler " + url);
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//    }
//
//
//}
