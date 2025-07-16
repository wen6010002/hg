package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.dto.tariff.GoodDiffCodeRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.tariff.GoodDiffCodeVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;

public interface GoodDiffCodeService {

    /**
     * 同名异归类列表页
     * @param page  分页参数
     * @param GoodDiffCodeRequestDto 同名异归类模型入参
     * @return 同名异归类模型出参
     */
    Page<GoodDiffCodeVo> queryGoodDiffCode(Page<GoodDiffCodeRequestDto> page, GoodDiffCodeRequestDto GoodDiffCodeRequestDto);

    /**
     *  同名异归类顶部数量统计
     * @return  模型顶部数量统计
     */
    DataTopVo getGoodDiffCodeTop();

    /**
     * 获取同名异归类模型的具体实体，添加到总记录表中
     * @param modelCode 模型代码
     * @param problemId  问题ID
     * @param operateReason 操作原因
     * @param handleTime 处理时间
     * @param handlePerson 处理人
     * @return 同名异归类模型实体
     */
    AllCluesEntity createGoodsCodeEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);
}
