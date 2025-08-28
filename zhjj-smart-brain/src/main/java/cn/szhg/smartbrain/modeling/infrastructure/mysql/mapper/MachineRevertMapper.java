package cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper;

import cn.szhg.smartbrain.modeling.dto.image.MachineRevertRequestDto;
import cn.szhg.smartbrain.modeling.entity.image.MachineRevertEntity;
import cn.szhg.smartbrain.modeling.vo.image.MachineRevertDetailVo;
import cn.szhg.smartbrain.modeling.vo.image.MachineRevertVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface MachineRevertMapper extends BaseMapper<MachineRevertEntity> {


    Integer selectCustomsNum();

    Page<MachineRevertVo> selectMachineRevertOther(Page<MachineRevertRequestDto> page, @Param("dto") MachineRevertRequestDto MachineRevertRequestDto, @Param("activeList") List<String> activeList,@Param("customsCodeList") List<String> customsCodeList);

    Page<MachineRevertVo> selectMachineRevert(Page<MachineRevertRequestDto> page, @Param("dto") MachineRevertRequestDto MachineRevertRequestDto,@Param("customsCodeList") List<String> customsCodeList);

    List<MachineRevertDetailVo> queryMachineRevertDetail(@Param("id") String id);
}
