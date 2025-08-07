package cn.szhg.smartbrain.modeling.service;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.check.LicenceSupervisionDataVo;
import cn.szhg.smartbrain.modeling.dto.politics.LicenceSupervisionRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.politics.LicenceSupervisionVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;
import java.util.List;

public interface LicenceSupervisionService {

    /**
     * 出口管制许可证监督列表页
     * @param page 分页参数
     * @param licenceSupervisionRequestDto 出口管制许可证监督详情页入参
     * @return 出口管制许可证监督列表页数据
     */
    Page<LicenceSupervisionVo> queryLicenceSupervision(Page<LicenceSupervisionRequestDto> page, LicenceSupervisionRequestDto licenceSupervisionRequestDto);

    /**
     * 出口管制许可证监督顶部数量统计
     * @return 模型顶部数量统计
     */
    DataTopVo getLicenceSupervisionTop();

    /**
     * 获取出口管制许可证监督模型的具体实体，添加到总记录表中
     * @param modelCode 模型代码
     * @param problemId  问题id
     * @param operateReason 操作原因
     * @param handleTime 处理时间
     * @param handlePerson  处理人
     * @return 模型实体
     */
    AllCluesEntity createLicenceSupervisionEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);

    /**
     * 出口管制许可证监督详情页
     * @param checkDetailRequestDto 货运许可证监督统一入参
     * @return 货运许可证统一回参
     */
    CheckDetailResponseVo queryLicenceSupervisionDetail(CheckDetailRequestDto checkDetailRequestDto);

    /**
     * 获取许可证详情数据
     * @param checkDetailRequestDto 货运查验监督统一入参(许可证编号)
     * @return 许可证信息统一回参
     */
    List<LicenceSupervisionDataVo> getLicenceSupervisionData(CheckDetailRequestDto checkDetailRequestDto);
}
