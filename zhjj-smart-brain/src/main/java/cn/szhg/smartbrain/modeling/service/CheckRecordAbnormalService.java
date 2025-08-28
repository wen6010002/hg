package cn.szhg.smartbrain.modeling.service;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.check.CheckRecordAbnormalRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.CheckRecordAbnormalVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;
import java.util.List;

public interface CheckRecordAbnormalService {

    /**
     * 查验记录异常详情页
     * @param page 分页参数
     * @param checkRecordAbnormalRequestDto 检查实体入参
     * @return 检查实体回参
     */
    Page<CheckRecordAbnormalVo> queryCheckRecordAbnormal(Page<CheckRecordAbnormalRequestDto> page, CheckRecordAbnormalRequestDto checkRecordAbnormalRequestDto);

    /**
     * 查验记录异常数量统计
     * @return 模型顶部数量统计
     */
    DataTopVo getCheckRecordAbnormalTop();

    /**
     * 获取不同模型的具体实体，添加到总记录表中
     * @param modelCode  模型代码
     * @param problemId  问题id
     * @param operateReason 操作理由
     * @param handleTime  提交时间
     * @param handlePerson 提交人
     * @return  线索实体
     */
    AllCluesEntity createCheckRaEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);

    /**
     * 查验记录异常详情页
     * @param checkDetailRequestDto  货运监督统一入参
     * @return 货运监督统一回参
     */
    List<CheckDetailResponseVo> queryCheckRecordAbnormalDetail(CheckDetailRequestDto checkDetailRequestDto);
}
