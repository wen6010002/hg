package cn.szhg.videoanalysisweb.analysis;


import org.springframework.stereotype.Component;

import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

@Component
public class AnalysisTaskQueue{

    private final BlockingQueue<AnalysisTask> queue = new LinkedBlockingQueue<>();


    public void addTask(AnalysisTask task) throws InterruptedException {
        queue.put(task);
    }

    public AnalysisTask takeTask() throws InterruptedException {
        return queue.take();
    }

    public int size() {
        return queue.size();
    }

    public int drainTo(List<AnalysisTask> c) {
        return queue.drainTo(c);
    }
}
