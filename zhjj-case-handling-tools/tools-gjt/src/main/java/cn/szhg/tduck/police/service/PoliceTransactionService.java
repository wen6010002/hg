package cn.szhg.tduck.police.service;

import cn.szhg.tduck.police.entity.PeopleCensusEntity;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

public interface PoliceTransactionService extends IService<PeopleCensusEntity> {
    List<PeopleCensusEntity> selectByFileId(String id);
}
