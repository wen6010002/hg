package cn.szhg.smartbrain.modeling.service;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.check.TerritorialTimeRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.TerritorialTimeVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;
import java.util.List;

public interface TerritorialTimeService {
    /**
     * 属地查检时效列表页
     * @param page 分页参数
     * @param TerritorialTimeRequestDto 属地查检处置时效分析模型入参
     * @return 属地查检处置时效分析模型出参
     */
    Page<TerritorialTimeVo> queryTerritorialTime(Page<TerritorialTimeRequestDto> page, TerritorialTimeRequestDto TerritorialTimeRequestDto);

    /**
     * 属地查检时效顶部数量统计
     * @return 模型顶部数量统计
     */
    DataTopVo getTerritorialTimeTop();

    /**
     * 获取属地查检处置时效分析模型的具体实体，添加到总记录表中
     * @param modelCode 模型编码
     * @param problemId  问题Id
     * @param operateReason 操作原因
     * @param handleTime 处理时间
     * @param handlePerson 处理人
     * @return 模型具体实体
     */
    AllCluesEntity createTerritorEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);

    /**
     * 属地查检时效详情页
     * @param checkDetailRequestDto 货运查验监督统一入参
     * @return 货运查验统一回参
     */
    List<CheckDetailResponseVo> queryTerritorialTimeDetail(CheckDetailRequestDto checkDetailRequestDto);
}
