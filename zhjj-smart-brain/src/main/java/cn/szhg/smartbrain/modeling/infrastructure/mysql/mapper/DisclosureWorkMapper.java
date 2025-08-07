package cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper;

import cn.szhg.smartbrain.modeling.dto.inspect.DisclosureWorkRequestDto;
import cn.szhg.smartbrain.modeling.entity.inspect.DisclosureWorkEntity;
import cn.szhg.smartbrain.modeling.vo.inspect.DisclosureWorkVo;
import cn.szhg.smartbrain.modeling.vo.inspect.detail.DisclosureWorkDetailVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface DisclosureWorkMapper extends BaseMapper<DisclosureWorkEntity> {

    Page<DisclosureWorkVo> queryDisclosureWorkOther(Page<DisclosureWorkRequestDto> page, @Param("dto") DisclosureWorkRequestDto DisclosureWorkRequestDto, @Param("activeList") List<String> activeList,@Param("customsCodeList") List<String> customsCodeList);

    Page<DisclosureWorkVo> queryDisclosureWork(Page<DisclosureWorkRequestDto> page, @Param("dto") DisclosureWorkRequestDto DisclosureWorkRequestDto,@Param("customsCodeList") List<String> customsCodeList);

    Integer selectCustomsNum();

    Long selectPersonNum();

    DisclosureWorkDetailVo queryDisclosureWorkDetail(@Param("id") String id);
}
