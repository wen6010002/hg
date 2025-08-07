package cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper;

import cn.szhg.smartbrain.modeling.dto.integrated.ImageExceptionOperateRequestDto;
import cn.szhg.smartbrain.modeling.entity.integrated.ImageExceptionOperateEntity;
import cn.szhg.smartbrain.modeling.vo.integrated.ImageExceptionOperateVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ImageExceptionOperateMapper extends BaseMapper<ImageExceptionOperateEntity> {


    Integer selectCustomsNum();

    Page<ImageExceptionOperateVo> selectImageExceptionOperateOther(Page<ImageExceptionOperateRequestDto> page, @Param("dto") ImageExceptionOperateRequestDto ImageExceptionOperateRequestDto, @Param("activeList") List<String> activeList,@Param("customsCodeList") List<String> customsCodeList);

    Page<ImageExceptionOperateVo> selectImageExceptionOperate(Page<ImageExceptionOperateRequestDto> page, @Param("dto") ImageExceptionOperateRequestDto ImageExceptionOperateRequestDto,@Param("customsCodeList") List<String> customsCodeList);
}
