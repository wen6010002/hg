package cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper;

import cn.szhg.smartbrain.modeling.dto.check.CheckFocusRequestDto;
import cn.szhg.smartbrain.modeling.entity.check.CheckFocusEntity;
import cn.szhg.smartbrain.modeling.vo.check.CheckFocusVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.VirtualLocalVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CheckFocusMapper extends BaseMapper<CheckFocusEntity> {


    Integer selectHandleNum();

    Integer selectCustomsNum();

    Page<CheckFocusVo> selectCheckFocusOther(Page<CheckFocusRequestDto> page,@Param("dto") CheckFocusRequestDto checkFocusRequestDto, @Param("activeList") List<String> activeList, @Param("customsCodeList") List<String> customsCodeList);

    Page<CheckFocusVo> selectCheckFocus(Page<CheckFocusRequestDto> page, @Param("dto") CheckFocusRequestDto checkFocusRequestDto, @Param("customsCodeList") List<String> customsCodeList);

    List<VirtualLocalVo> queryVirtual(@Param("source") List<String> source);

    List<VirtualLocalVo> queryVirtualLocal(@Param("entityName") String entityName);
}
