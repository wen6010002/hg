package cn.szhg.videoanalysisweb.analysis;

import cn.szhg.videoanalysisweb.entity.TreasureVideoEntity;
import cn.szhg.videoanalysisweb.service.TreasureVideoService;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class AnalysisTaskProducer {

    private final AnalysisTaskQueue taskQueue;

    private final TreasureVideoService treasureVideoService;

    @Autowired
    public AnalysisTaskProducer(AnalysisTaskQueue taskQueue, TreasureVideoService treasureVideoService) {
        this.taskQueue = taskQueue;
        this.treasureVideoService = treasureVideoService;
    }

    /**
     * @param videoEntity 视频
     * @throws InterruptedException
     */
    public void submitTask(TreasureVideoEntity videoEntity) throws InterruptedException {
        AnalysisTask task = new AnalysisTask(videoEntity);
        log.info("添加视频成功: " + videoEntity.getId());
        taskQueue.addTask(task);
    }


    @PostConstruct
    private void getTask() {
        //  从数据库中恢复队列数据
        treasureVideoService.recoveryReasoningVideo();
    }

}
