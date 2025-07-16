package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.dto.image.MachineRevertRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.image.MachineRevertDetailVo;
import cn.szhg.smartbrain.modeling.vo.image.MachineRevertVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;
import java.util.List;

public interface MachineRevertService {
    /**
     *
     * @param page
     * @param MachineRevertRequestDto
     * @return
     */
    Page<MachineRevertVo> queryMachineRevert(Page<MachineRevertRequestDto> page, MachineRevertRequestDto MachineRevertRequestDto);

    /**
     *
     * @return
     */
    DataTopVo getMachineRevertTop();

    /**
     *
     * @param modelCode
     * @param problemId
     * @param operateReason
     * @param handleTime
     * @param handlePerson
     * @return
     */
    AllCluesEntity createMaupEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);

    /**
     *
     * @param id
     * @return
     */
    List<MachineRevertDetailVo> queryMachineRevertDetail(String id);
}
