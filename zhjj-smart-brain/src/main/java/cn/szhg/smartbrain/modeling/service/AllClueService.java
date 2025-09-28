package cn.szhg.smartbrain.modeling.service;

import cn.szhg.api.oa.request.TimeCondition;
import cn.szhg.api.smartbrain.request.TraceRequest;
import cn.szhg.api.smartbrain.response.data.AllClueInfo;
import cn.szhg.api.smartbrain.vo.AbnormalCluesVo;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

public interface AllClueService extends IService<AllCluesEntity> {

    /**
     * 根据表名统计异常数据数量
     */
    Integer getAbnormalClueSumByTableName(String tableName, String customCode, TimeCondition timeCondition);

    /**
     * 根据状态统计all_clue数据
     */
    Integer getCountClueByStatus(String customCode, String status, TimeCondition timeCondition);

    /**
     * 获取all_clue列表
     */
    List<AllClueInfo> getCustomClueList(TraceRequest request);

    /**
     * 给画像大屏提供疑似异常线索数量
     */
    AbnormalCluesVo getAbnormalClueSumByCustoms(String customsCode);
}