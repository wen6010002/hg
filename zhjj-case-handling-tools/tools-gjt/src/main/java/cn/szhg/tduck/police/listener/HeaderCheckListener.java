//package cn.szhg.tduck.police.listener;
//
//import cn.szhg.tduck.common.util.CaffeineUtils;
//import com.alibaba.excel.context.AnalysisContext;
//import com.alibaba.excel.event.AnalysisEventListener;
//import com.google.common.collect.Sets;
//import lombok.extern.slf4j.Slf4j;
//import org.apache.commons.lang3.StringUtils;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Component;
//
//import java.util.Map;
//import java.util.Set;
//import java.util.stream.Collectors;
//
//@Slf4j
//@Component
//public class HeaderCheckListener extends AnalysisEventListener<Map<Integer,String>> {
//    private final Set<String> rule;
//    private boolean isVaild=true;
//
////尝试提交
//    public boolean getVaild() {
//        return isVaild;
//    }
//
//    public HeaderCheckListener(Set<String> rule) {
//        this.rule = rule;
//    }
//
//    @Override
//    public void doAfterAllAnalysed(AnalysisContext context) {
//        if(!isVaild){
//            log.error("表头错误");
//        }
//    }
//
//    @Override
//    public void invoke(Map<Integer, String> data, AnalysisContext context) {
//        return;
//    }
//
//    @Override
//    public void invokeHeadMap(Map<Integer, String> headMap, AnalysisContext context) {
//        if(headMap.isEmpty()||headMap.values().stream().allMatch(StringUtils::isBlank)){
//            isVaild=false;
//            log.error("表头为空");
//            return;
//        }
//        Set<String> actualHeaders=headMap.values().stream()
//                .map(String::trim)
//                .collect(Collectors.toSet());
//
//        if(actualHeaders.size()!=rule.size()||!actualHeaders.containsAll(rule)){
//            isVaild=false;
//            log.error("表头缺失:"+String.join(",", Sets.difference(rule,actualHeaders)));
//        }
//
//    }
//
//
//}
