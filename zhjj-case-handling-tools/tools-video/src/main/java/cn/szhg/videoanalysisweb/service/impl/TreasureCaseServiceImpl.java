package cn.szhg.videoanalysisweb.service.impl;

import cn.szhg.videoanalysisweb.service.LegaVideoClipService;
import cn.szhg.videoanalysisweb.storage.UploadService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.szhg.videoanalysisweb.domain.entity.TreasureCaseEntity;
import cn.szhg.videoanalysisweb.domain.entity.TreasureVideoEntity;
import cn.szhg.videoanalysisweb.domain.entity.VideoBoxEntity;
import cn.szhg.videoanalysisweb.infrastructure.mysql.mapper.TreasureCaseMapper;
import cn.szhg.videoanalysisweb.service.IVideoBoxService;
import cn.szhg.videoanalysisweb.service.TreasureCaseService;
import cn.szhg.videoanalysisweb.service.TreasureVideoService;

import cn.szhg.videoanalysisweb.videoservice.service.FFmpegService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.aop.framework.AopContext;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 视频浓缩系统-专案Service业务层处理
 *
 * @author tduck
 * @date 2023-10-18 15:20:48
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class TreasureCaseServiceImpl extends ServiceImpl<TreasureCaseMapper, TreasureCaseEntity> implements TreasureCaseService {

    private final TreasureVideoService treasureVideoService;

    private final LegaVideoClipService legaVideoClipService;

    private final IVideoBoxService videoBoxService;

    private final FFmpegService fFmpegService;

    private final UploadService uploadService;
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean deleteCase(String caseId) {
        // 获取当前对象的代理对象
        TreasureCaseServiceImpl proxy = (TreasureCaseServiceImpl) AopContext.currentProxy();
        // 1.删除case表
        proxy.removeById(caseId);
        // 2.根据caseId删除video表
        LambdaQueryWrapper<TreasureVideoEntity> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.select(TreasureVideoEntity::getId).eq(TreasureVideoEntity::getCaseId, caseId);
        // 获取所有的id
        List<String> ids = treasureVideoService.list(queryWrapper).stream().map(TreasureVideoEntity::getId).collect(Collectors.toList());
        boolean b = treasureVideoService.removeBatchByIds(ids);
        // 3.删除videoBox表
        LambdaUpdateWrapper<VideoBoxEntity> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.in(VideoBoxEntity::getVideoId, ids).set(VideoBoxEntity::getDelFlag, 1);
        boolean update = videoBoxService.update(updateWrapper);
        // 4.删除视频文件和图片 todo
        legaVideoClipService.deleteMergeVideoByCaseId(caseId);
        legaVideoClipService.deleteFrameImageFileByCaseId(caseId);
        return b && update;
    }

    /**
     * 分页查询专案列表
     *
     * @param page   分页条件
     * @param entity 查询条件
     * @return 查询结果
     */
    @Override
    public IPage<TreasureCaseEntity> pageSelectCaseList(Page<TreasureCaseEntity> page, TreasureCaseEntity entity) {
        page.setCurrent(page.getCurrent()-1);
        return baseMapper.pageSelectCaseList(page, entity);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public String saveOrUpdateCaseInfo(TreasureCaseEntity treasureCase) {
        //1.获取当前代理对象
        TreasureCaseServiceImpl proxy = (TreasureCaseServiceImpl) AopContext.currentProxy();
        //3.插入case表
        proxy.saveOrUpdate(treasureCase);
        //4.插入video表
        if (treasureCase.getFileList() == null){
            return "";
        }
        treasureCase.getFileList().forEach(treasureVideo ->{
            // 注意 update的时候前端只传增加的视频
            treasureVideo.setCaseId(treasureCase.getId());
            String realFilePath=uploadService.getUploadPath(treasureVideo.getFilePath());
            // 获取视频帧率
            treasureVideo.setFrameCount(String.format("%d", fFmpegService.getFrameNumber(realFilePath)));
            treasureVideo.setFrameRate(String.format("%.4f", fFmpegService.getFrameRate(realFilePath)));
            treasureVideoService.save(treasureVideo);
            //5.插入videoBox表
            if (treasureVideo.getVideoBoxs() != null){
                treasureVideo.getVideoBoxs().forEach(videoBox ->{
                    videoBox.setVideoId(treasureVideo.getId());
                    // 如果videoBox中 x，y轴的值小于 0.01 直接赋值为0
                    if(Double.parseDouble(videoBox.getBoxX()) < 0.01){videoBox.setBoxX("0");}
                    if(Double.parseDouble(videoBox.getBoxY()) < 0.01){videoBox.setBoxY("0");}
                    videoBoxService.save(videoBox);
                });
            }
        });
        return treasureCase.getId();
    }

    @Override
    public TreasureCaseEntity getCaseInfo(String caseId) {
        // 使用 caseId 来查询所有的信息
        TreasureCaseEntity caseInfo = this.getById(caseId);
        if (caseInfo != null){
            LambdaQueryWrapper<TreasureVideoEntity> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper.eq(TreasureVideoEntity::getCaseId, caseId);
            List<TreasureVideoEntity> list = treasureVideoService.list(queryWrapper);
            caseInfo.setFileList(list);
        }
        return caseInfo;
    }
}
