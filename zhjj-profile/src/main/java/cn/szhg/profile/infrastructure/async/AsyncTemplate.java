package cn.szhg.profile.infrastructure.async;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 * 异步调用模板类
 * 提供通用的异步调用模式，简化CompletableFuture的使用
 *
 * @author jinwuang
 */
@Component
@RequiredArgsConstructor
public class AsyncTemplate {

    /**
     * 异步执行任务并提供默认值处理
     *
     * @param supplier 任务供应商
     * @param defaultValue 异常时的默认值
     * @param executorService 线程池
     * @param <T> 返回类型
     * @return CompletableFuture
     */
    public <T> CompletableFuture<T> supplyAsync(Supplier<T> supplier, T defaultValue, ExecutorService executorService) {
        return CompletableFuture
                .supplyAsync(supplier, executorService)
                .exceptionally(ex -> defaultValue);
    }

    /**
     * 批量执行异步任务并等待全部完成
     *
     * @param tasks 任务列表
     * @param executorService 线程池
     * @return 结果列表
     */
    public <T> List<T> executeAllAsync(List<AsyncTask<T>> tasks, ExecutorService executorService) {
        List<CompletableFuture<T>> futures = tasks.stream()
                .map(task -> supplyAsync(task.getSupplier(), task.getDefaultValue(), executorService))
                .toList();

        CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();

        return futures.stream()
                .map(future -> future.getNow(null))
                .toList();
    }

    /**
     * 异步任务封装类
     */
    public static class AsyncTask<T> {
        private final Supplier<T> supplier;
        private final T defaultValue;

        public AsyncTask(Supplier<T> supplier, T defaultValue) {
            this.supplier = supplier;
            this.defaultValue = defaultValue;
        }

        public Supplier<T> getSupplier() {
            return supplier;
        }

        public T getDefaultValue() {
            return defaultValue;
        }

        public static <T> AsyncTask<T> of(Supplier<T> supplier, T defaultValue) {
            return new AsyncTask<>(supplier, defaultValue);
        }
    }

    /**
     * 创建异步任务构建器
     */
    public static class AsyncTaskBuilder {

        public static <T> AsyncTask<T> task(Supplier<T> supplier, T defaultValue) {
            return AsyncTask.of(supplier, defaultValue);
        }
    }
}