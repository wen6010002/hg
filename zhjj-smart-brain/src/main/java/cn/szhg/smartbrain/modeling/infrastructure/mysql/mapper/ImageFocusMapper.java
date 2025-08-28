package cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper;

import cn.szhg.smartbrain.modeling.dto.image.ImageFocusRequestDto;
import cn.szhg.smartbrain.modeling.entity.UserInfoEntity;
import cn.szhg.smartbrain.modeling.entity.image.ImageFocusEntity;
import cn.szhg.smartbrain.modeling.vo.image.ImageFocusVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ImageFocusMapper extends BaseMapper<ImageFocusEntity> {


    Integer selectCustomsNum();

    Page<ImageFocusVo> selectImageFocusOther(Page<ImageFocusRequestDto> page, @Param("dto") ImageFocusRequestDto ImageFocusRequestDto, @Param("activeList") List<String> activeList,@Param("customsCodeList") List<String> customsCodeList);

    Page<ImageFocusVo> selectImageFocus(Page<ImageFocusRequestDto> page, @Param("dto") ImageFocusRequestDto ImageFocusRequestDto,@Param("customsCodeList") List<String> customsCodeList);

    List<UserInfoEntity> selectUserInfo();
}
