package cn.szhg.smartbrain.modeling.service;

import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.check.GoodsFollowDeptRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.GoodsFollowDeptCustomInformationVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.GoodsFollowDeptCustomStatisticsVo;
import cn.szhg.smartbrain.modeling.vo.check.GoodsFollowDeptVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.GoodsFollowDeptSplashedVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;
import java.util.List;


public interface GoodsFollowDeptService {
    Page<GoodsFollowDeptVo> queryGoodsFollowDept(Page<GoodsFollowDeptRequestDto> page, GoodsFollowDeptRequestDto goodsFollowDeptRequestDto);


    DataTopVo getGoodsFollowDeptTop();

    AllCluesEntity createGoodsEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime,String handlePerson);

    List<CheckDetailResponseVo> queryGoodsFollowDeptDetail(CheckDetailRequestDto checkDetailRequestDto);

    List<GoodsFollowDeptCustomStatisticsVo> queryGoodsFollowDeptCustomStatistics(CheckDetailRequestDto checkDetailRequestDto);

    GoodsFollowDeptSplashedVo queryGoodsFollowDeptSplashed(CheckDetailRequestDto checkDetailRequestDto);

    GoodsFollowDeptCustomInformationVo queryGoodsFollowDeptCustomInformation(CheckDetailRequestDto checkDetailRequestDto);
}
