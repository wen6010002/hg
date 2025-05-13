package cn.szhg.tduck.police.service;

import cn.szhg.tduck.police.dto.PoliceRepeatDto;
import cn.szhg.tduck.police.entity.PeopleCensusEntity;
import cn.szhg.tduck.treasure.entity.TreasureFileEntity;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public interface PoliceFileService extends IService<TreasureFileEntity> {


    PoliceRepeatDto asyncGovernData(String uuid, String fileId);


    CompletableFuture<Void> extractData(String fileId, Map<String, Object> resultMap);
}
