package cn.szhg.videoanalysisweb.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.szhg.videoanalysisweb.domain.entity.VideoBoxEntity;
import cn.szhg.videoanalysisweb.infrastructure.mysql.mapper.VideoBoxMapper;
import cn.szhg.videoanalysisweb.service.IVideoBoxService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class VideoBoxServiceImpl extends ServiceImpl<VideoBoxMapper, VideoBoxEntity> implements IVideoBoxService {
    @Override
    public String[] getDataLoc(String videoId, String type) {
        VideoBoxEntity box = this.lambdaQuery()
                .eq(VideoBoxEntity::getVideoId, videoId)
                .eq(VideoBoxEntity::getType, type)
                .one();
        String[] dataLoc = new String[4];
        dataLoc[0] = box.getBoxX();
        dataLoc[1] = box.getBoxY();
        dataLoc[2] = box.getBoxWidth();
        dataLoc[3] = box.getBoxHeight();
        return dataLoc;
    }
}
