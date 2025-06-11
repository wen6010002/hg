package cn.szhg.infrastructure.clickhouse.mapper;




import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.check.CheckRequestDto;
import cn.szhg.api.customsbusiness.vo.check.*;
import cn.szhg.entity.HeadManifestExamEntity;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;


@Mapper
public interface CheckFacadeMapper extends BaseMapper<HeadManifestExamEntity> {

    Integer selectPersonName();

    List<CheckDetailResponseVo> selectGoodsFollowDetail(@Param("dto") CheckDetailRequestDto checkDetailRequestDto);

    List<CheckDetailResponseVo> selectHitNotCheckDetail(@Param("recordNo") String recordNo);


    List<CheckDetailResponseVo> selectCheckFocusDetail(@Param("dto") CheckDetailRequestDto checkDetailRequestDto);

    List<CheckDetailResponseVo> selectCheckFocusDetail5316(@Param("dto") CheckDetailRequestDto checkDetailRequestDto);

    List<CheckDetailResponseVo> selectModifyDistributionFocusDetail(@Param("dto") CheckDetailRequestDto checkDetailRequestDto);

    CheckDetailResponseVo selectControlDeleteOrderDetail(@Param("recordNo") String recordNo,@Param("entryId") String entryId);


    Page<CheckDetailWorkFlowVo> selectDetailWorkflow(Page<CheckDetailRequestDto> page,@Param("recordNo") String recordNo);

    List<CheckDetailResponseVo> selectCheckRecordAbnormalDetail(@Param("recordNo") String recordNo,@Param("entryId") String entryId);

    List<CheckDetailResponseVo> selectFinalClearanceDetail(@Param("dto") CheckDetailRequestDto checkDetailRequestDto);


    Page<CheckDetailGoodsVo> selectDetailGoods(Page<CheckDetailRequestDto> page, @Param("entryId") String entryId);

    Page<CheckDetailLabVo> selectDetailLab(Page<CheckDetailRequestDto> page, @Param("entryId") String entryId);

    List<CheckDetailResponseVo> selectTerritorialTimeDetail(@Param("recordNo") String recordNo,@Param("entryId") String entryId);

    List<CheckDetailResponseVo> selectImageCheckFocusDetail(@Param("dto") CheckDetailRequestDto checkDetailRequestDto);

    Page<CheckDetailEntryWorkFlowVo> selectDetailEntryWorkflow(Page<CheckDetailRequestDto> page,@Param("entryId") String entryId);

    CheckDetailResponseVo selectPoliticsCheckFocusDetail(@Param("entryId") String entryId);

    List<CheckDetailResponseVo> getDeclarationHeadForGoodsFollowDept(@Param("dto") CheckRequestDto checkRequestDto);

    List<CheckDetailResponseVo> selectDeclarationHead_sql_hnc(@Param("recordNo") String recordNo);

    List<CheckDetailResponseVo> selectDeclarationHead_sql_ot(@Param("manifestId") String manfiestId);

    List<CheckDetailResponseVo> selectDeclarationHead_sql_mf(@Param("manifestId") String manifestId,@Param("contaId") String contaId);

    List<CheckDetailResponseVo> selectDeclarationHead_sql_mdf(@Param("manifestId") String manifestId,@Param("veLicense") String veLicense);

    List<CheckDetailResponseVo> selectDeclarationHead_sql_md(@Param("manifestId") String manifestId,@Param("contaId") String contaId);

    List<CheckDetailResponseVo> selectDeclarationHead_sql_otm(@Param("manifestId") String manifestId);
}
