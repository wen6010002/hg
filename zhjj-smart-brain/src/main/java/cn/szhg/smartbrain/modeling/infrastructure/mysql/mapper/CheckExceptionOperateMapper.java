package cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper;

import cn.szhg.smartbrain.modeling.dto.inspect.CheckExceptionOperateRequestDto;
import cn.szhg.smartbrain.modeling.entity.inspect.CheckExceptionOperateEntity;
import cn.szhg.smartbrain.modeling.vo.inspect.CheckExceptionOperateVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CheckExceptionOperateMapper extends BaseMapper<CheckExceptionOperateEntity> {

    Page<CheckExceptionOperateVo> queryCheckExceptionOperateOther(Page<CheckExceptionOperateRequestDto> page, @Param("dto") CheckExceptionOperateRequestDto checkExceptionOperateRequestDto, @Param("activeList") List<String> activeList,@Param("customsCodeList") List<String> customsCodeList);

    Page<CheckExceptionOperateVo> queryCheckExceptionOperate(Page<CheckExceptionOperateRequestDto> page, @Param("dto") CheckExceptionOperateRequestDto checkExceptionOperateRequestDto,@Param("customsCodeList") List<String> customsCodeList);

    Integer selectCustomsNum();

}
