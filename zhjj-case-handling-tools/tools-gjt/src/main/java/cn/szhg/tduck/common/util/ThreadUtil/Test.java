//package cn.szhg.tduck.common.util.ThreadUtil;
//
///**
// * @author fpp
// * @version 1.0
// * @date 2020/8/17 19:42
// */
//public class Test {
//    public static void main(String[] args) throws InterruptedException {
//        TaskManager transactionManager=new TaskManager();
//        Task a= new Task() {
//            @Override
//            public Object call() throws InterruptedException {
//                System.out.println("do1 start.......");
//                Thread.sleep(20000);
//                System.out.println("do1.......");
//                Thread.sleep(20000);
//                return null;
//            }
//
//            @Override
//            public void rollback() {
//                System.out.println("do1 rollback");
//            }
//        };
//
//        Task c=new Task() {
//            @Override
//            public Object call() throws InterruptedException {
//                System.out.println("do2 start.......");
//                Thread.sleep(50000);
//                System.out.println("doc.......");
//                Thread.sleep(10000);
//                return null;
//            }
//
//            @Override
//            public void rollback() {
//                System.out.println("do2 rollback");
//            }
//        };
//
//        Task d= new Task() {
//            @Override
//            public Object call() throws InterruptedException {
//                System.out.println("do3 start.......");
//                Thread.sleep(5000);
//                System.out.println("dod.......");
//                Thread.sleep(10000);
//                return null;
//            }
//
//            @Override
//            public void rollback() {
//                System.out.println("dod rollback");
//            }
//        };
//
//
//
//        Task b=new Task() {
//            @Override
//            public Object call() throws InterruptedException {
//                System.out.println("do4 start.......");
//                Thread.sleep(1000);
//                System.out.println("do4.......");
//                int a = 1/0;
//                System.out.println("over");
//                return null;
//            }
//
//            @Override
//            public void rollback() {
//                System.out.println("dob rollback");
//            }
//        };
//
//        transactionManager.addTask(a);
//        transactionManager.addTask(b);
//        transactionManager.addTask(c);
//        transactionManager.addTask(d);
//
//        transactionManager.done();
//    }
//}
//
