//package cn.szhg.tduck.web.controller.system;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.stereotype.Component;
//import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;
//
//@Component
//public class EndpointLogger implements CommandLineRunner {
//
//    @Autowired
//    private RequestMappingHandlerMapping requestMappingHandlerMapping;
//
//    @Override
//    public void run(String... args) throws Exception {
//        System.out.println("Registered Endpoints:");
//        requestMappingHandlerMapping.getHandlerMethods().forEach((key, value) -> {
//            System.out.println(key + " -> " + value);
//        });
//    }
//}