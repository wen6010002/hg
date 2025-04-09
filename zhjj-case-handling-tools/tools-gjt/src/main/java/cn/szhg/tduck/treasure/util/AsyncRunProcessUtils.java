package cn.szhg.tduck.treasure.util;

import cn.hutool.cache.CacheUtil;
import cn.hutool.cache.impl.TimedCache;
import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * AsyncRunProcessUtils 自定义异步进度工具
 *
 * @author WuChaoRun
 * @createTime 2024/1/5 11:05:42
 */
public class AsyncRunProcessUtils {

    /**
     * 最大完成率
     */
    private final static double MAX_PROCESS_RATE = 100.00;

    /**
     * 过期时间 5分钟（单位：毫秒ms）
     */
    private final static long SCHEDULE_PRUNE_DELAY_TIME = 5 * 60 * 1000;

    /**
     * 过期时间 5h（单位：毫秒ms）
     */
    private final static long CACHE_DELAY_TIME = 5 * 60 * 60 * 1000;

    /**
     * 处理中任务 5h过期
     * timeout – 过期时长，单位：毫秒
     */
    static TimedCache<String, Process> processMap = CacheUtil.newTimedCache(CACHE_DELAY_TIME);

    static {
//        启动定时任务，每5分钟检查一次过期
        processMap.schedulePrune(SCHEDULE_PRUNE_DELAY_TIME);
    }

    /*** 设置进度
     *
     * @param key processKey
     * @param percentage 处理完成进度
     * @param remarks 备注
     */
    public static void setProcess(String key, double percentage, String remarks) {
        processMap.put(key, new Process(percentage, remarks));
    }

    /**
     * 设置进度
     *
     * @param key      processKey
     * @param remarks  备注
     * @param status   状态
     * @param duration 时长
     */
    public static void setProcess(String key, String remarks, int status, long duration) {
        processMap.put(key, new Process(MAX_PROCESS_RATE, status, duration, remarks));
    }

    /**
     * 获取进度  *
     *
     * @param key processKey
     * @return 进度
     */
    public static Process getProcess(String key) {
        return processMap.get(key);
    }

    @Data
    @AllArgsConstructor
    public static class Process {
        // 处理完成进度 (百分率)
        private double percentage;
        // 状态 (0:处理中 ;1:完成; 400:异常)
        private int status;
        // 时长 (单位:毫秒ms)
        private long duration;
        // 备注
        private String remarks;

        public Process(double percentage, String remarks) {
            this.percentage = percentage;
            this.status = 0;
            this.remarks = remarks;
        }
    }
}
