//package cn.szhg.tduck.common.util.ThreadUtil;
//
//public class InterruptThreadByName {
//    public static void main(String[] args) throws InterruptedException {
//        // 创建并启动一个线程
//        Thread thread = new Thread(() -> {
//            try {
//                while (!Thread.currentThread().isInterrupted()) {
//                    System.out.println("Working...");
//                    Thread.sleep(1000);
//                }
//            } catch (InterruptedException e) {
//                System.out.println("Thread was interrupted, stopping.");
//                Thread.currentThread().interrupt(); // 恢复中断状态
//            }
//        }, "MyThread");
//
//        thread.start();
//
//        // 让主线程睡眠一段时间后打断名为 "MyThread" 的线程
//        Thread.sleep(3000);
//        Thread toInterrupt = findThreadById(11L);
//        if (toInterrupt != null) {
//            toInterrupt.interrupt();
//        }
//    }
//
//    // 查找指定名称的线程
//    public static Thread findThreadById(Long Id) {
//        ThreadGroup currentGroup = Thread.currentThread().getThreadGroup();
//        ThreadGroup rootGroup = currentGroup;
//        while (rootGroup.getParent() != null) {
//            rootGroup = rootGroup.getParent();
//        }
//
//        Thread[] threads = new Thread[rootGroup.activeCount()];
//        while (rootGroup.enumerate(threads, true) == threads.length) {
//            threads = new Thread[threads.length * 2];
//        }
//
//        for (Thread t : threads) {
//            if (t != null && t.getId() == Id) {
//                return t;
//            }
//        }
//        return null;
//    }
//}
