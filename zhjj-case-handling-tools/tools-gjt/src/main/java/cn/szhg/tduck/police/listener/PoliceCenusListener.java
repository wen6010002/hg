//package cn.szhg.tduck.police.listener;
//
//import com.alibaba.excel.context.AnalysisContext;
//import com.alibaba.excel.event.AnalysisEventListener;
//import com.alibaba.excel.read.listener.ReadListener;
//import org.springframework.stereotype.Component;
//import cn.szhg.tduck.police.entity.PoliceCenusEntity;
//
//import java.util.*;
//
//
//@Component
//public class PoliceCenusListener implements ReadListener<PoliceCenusEntity> {
//    private List<PoliceCenusEntity> list = new ArrayList<>();
//    private Set<String> idNumberSet = new HashSet<>(); // 用于检测重复身份证
//    private Map<String, PoliceCenusEntity> duplicates = new HashMap<>(); // 存储重复记录
////尝试提交
//    @Override
//    public void invoke(PoliceCenusEntity data, AnalysisContext context) {
//        int excelRowIndex = context.readRowHolder().getRowIndex() + 1; // 转换为 Excel 实际行号
//        System.out.println("当前读取 Excel 行号: " + excelRowIndex);
//        System.out.println("数据内容: " + data);
//        if (idNumberSet.contains(data.getIdNumber())) {
//            duplicates.put(data.getIdNumber(), data); // 记录重复项
//        } else {
//            idNumberSet.add(data.getIdNumber());
//            list.add(data);
//        }
//    }
//
//    @Override
//    public void doAfterAllAnalysed(AnalysisContext context) {
//        System.out.println("所有数据解析完成");
//        return;
//    }
//
//    public List<PoliceCenusEntity> getProcessedList() {
//        return list;
//    }
//
//    public Map<String, PoliceCenusEntity> getDuplicates() {
//        return duplicates;
//    }
//
//
//}
