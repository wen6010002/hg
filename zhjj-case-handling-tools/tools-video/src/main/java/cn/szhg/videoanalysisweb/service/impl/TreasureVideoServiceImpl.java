package cn.szhg.videoanalysisweb.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import cn.szhg.videoanalysisweb.analysis.AnalysisTaskProducer;
import cn.szhg.videoanalysisweb.entity.TreasureVideoEntity;

import cn.szhg.videoanalysisweb.infrastructure.mysql.mapper.TreasureVideoMapper;
import cn.szhg.videoanalysisweb.service.TreasureVideoService;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.aop.framework.AopContext;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 视频浓缩系统文件Service业务层处理
 *
 * @author tduck
 * @date 2023-10-17 10:56:24
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class TreasureVideoServiceImpl extends ServiceImpl<TreasureVideoMapper, TreasureVideoEntity> implements TreasureVideoService {

    private final AnalysisTaskProducer analysisTaskProducer;

    /**
     * 异步分析推理视频
     * @param caseId 专案id
     */
    @Override
    public void asyncAnalysisVideo(String caseId) {
        log.info("开始添加");
        // 1.获取当前需要推理的视频列表
        LambdaQueryWrapper<TreasureVideoEntity> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(TreasureVideoEntity::getCaseId, caseId);
        List<TreasureVideoEntity> list = this.list(queryWrapper);
        // 2.将视频的id放入到 推理队列中
        for (TreasureVideoEntity video : list) {
            try {
                analysisTaskProducer.submitTask(video);
            } catch (InterruptedException e) {
                log.warn("submitTask err: {}", e.getMessage());
            }
        }
    }

    @Override
    //@PostConstruct
    public void recoveryReasoningVideo() {
        // 查询所有的没有被推理的视频然后submit到队列中
        LambdaQueryWrapper<TreasureVideoEntity> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(TreasureVideoEntity::getStatus, 0);
        List<TreasureVideoEntity> list = this.list(queryWrapper);
        for (TreasureVideoEntity video : list) {
            try {
                analysisTaskProducer.submitTask(video);
            } catch (InterruptedException e) {
                log.warn("submitTask err: {}", e.getMessage());
            }
        }
    }


}
