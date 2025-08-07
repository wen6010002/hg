package cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper;

import cn.szhg.smartbrain.modeling.dto.politics.LicenceSupervisionRequestDto;
import cn.szhg.smartbrain.modeling.entity.politics.LicenceSupervisionEntity;
import cn.szhg.smartbrain.modeling.vo.politics.LicenceSupervisionVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface LicenceSupervisionMapper extends BaseMapper<LicenceSupervisionEntity> {

    Page<LicenceSupervisionVo> queryLicenceSupervisionOther(Page<LicenceSupervisionRequestDto> page, @Param("dto") LicenceSupervisionRequestDto licenceSupervisionRequestDto, @Param("activeList") List<String> activeList,@Param("customsCodeList") List<String> customsCodeList);

    Page<LicenceSupervisionVo> queryLicenceSupervision(Page<LicenceSupervisionRequestDto> page, @Param("dto") LicenceSupervisionRequestDto licenceSupervisionRequestDto,@Param("customsCodeList") List<String> customsCodeList);

    Integer selectCustomsNum();
}
