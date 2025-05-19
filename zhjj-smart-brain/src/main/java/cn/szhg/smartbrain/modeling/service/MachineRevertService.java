package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.dto.image.MachineRevertRequestDto;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.image.MachineRevertVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

public interface MachineRevertService {

    Page<MachineRevertVo> queryMachineRevert(Page<MachineRevertRequestDto> page, MachineRevertRequestDto MachineRevertRequestDto);

    DataTopVo getMachineRevertTop();

}
