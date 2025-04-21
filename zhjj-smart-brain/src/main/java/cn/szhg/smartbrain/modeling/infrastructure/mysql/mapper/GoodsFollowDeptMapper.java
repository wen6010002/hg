package cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper;

import cn.szhg.smartbrain.modeling.dto.HandlingCluesRequestDto;
import cn.szhg.smartbrain.modeling.dto.OperateRecordRequestDto;
import cn.szhg.smartbrain.modeling.dto.check.GoodsFollowDeptRequestDto;
import cn.szhg.smartbrain.modeling.entity.ModelVersionEntity;
import cn.szhg.smartbrain.modeling.entity.check.GoodsFollowDeptEntity;
import cn.szhg.smartbrain.modeling.vo.ModelProcessVo;
import cn.szhg.smartbrain.modeling.vo.ModelReferenceVo;
import cn.szhg.smartbrain.modeling.vo.OperateRecordVo;
import cn.szhg.smartbrain.modeling.vo.check.GoodsFollowDeptVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface GoodsFollowDeptMapper extends BaseMapper<GoodsFollowDeptEntity> {

    Page<GoodsFollowDeptVo> queryGoodsFollowDept(Page<GoodsFollowDeptRequestDto> page, @Param("dto") GoodsFollowDeptRequestDto goodsFollowDeptRequestDto, @Param("activeString") String activeString);

    Page<GoodsFollowDeptVo> queryGoodsFollowDeptOther(Page<GoodsFollowDeptRequestDto> page, @Param("dto") GoodsFollowDeptRequestDto goodsFollowDeptRequestDto, @Param("activeList") List<String> activeList);

    Integer selectDeptNum();

    Integer selectHandleNum();

    Integer selectCustomsNum();
}
