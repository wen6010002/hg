package cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper;

import cn.szhg.api.oa.request.TimeCondition;
import cn.szhg.api.smartbrain.response.data.AllClueInfo;
import cn.szhg.api.smartbrain.vo.AbnormalCluesVo;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface AllClueMapper extends BaseMapper<AllCluesEntity> {

    /**
     * 根据表名统计异常数据数量
     */
    Integer getAbnormalClueSumByTableName(@Param("tableName") String tableName,
                                         @Param("customCode") String customCode,
                                         @Param("timeCondition") TimeCondition timeCondition);

    /**
     * 根据状态统计all_clue数据
     */
    Integer getCountClueByStatus(@Param("customCode") String customCode,
                                @Param("status") String status,
                                @Param("timeCondition") TimeCondition timeCondition);

    /**
     * 获取all_clue列表
     */
    List<AllClueInfo> getCustomClueList(@Param("customCode") String customCode,
                                          @Param("timeCondition") TimeCondition timeCondition);

    List<AbnormalCluesVo> getCustomsClues(@Param("tableName") String tableName, @Param("customsCode")String customsCode);
}