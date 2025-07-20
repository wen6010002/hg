//package cn.szhg.tduck.common.util.ThreadUtil;
//
//import java.util.concurrent.Callable;
//import java.util.concurrent.FutureTask;
//
///**
// * 复写FutureTask,来获取任务中的callable
// * @author fpp
// * @version 1.0
// * @date 2020/8/18 15:48
// */
//public class MyFutureTask<T> extends FutureTask<T> {
//
//    public Callable<T> callable;
//
//    public MyFutureTask(Callable<T> callable) {
//        super(callable);
//        this.callable = callable;
//    }
//
//    public MyFutureTask(Runnable runnable, T result) {
//        super(runnable, result);
//    }
//
//    public Callable<T> getCallable() {
//        return callable;
//    }
//}
//
