package cn.szhg.tduck.treasure.service.mange;

import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureFileEntity;
import cn.szhg.tduck.treasure.entity.manage.TreasureRelationEntity;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;


/**
 * 人员关系Service接口
 *
 * @author tduck
 * @date 2024-02-05 14:18:58
 */
public interface TreasureRelationService extends IService<TreasureRelationEntity> {

    Boolean saveTreasureRelationEntity(TreasureRelationEntity treasureRelation);

    List<TreasureRelationEntity> readRelationByExcel(List<TreasureFileEntity> fileList);
}
