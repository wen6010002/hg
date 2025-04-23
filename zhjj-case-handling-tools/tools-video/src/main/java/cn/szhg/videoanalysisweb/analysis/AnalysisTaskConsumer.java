package cn.szhg.videoanalysisweb.analysis;

import cn.hutool.core.date.StopWatch;
import cn.szhg.videoanalysisweb.domain.entity.TreasureVideoEntity;
import cn.szhg.videoanalysisweb.service.OCRCallService;
import cn.szhg.videoanalysisweb.service.TreasureVideoService;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import jakarta.annotation.PreDestroy;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import static cn.szhg.videoanalysisweb.domain.enums.TreasureVideoStatusEnum.VIDEO_HANDLING;
import static cn.szhg.videoanalysisweb.domain.enums.TreasureVideoStatusEnum.VIDEO_RESULT_FAILED;

@Slf4j
@Service
@EnableScheduling
public class AnalysisTaskConsumer {

    private final AnalysisTaskQueue taskQueue;

    private final ExecutorService executorService;

    private final OCRCallService ocrCallServiceImpl;

    private final TreasureVideoService treasureVideoService;

    @Autowired
    public AnalysisTaskConsumer(AnalysisTaskQueue taskQueue, OCRCallService ocrCallService, OCRCallService ocrCallServiceImpl, TreasureVideoService treasureVideoService) {
        this.taskQueue = taskQueue;

        this.ocrCallServiceImpl = ocrCallServiceImpl;

        this.treasureVideoService = treasureVideoService;
        // 创建一个固定大小为2的线程池
        this.executorService = Executors.newFixedThreadPool(3);
    }


    /**
     * 每秒执行一次查看队列中是否有需要执行的任务
     */
    @Scheduled(fixedDelay = 3000)
    public void processTasks() {
        log.info("查看:{}", taskQueue.size());
        // 先判断队列中是否有需要执行的任务，这里只是为了性能好一点
        if (taskQueue.size() == 0) {
            return;
        }
        List<AnalysisTask> tasks = new ArrayList<>();
        int i = taskQueue.drainTo(tasks);
        if (i > 0) {
            List<CompletableFuture<Void>> futures = new ArrayList<>();
            // 开始推理视频
            for (AnalysisTask task : tasks) {
                TreasureVideoEntity videoEntity = task.getTreasureVideoEntity();
                if (videoEntity == null) {
                    continue;
                }

                CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
                    try {
                        log.info("开始处理视频：{}", videoEntity.getFilePath());
                        videoEntity.setStatus(VIDEO_HANDLING.getCode());
                        treasureVideoService.updateById(videoEntity);
                        StopWatch stopWatch = new StopWatch();
                        stopWatch.start();
                        ocrCallServiceImpl.analysisVideo(videoEntity);
                        stopWatch.stop();
                        log.info("处理视频：{} ,总耗时：{}s", videoEntity.getFilePath(), stopWatch.getTotalTimeSeconds());
                    } catch (Exception e) {
                        // 将视频的状态设置为异常
                        e.printStackTrace();
                        log.error(e.getMessage());
                        log.info("任务异常");
                        log.info("更新视频状态为【异常】：{}", videoEntity.getId());
                        videoEntity.setStatus(VIDEO_RESULT_FAILED.getCode());
                        treasureVideoService.updateById(videoEntity);
                    }
                }, executorService);
                futures.add(future);
            }
            CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();

        }

    }


    // 确保在应用关闭时正确关闭线程池
    @PreDestroy
    public void shutdown() {
        executorService.shutdown();
        try {
            if (!executorService.awaitTermination(800, TimeUnit.MILLISECONDS)) {
                executorService.shutdownNow();
            }
        } catch (InterruptedException e) {
            executorService.shutdownNow();
        }
    }

    @PostConstruct
    private void getTask() {
        //  从数据库中恢复队列数据
        treasureVideoService.recoveryReasoningVideo();
    }
}