package cn.szhg.videoanalysisweb.service;

import com.baomidou.mybatisplus.extension.service.IService;
import cn.szhg.videoanalysisweb.entity.VideoBoxEntity;


public interface IVideoBoxService extends IService<VideoBoxEntity> {

    String[] getDataLoc(String videoId,String type);
}
