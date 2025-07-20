//package cn.szhg.tduck.common.util.ThreadUtil;
//
//import java.util.LinkedList;
//import java.util.List;
//import java.util.concurrent.CompletableFuture;
//import java.util.stream.Collectors;
//
///**
// * @author fpp
// * @version 1.0
// * @date 2020/8/17 19:15
// */
//public class TaskManager {
//    private List<MyFutureTask> taskList = new LinkedList<>();
//
//    private boolean isSuccess = false;
//
//    public TaskManager() {
//    }
//
//    public void addTask(Task task){
//        taskList.add(new MyFutureTask(task));
//    }
//
//    public void done() {
//        CompletableFuture[] completableFutures = taskList.stream()
//                .map(task -> CompletableFuture
//                        // 运行任务
//                        .runAsync(task)
//                        // 完成任务后执行
//                        .whenCompleteAsync(this::done1)
//
//                        // 异常时也执行
//                )
//                .collect(Collectors.toList()).toArray(new CompletableFuture[taskList.size()]);
//        CompletableFuture.allOf(completableFutures).join();
//    }
//
//    private void done1(Void v, Throwable t) {
//        System.out.println("运行任务done1");
//        System.out.println("isSuccess"+isSuccess);
//        if(!isSuccess) {
//            synchronized(TaskManager.class){
//                System.out.println("获取到🔒");
//                if (!isSuccess){
//                    isSuccess = true;
//                    try {
//                        for (MyFutureTask futureTask : taskList) {
//                            if(futureTask.isDone()){
//                                System.out.println("aa");
//                                futureTask.get();
//                            }
//                        }
//                    } catch (Exception e) {
//                        System.out.println(e.getMessage());
//                        for (MyFutureTask futureTask : taskList) {
//                            if (!futureTask.isCancelled()) {
//                                futureTask.cancel(true);
//                                Task task = (Task) futureTask.getCallable();
//                                task.rollback();
//                            }
//                        }
//                    }
//                }
//            }
//
//        }
//    }
//
//}
//
