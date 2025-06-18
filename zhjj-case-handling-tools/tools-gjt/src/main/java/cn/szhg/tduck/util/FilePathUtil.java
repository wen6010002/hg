package cn.szhg.tduck.util;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.CharUtil;
import cn.hutool.core.util.IdUtil;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class FilePathUtil {

    public static String generatePath(String getOriginalFilename){
        return (IdUtil.simpleUUID() +
                CharUtil.DOT +
                FileUtil.extName(getOriginalFilename));
    }


    private static LocalDateTime lastTime = LocalDateTime.MIN;
    private static int counter = 0;

    public static synchronized LocalDateTime getUniqueLocalDateTime() {
        LocalDateTime now = LocalDateTime.now();

        if (now.isAfter(lastTime)) {
            lastTime = now;
            counter = 0;
        } else {
            counter++;
            // 如果担心 counter 溢出，可以抛异常或扩展成更复杂结构
        }

        return lastTime.plusNanos(counter);
    }


    public static void main(String[] args) throws InterruptedException {
        // 测试单线程情况
        System.out.println("=== 测试单线程情况 ===");
        Set<LocalDateTime> singleThreadSet = new HashSet<>();
        for (int i = 0; i < 90000; i++) {
            LocalDateTime dateTime = getUniqueLocalDateTime();
            if (!singleThreadSet.add(dateTime)) {
                System.out.println("发现重复时间戳：" + dateTime);
            }
        }
        System.out.println("单线程测试完成，生成了 " + singleThreadSet.size() + " 个唯一时间戳");

        // 测试多线程情况
        System.out.println("\n=== 测试多线程情况 ===");
        int threadCount = 10;
        int perThreadCount = 90000;
        ExecutorService executorService = Executors.newFixedThreadPool(threadCount);
        CountDownLatch latch = new CountDownLatch(threadCount);
        Set<LocalDateTime> multiThreadSet = new HashSet<>();
        AtomicInteger duplicateCount = new AtomicInteger(0);

        for (int i = 0; i < threadCount; i++) {
            executorService.submit(() -> {
                try {
                    for (int j = 0; j < perThreadCount; j++) {
                        LocalDateTime dateTime = getUniqueLocalDateTime();
                        synchronized (multiThreadSet) {
                            if (!multiThreadSet.add(dateTime)) {
                                duplicateCount.incrementAndGet();
                                System.out.println("多线程中发现重复时间戳：" + dateTime);
                            }
                        }
                    }
                } finally {
                    latch.countDown();
                }
            });
        }

        latch.await();
        executorService.shutdown();

        System.out.println("多线程测试完成：");
        System.out.println("总生成时间戳数量：" + (threadCount * perThreadCount));
        System.out.println("唯一时间戳数量：" + multiThreadSet.size());
        System.out.println("重复时间戳数量：" + duplicateCount.get());

        // 测试时间精度
        System.out.println("\n=== 测试时间精度 ===");
        LocalDateTime dateTime1 = getUniqueLocalDateTime();
        LocalDateTime dateTime2 = getUniqueLocalDateTime();
        System.out.println("时间戳1：" + dateTime1);
        System.out.println("时间戳2：" + dateTime2);
        System.out.println("纳秒差：" + (dateTime2.getNano() - dateTime1.getNano()));
    }
}
